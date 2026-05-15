package com.genspark.hastakalashop

import android.app.Application
import com.genspark.hastakalashop.data.AppDatabase
import com.genspark.hastakalashop.data.ShopRepository
import com.genspark.hastakalashop.util.NotificationUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class HastaKalaApp : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val repository: ShopRepository by lazy { ShopRepository(database) }

    override fun onCreate() {
        super.onCreate()
        NotificationUtils.scheduleDailyReminder(this)
        applicationScope.launch {
            repository.seedSampleProducts()
        }
    }
}
