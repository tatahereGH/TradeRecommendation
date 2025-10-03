package com.stockscanner.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.stockscanner.data.local.converter.DateTypeConverter;
import com.stockscanner.data.local.entity.ScanResultEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalStateException;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ScanResultDao_Impl implements ScanResultDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScanResultEntity> __insertionAdapterOfScanResultEntity;

  private final DateTypeConverter __dateTypeConverter = new DateTypeConverter();

  private final EntityInsertionAdapter<ScanResultEntity> __insertionAdapterOfScanResultEntity_1;

  private final EntityDeletionOrUpdateAdapter<ScanResultEntity> __deletionAdapterOfScanResultEntity;

  private final EntityDeletionOrUpdateAdapter<ScanResultEntity> __updateAdapterOfScanResultEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByConfigurationId;

  public ScanResultDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScanResultEntity = new EntityInsertionAdapter<ScanResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `scan_results` (`id`,`configurationId`,`ticker`,`closePrice`,`ema200Value`,`macdLine`,`signalLine`,`macdHistogram`,`hasBuySignal`,`scanTimestamp`,`dataSource`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanResultEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getTicker());
        statement.bindDouble(4, entity.getClosePrice());
        statement.bindDouble(5, entity.getEma200Value());
        statement.bindDouble(6, entity.getMacdLine());
        statement.bindDouble(7, entity.getSignalLine());
        statement.bindDouble(8, entity.getMacdHistogram());
        final int _tmp = entity.getHasBuySignal() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getScanTimestamp());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, _tmp_1);
        }
        statement.bindString(11, entity.getDataSource());
      }
    };
    this.__insertionAdapterOfScanResultEntity_1 = new EntityInsertionAdapter<ScanResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `scan_results` (`id`,`configurationId`,`ticker`,`closePrice`,`ema200Value`,`macdLine`,`signalLine`,`macdHistogram`,`hasBuySignal`,`scanTimestamp`,`dataSource`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanResultEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getTicker());
        statement.bindDouble(4, entity.getClosePrice());
        statement.bindDouble(5, entity.getEma200Value());
        statement.bindDouble(6, entity.getMacdLine());
        statement.bindDouble(7, entity.getSignalLine());
        statement.bindDouble(8, entity.getMacdHistogram());
        final int _tmp = entity.getHasBuySignal() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getScanTimestamp());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, _tmp_1);
        }
        statement.bindString(11, entity.getDataSource());
      }
    };
    this.__deletionAdapterOfScanResultEntity = new EntityDeletionOrUpdateAdapter<ScanResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `scan_results` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanResultEntity entity) {
        statement.bindString(1, entity.getId());
      }
    };
    this.__updateAdapterOfScanResultEntity = new EntityDeletionOrUpdateAdapter<ScanResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `scan_results` SET `id` = ?,`configurationId` = ?,`ticker` = ?,`closePrice` = ?,`ema200Value` = ?,`macdLine` = ?,`signalLine` = ?,`macdHistogram` = ?,`hasBuySignal` = ?,`scanTimestamp` = ?,`dataSource` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScanResultEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getTicker());
        statement.bindDouble(4, entity.getClosePrice());
        statement.bindDouble(5, entity.getEma200Value());
        statement.bindDouble(6, entity.getMacdLine());
        statement.bindDouble(7, entity.getSignalLine());
        statement.bindDouble(8, entity.getMacdHistogram());
        final int _tmp = entity.getHasBuySignal() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getScanTimestamp());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, _tmp_1);
        }
        statement.bindString(11, entity.getDataSource());
        statement.bindString(12, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM scan_results WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByConfigurationId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM scan_results WHERE configurationId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ScanResultEntity result,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfScanResultEntity.insert(result);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<ScanResultEntity> results,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfScanResultEntity.insert(results);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final ScanResultEntity result,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfScanResultEntity_1.insert(result);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final ScanResultEntity result,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfScanResultEntity.handle(result);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ScanResultEntity result,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfScanResultEntity.handle(result);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final String resultId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, resultId);
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByConfigurationId(final long configId,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByConfigurationId.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, configId);
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteByConfigurationId.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final String resultId,
      final Continuation<? super ScanResultEntity> $completion) {
    final String _sql = "SELECT * FROM scan_results WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, resultId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ScanResultEntity>() {
      @Override
      @Nullable
      public ScanResultEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final ScanResultEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _result = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLatestResultsByConfigId(final long configId,
      final Continuation<? super List<ScanResultEntity>> $completion) {
    final String _sql = "SELECT * FROM scan_results WHERE configurationId = ? ORDER BY scanTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _item = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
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

  @Override
  public Flow<List<ScanResultEntity>> getResultsByConfigIdFlow(final long configId) {
    final String _sql = "SELECT * FROM scan_results WHERE configurationId = ? ORDER BY scanTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"scan_results"}, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _item = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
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
  public Object getBuySignalsByConfigId(final long configId,
      final Continuation<? super List<ScanResultEntity>> $completion) {
    final String _sql = "SELECT * FROM scan_results WHERE configurationId = ? AND hasBuySignal = 1 ORDER BY scanTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _item = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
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

  @Override
  public Object getByConfigIdAndTicker(final long configId, final String ticker,
      final Continuation<? super ScanResultEntity> $completion) {
    final String _sql = "SELECT * FROM scan_results WHERE configurationId = ? AND ticker = ? ORDER BY scanTimestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    _argIndex = 2;
    _statement.bindString(_argIndex, ticker);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ScanResultEntity>() {
      @Override
      @Nullable
      public ScanResultEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final ScanResultEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _result = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllBuySignals(final Continuation<? super List<ScanResultEntity>> $completion) {
    final String _sql = "SELECT * FROM scan_results WHERE hasBuySignal = 1 ORDER BY scanTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ScanResultEntity>>() {
      @Override
      @NonNull
      public List<ScanResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfClosePrice = CursorUtil.getColumnIndexOrThrow(_cursor, "closePrice");
          final int _cursorIndexOfEma200Value = CursorUtil.getColumnIndexOrThrow(_cursor, "ema200Value");
          final int _cursorIndexOfMacdLine = CursorUtil.getColumnIndexOrThrow(_cursor, "macdLine");
          final int _cursorIndexOfSignalLine = CursorUtil.getColumnIndexOrThrow(_cursor, "signalLine");
          final int _cursorIndexOfMacdHistogram = CursorUtil.getColumnIndexOrThrow(_cursor, "macdHistogram");
          final int _cursorIndexOfHasBuySignal = CursorUtil.getColumnIndexOrThrow(_cursor, "hasBuySignal");
          final int _cursorIndexOfScanTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "scanTimestamp");
          final int _cursorIndexOfDataSource = CursorUtil.getColumnIndexOrThrow(_cursor, "dataSource");
          final List<ScanResultEntity> _result = new ArrayList<ScanResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScanResultEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final double _tmpClosePrice;
            _tmpClosePrice = _cursor.getDouble(_cursorIndexOfClosePrice);
            final double _tmpEma200Value;
            _tmpEma200Value = _cursor.getDouble(_cursorIndexOfEma200Value);
            final double _tmpMacdLine;
            _tmpMacdLine = _cursor.getDouble(_cursorIndexOfMacdLine);
            final double _tmpSignalLine;
            _tmpSignalLine = _cursor.getDouble(_cursorIndexOfSignalLine);
            final double _tmpMacdHistogram;
            _tmpMacdHistogram = _cursor.getDouble(_cursorIndexOfMacdHistogram);
            final boolean _tmpHasBuySignal;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfHasBuySignal);
            _tmpHasBuySignal = _tmp != 0;
            final Date _tmpScanTimestamp;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfScanTimestamp)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfScanTimestamp);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpScanTimestamp = _tmp_2;
            }
            final String _tmpDataSource;
            _tmpDataSource = _cursor.getString(_cursorIndexOfDataSource);
            _item = new ScanResultEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpClosePrice,_tmpEma200Value,_tmpMacdLine,_tmpSignalLine,_tmpMacdHistogram,_tmpHasBuySignal,_tmpScanTimestamp,_tmpDataSource);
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

  @Override
  public Object getResultCountByConfig(final long configId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM scan_results WHERE configurationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getBuySignalCountByConfig(final long configId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM scan_results WHERE configurationId = ? AND hasBuySignal = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
