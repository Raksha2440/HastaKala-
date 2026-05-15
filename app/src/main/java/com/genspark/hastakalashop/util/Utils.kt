package com.genspark.hastakalashop.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.FileProvider
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.genspark.hastakalashop.R
import com.genspark.hastakalashop.data.ProductEntity
import com.genspark.hastakalashop.data.SaleEntity
import com.genspark.hastakalashop.ui.income.TimeFilter
import com.genspark.hastakalashop.worker.DailyReminderWorker
import java.io.File
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateUtils {
    fun rangeFor(filter: TimeFilter): Pair<Long, Long> {
        val zone = ZoneId.systemDefault()
        val now = LocalDateTime.now()
        val start = when (filter) {
            TimeFilter.WEEK -> now.toLocalDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay()
            TimeFilter.MONTH -> now.withDayOfMonth(1).toLocalDate().atStartOfDay()
        }
        val end = now.with(LocalTime.MAX)
        return Pair(
            start.atZone(zone).toInstant().toEpochMilli(),
            end.atZone(zone).toInstant().toEpochMilli()
        )
    }
}

object CsvExporter {
    fun exportSales(context: Context, suffix: String, sales: List<SaleEntity>): Uri {
        val folder = File(context.cacheDir, "exports").apply { mkdirs() }
        val file = File(folder, "hasta_kala_${suffix}_${System.currentTimeMillis()}.csv")
        file.writeText(buildString {
            appendLine("product,category,color,quantity,unit_price,total_price,sold_at")
            sales.forEach { sale ->
                appendLine("${sale.productNameSnapshot},${sale.categorySnapshot},${sale.colorVariantSnapshot},${sale.quantity},${sale.unitPrice},${sale.totalPrice},${sale.soldAt}")
            }
        })
        return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }

    fun shareCsv(context: Context, uri: Uri) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_csv)))
    }
}

object SpeechSaleParser {
    data class ParsedSale(val product: ProductEntity, val category: String, val quantity: Int)

    fun parse(transcript: String, products: List<ProductEntity>): ParsedSale? {
        val normalized = transcript.lowercase(Locale.US)
        val quantity = Regex("\\b(\\d{1,2})\\b").find(normalized)?.value?.toIntOrNull() ?: 1
        val matched = products.firstOrNull { product ->
            normalized.contains(product.name.lowercase(Locale.US)) ||
                (normalized.contains(product.category.lowercase(Locale.US)) &&
                    normalized.contains(product.colorVariant.lowercase(Locale.US)))
        } ?: return null
        return ParsedSale(matched, matched.category, quantity)
    }
}

object NotificationUtils {
    private const val CHANNEL_ID = "daily_sales_reminder"
    private const val UNIQUE_WORK = "hasta_kala_daily_reminder"

    fun scheduleDailyReminder(context: Context) {
        val now = LocalDateTime.now()
        val nextReminder = if (now.toLocalTime().isBefore(LocalTime.of(20, 0))) {
            now.withHour(20).withMinute(0).withSecond(0).withNano(0)
        } else {
            LocalDate.now().plusDays(1).atTime(20, 0)
        }
        val initialDelay = java.time.Duration.between(now, nextReminder).toMinutes().coerceAtLeast(15)

        val work = PeriodicWorkRequestBuilder<DailyReminderWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(initialDelay, TimeUnit.MINUTES)
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            UNIQUE_WORK,
            ExistingPeriodicWorkPolicy.UPDATE,
            work
        )
    }

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.reminder_channel_name),
                NotificationManager.IMPORTANCE_DEFAULT
            )
            manager.createNotificationChannel(channel)
        }
    }

    fun showDailyReminder(context: Context) {
        ensureChannel(context)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(context.getString(R.string.reminder_title))
            .setContentText(context.getString(R.string.reminder_text))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(context).notify(2001, notification)
    }
}
