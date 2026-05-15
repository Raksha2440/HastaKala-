package com.genspark.hastakalashop.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SaleDao_Impl implements SaleDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SaleEntity> __insertionAdapterOfSaleEntity;

  public SaleDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSaleEntity = new EntityInsertionAdapter<SaleEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sales` (`id`,`productId`,`productNameSnapshot`,`categorySnapshot`,`colorVariantSnapshot`,`quantity`,`unitPrice`,`totalPrice`,`soldAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SaleEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getProductId());
        if (entity.getProductNameSnapshot() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getProductNameSnapshot());
        }
        if (entity.getCategorySnapshot() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCategorySnapshot());
        }
        if (entity.getColorVariantSnapshot() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getColorVariantSnapshot());
        }
        statement.bindLong(6, entity.getQuantity());
        statement.bindDouble(7, entity.getUnitPrice());
        statement.bindDouble(8, entity.getTotalPrice());
        statement.bindLong(9, entity.getSoldAt());
      }
    };
  }

  @Override
  public Object insert(final SaleEntity sale, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSaleEntity.insert(sale);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VariantSalesStat>> observeVariantSales() {
    final String _sql = "\n"
            + "        SELECT colorVariantSnapshot AS label, SUM(quantity) AS totalQty, SUM(totalPrice) AS totalRevenue\n"
            + "        FROM sales\n"
            + "        GROUP BY colorVariantSnapshot\n"
            + "        ORDER BY totalQty DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sales"}, new Callable<List<VariantSalesStat>>() {
      @Override
      @NonNull
      public List<VariantSalesStat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLabel = 0;
          final int _cursorIndexOfTotalQty = 1;
          final int _cursorIndexOfTotalRevenue = 2;
          final List<VariantSalesStat> _result = new ArrayList<VariantSalesStat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VariantSalesStat _item;
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            final int _tmpTotalQty;
            _tmpTotalQty = _cursor.getInt(_cursorIndexOfTotalQty);
            final double _tmpTotalRevenue;
            _tmpTotalRevenue = _cursor.getDouble(_cursorIndexOfTotalRevenue);
            _item = new VariantSalesStat(_tmpLabel,_tmpTotalQty,_tmpTotalRevenue);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CategorySalesStat>> observeCategorySales() {
    final String _sql = "\n"
            + "        SELECT categorySnapshot AS label, SUM(quantity) AS totalQty\n"
            + "        FROM sales\n"
            + "        GROUP BY categorySnapshot\n"
            + "        ORDER BY totalQty DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sales"}, new Callable<List<CategorySalesStat>>() {
      @Override
      @NonNull
      public List<CategorySalesStat> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfLabel = 0;
          final int _cursorIndexOfTotalQty = 1;
          final List<CategorySalesStat> _result = new ArrayList<CategorySalesStat>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CategorySalesStat _item;
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            final int _tmpTotalQty;
            _tmpTotalQty = _cursor.getInt(_cursorIndexOfTotalQty);
            _item = new CategorySalesStat(_tmpLabel,_tmpTotalQty);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<DailyIncome>> observeIncomeByRange(final long startTime, final long endTime) {
    final String _sql = "\n"
            + "        SELECT strftime('%d %b', soldAt / 1000, 'unixepoch', 'localtime') AS dayLabel,\n"
            + "               SUM(totalPrice) AS totalAmount\n"
            + "        FROM sales\n"
            + "        WHERE soldAt BETWEEN ? AND ?\n"
            + "        GROUP BY strftime('%Y-%m-%d', soldAt / 1000, 'unixepoch', 'localtime')\n"
            + "        ORDER BY MIN(soldAt) DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sales"}, new Callable<List<DailyIncome>>() {
      @Override
      @NonNull
      public List<DailyIncome> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDayLabel = 0;
          final int _cursorIndexOfTotalAmount = 1;
          final List<DailyIncome> _result = new ArrayList<DailyIncome>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DailyIncome _item;
            final String _tmpDayLabel;
            if (_cursor.isNull(_cursorIndexOfDayLabel)) {
              _tmpDayLabel = null;
            } else {
              _tmpDayLabel = _cursor.getString(_cursorIndexOfDayLabel);
            }
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            _item = new DailyIncome(_tmpDayLabel,_tmpTotalAmount);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<Double> observeIncomeTotal(final long startTime, final long endTime) {
    final String _sql = "SELECT COALESCE(SUM(totalPrice), 0) FROM sales WHERE soldAt BETWEEN ? AND ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sales"}, new Callable<Double>() {
      @Override
      @NonNull
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSalesForRange(final long startTime, final long endTime,
      final Continuation<? super List<SaleEntity>> $completion) {
    final String _sql = "\n"
            + "        SELECT * FROM sales\n"
            + "        WHERE soldAt BETWEEN ? AND ?\n"
            + "        ORDER BY soldAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SaleEntity>>() {
      @Override
      @NonNull
      public List<SaleEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductNameSnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "productNameSnapshot");
          final int _cursorIndexOfCategorySnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "categorySnapshot");
          final int _cursorIndexOfColorVariantSnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "colorVariantSnapshot");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfUnitPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "unitPrice");
          final int _cursorIndexOfTotalPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPrice");
          final int _cursorIndexOfSoldAt = CursorUtil.getColumnIndexOrThrow(_cursor, "soldAt");
          final List<SaleEntity> _result = new ArrayList<SaleEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SaleEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpProductId;
            _tmpProductId = _cursor.getInt(_cursorIndexOfProductId);
            final String _tmpProductNameSnapshot;
            if (_cursor.isNull(_cursorIndexOfProductNameSnapshot)) {
              _tmpProductNameSnapshot = null;
            } else {
              _tmpProductNameSnapshot = _cursor.getString(_cursorIndexOfProductNameSnapshot);
            }
            final String _tmpCategorySnapshot;
            if (_cursor.isNull(_cursorIndexOfCategorySnapshot)) {
              _tmpCategorySnapshot = null;
            } else {
              _tmpCategorySnapshot = _cursor.getString(_cursorIndexOfCategorySnapshot);
            }
            final String _tmpColorVariantSnapshot;
            if (_cursor.isNull(_cursorIndexOfColorVariantSnapshot)) {
              _tmpColorVariantSnapshot = null;
            } else {
              _tmpColorVariantSnapshot = _cursor.getString(_cursorIndexOfColorVariantSnapshot);
            }
            final int _tmpQuantity;
            _tmpQuantity = _cursor.getInt(_cursorIndexOfQuantity);
            final double _tmpUnitPrice;
            _tmpUnitPrice = _cursor.getDouble(_cursorIndexOfUnitPrice);
            final double _tmpTotalPrice;
            _tmpTotalPrice = _cursor.getDouble(_cursorIndexOfTotalPrice);
            final long _tmpSoldAt;
            _tmpSoldAt = _cursor.getLong(_cursorIndexOfSoldAt);
            _item = new SaleEntity(_tmpId,_tmpProductId,_tmpProductNameSnapshot,_tmpCategorySnapshot,_tmpColorVariantSnapshot,_tmpQuantity,_tmpUnitPrice,_tmpTotalPrice,_tmpSoldAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
