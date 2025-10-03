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
import com.stockscanner.data.local.entity.WatchlistItemEntity;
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
public final class WatchlistItemDao_Impl implements WatchlistItemDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WatchlistItemEntity> __insertionAdapterOfWatchlistItemEntity;

  private final DateTypeConverter __dateTypeConverter = new DateTypeConverter();

  private final EntityDeletionOrUpdateAdapter<WatchlistItemEntity> __deletionAdapterOfWatchlistItemEntity;

  private final EntityDeletionOrUpdateAdapter<WatchlistItemEntity> __updateAdapterOfWatchlistItemEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByConfigurationId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByConfigIdAndTicker;

  public WatchlistItemDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWatchlistItemEntity = new EntityInsertionAdapter<WatchlistItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `watchlist_items` (`id`,`configurationId`,`ticker`,`position`,`displayName`,`notes`,`createdAt`,`lastScannedAt`,`addedReason`,`isActive`,`includeInScan`,`addedAt`,`lastModified`,`deactivatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WatchlistItemEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getTicker());
        statement.bindLong(4, entity.getPosition());
        if (entity.getDisplayName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDisplayName());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNotes());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getLastScannedAt());
        if (_tmp_1 == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, _tmp_1);
        }
        if (entity.getAddedReason() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAddedReason());
        }
        final int _tmp_2 = entity.isActive() ? 1 : 0;
        statement.bindLong(10, _tmp_2);
        final int _tmp_3 = entity.getIncludeInScan() ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getAddedAt());
        if (_tmp_4 == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, _tmp_4);
        }
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_5 == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, _tmp_5);
        }
        final Long _tmp_6 = __dateTypeConverter.fromDate(entity.getDeactivatedAt());
        if (_tmp_6 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_6);
        }
      }
    };
    this.__deletionAdapterOfWatchlistItemEntity = new EntityDeletionOrUpdateAdapter<WatchlistItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `watchlist_items` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WatchlistItemEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfWatchlistItemEntity = new EntityDeletionOrUpdateAdapter<WatchlistItemEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `watchlist_items` SET `id` = ?,`configurationId` = ?,`ticker` = ?,`position` = ?,`displayName` = ?,`notes` = ?,`createdAt` = ?,`lastScannedAt` = ?,`addedReason` = ?,`isActive` = ?,`includeInScan` = ?,`addedAt` = ?,`lastModified` = ?,`deactivatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WatchlistItemEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getTicker());
        statement.bindLong(4, entity.getPosition());
        if (entity.getDisplayName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDisplayName());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNotes());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getLastScannedAt());
        if (_tmp_1 == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, _tmp_1);
        }
        if (entity.getAddedReason() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getAddedReason());
        }
        final int _tmp_2 = entity.isActive() ? 1 : 0;
        statement.bindLong(10, _tmp_2);
        final int _tmp_3 = entity.getIncludeInScan() ? 1 : 0;
        statement.bindLong(11, _tmp_3);
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getAddedAt());
        if (_tmp_4 == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, _tmp_4);
        }
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_5 == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, _tmp_5);
        }
        final Long _tmp_6 = __dateTypeConverter.fromDate(entity.getDeactivatedAt());
        if (_tmp_6 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_6);
        }
        if (entity.getId() == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, entity.getId());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM watchlist_items WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByConfigurationId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM watchlist_items WHERE configurationId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByConfigIdAndTicker = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM watchlist_items WHERE configurationId = ? AND ticker = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final WatchlistItemEntity item,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWatchlistItemEntity.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<WatchlistItemEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWatchlistItemEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final WatchlistItemEntity item,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfWatchlistItemEntity.handle(item);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final WatchlistItemEntity item,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfWatchlistItemEntity.handle(item);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final long itemId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, itemId);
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
  public Object deleteByConfigIdAndTicker(final long configId, final String ticker,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByConfigIdAndTicker.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, configId);
        _argIndex = 2;
        _stmt.bindString(_argIndex, ticker);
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
          __preparedStmtOfDeleteByConfigIdAndTicker.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByConfigId(final long configId,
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
  public Object getById(final long itemId,
      final Continuation<? super WatchlistItemEntity> $completion) {
    final String _sql = "SELECT * FROM watchlist_items WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, itemId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<WatchlistItemEntity>() {
      @Override
      @Nullable
      public WatchlistItemEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastScannedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScannedAt");
          final int _cursorIndexOfAddedReason = CursorUtil.getColumnIndexOrThrow(_cursor, "addedReason");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfIncludeInScan = CursorUtil.getColumnIndexOrThrow(_cursor, "includeInScan");
          final int _cursorIndexOfAddedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "addedAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDeactivatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deactivatedAt");
          final WatchlistItemEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Date _tmpCreatedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_1;
            }
            final Date _tmpLastScannedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastScannedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastScannedAt);
            }
            _tmpLastScannedAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpAddedReason;
            if (_cursor.isNull(_cursorIndexOfAddedReason)) {
              _tmpAddedReason = null;
            } else {
              _tmpAddedReason = _cursor.getString(_cursorIndexOfAddedReason);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final boolean _tmpIncludeInScan;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIncludeInScan);
            _tmpIncludeInScan = _tmp_4 != 0;
            final Date _tmpAddedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAddedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfAddedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpAddedAt = _tmp_6;
            }
            final Date _tmpLastModified;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_8;
            }
            final Date _tmpDeactivatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfDeactivatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfDeactivatedAt);
            }
            _tmpDeactivatedAt = __dateTypeConverter.toDate(_tmp_9);
            _result = new WatchlistItemEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpPosition,_tmpDisplayName,_tmpNotes,_tmpCreatedAt,_tmpLastScannedAt,_tmpAddedReason,_tmpIsActive,_tmpIncludeInScan,_tmpAddedAt,_tmpLastModified,_tmpDeactivatedAt);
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
  public Object getByConfigurationId(final long configId,
      final Continuation<? super List<WatchlistItemEntity>> $completion) {
    final String _sql = "SELECT * FROM watchlist_items WHERE configurationId = ? ORDER BY addedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<WatchlistItemEntity>>() {
      @Override
      @NonNull
      public List<WatchlistItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastScannedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScannedAt");
          final int _cursorIndexOfAddedReason = CursorUtil.getColumnIndexOrThrow(_cursor, "addedReason");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfIncludeInScan = CursorUtil.getColumnIndexOrThrow(_cursor, "includeInScan");
          final int _cursorIndexOfAddedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "addedAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDeactivatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deactivatedAt");
          final List<WatchlistItemEntity> _result = new ArrayList<WatchlistItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WatchlistItemEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Date _tmpCreatedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_1;
            }
            final Date _tmpLastScannedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastScannedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastScannedAt);
            }
            _tmpLastScannedAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpAddedReason;
            if (_cursor.isNull(_cursorIndexOfAddedReason)) {
              _tmpAddedReason = null;
            } else {
              _tmpAddedReason = _cursor.getString(_cursorIndexOfAddedReason);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final boolean _tmpIncludeInScan;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIncludeInScan);
            _tmpIncludeInScan = _tmp_4 != 0;
            final Date _tmpAddedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAddedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfAddedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpAddedAt = _tmp_6;
            }
            final Date _tmpLastModified;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_8;
            }
            final Date _tmpDeactivatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfDeactivatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfDeactivatedAt);
            }
            _tmpDeactivatedAt = __dateTypeConverter.toDate(_tmp_9);
            _item = new WatchlistItemEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpPosition,_tmpDisplayName,_tmpNotes,_tmpCreatedAt,_tmpLastScannedAt,_tmpAddedReason,_tmpIsActive,_tmpIncludeInScan,_tmpAddedAt,_tmpLastModified,_tmpDeactivatedAt);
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
  public Flow<List<WatchlistItemEntity>> getByConfigurationIdFlow(final long configId) {
    final String _sql = "SELECT * FROM watchlist_items WHERE configurationId = ? ORDER BY addedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"watchlist_items"}, new Callable<List<WatchlistItemEntity>>() {
      @Override
      @NonNull
      public List<WatchlistItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastScannedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScannedAt");
          final int _cursorIndexOfAddedReason = CursorUtil.getColumnIndexOrThrow(_cursor, "addedReason");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfIncludeInScan = CursorUtil.getColumnIndexOrThrow(_cursor, "includeInScan");
          final int _cursorIndexOfAddedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "addedAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDeactivatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deactivatedAt");
          final List<WatchlistItemEntity> _result = new ArrayList<WatchlistItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WatchlistItemEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Date _tmpCreatedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_1;
            }
            final Date _tmpLastScannedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastScannedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastScannedAt);
            }
            _tmpLastScannedAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpAddedReason;
            if (_cursor.isNull(_cursorIndexOfAddedReason)) {
              _tmpAddedReason = null;
            } else {
              _tmpAddedReason = _cursor.getString(_cursorIndexOfAddedReason);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final boolean _tmpIncludeInScan;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIncludeInScan);
            _tmpIncludeInScan = _tmp_4 != 0;
            final Date _tmpAddedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAddedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfAddedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpAddedAt = _tmp_6;
            }
            final Date _tmpLastModified;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_8;
            }
            final Date _tmpDeactivatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfDeactivatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfDeactivatedAt);
            }
            _tmpDeactivatedAt = __dateTypeConverter.toDate(_tmp_9);
            _item = new WatchlistItemEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpPosition,_tmpDisplayName,_tmpNotes,_tmpCreatedAt,_tmpLastScannedAt,_tmpAddedReason,_tmpIsActive,_tmpIncludeInScan,_tmpAddedAt,_tmpLastModified,_tmpDeactivatedAt);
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
  public Object getWatchlistSize(final long configId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM watchlist_items WHERE configurationId = ?";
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
  public Object getByConfigIdAndTicker(final long configId, final String ticker,
      final Continuation<? super WatchlistItemEntity> $completion) {
    final String _sql = "SELECT * FROM watchlist_items WHERE configurationId = ? AND ticker = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    _argIndex = 2;
    _statement.bindString(_argIndex, ticker);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<WatchlistItemEntity>() {
      @Override
      @Nullable
      public WatchlistItemEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastScannedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScannedAt");
          final int _cursorIndexOfAddedReason = CursorUtil.getColumnIndexOrThrow(_cursor, "addedReason");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfIncludeInScan = CursorUtil.getColumnIndexOrThrow(_cursor, "includeInScan");
          final int _cursorIndexOfAddedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "addedAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDeactivatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deactivatedAt");
          final WatchlistItemEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Date _tmpCreatedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_1;
            }
            final Date _tmpLastScannedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastScannedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastScannedAt);
            }
            _tmpLastScannedAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpAddedReason;
            if (_cursor.isNull(_cursorIndexOfAddedReason)) {
              _tmpAddedReason = null;
            } else {
              _tmpAddedReason = _cursor.getString(_cursorIndexOfAddedReason);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final boolean _tmpIncludeInScan;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIncludeInScan);
            _tmpIncludeInScan = _tmp_4 != 0;
            final Date _tmpAddedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAddedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfAddedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpAddedAt = _tmp_6;
            }
            final Date _tmpLastModified;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_8;
            }
            final Date _tmpDeactivatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfDeactivatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfDeactivatedAt);
            }
            _tmpDeactivatedAt = __dateTypeConverter.toDate(_tmp_9);
            _result = new WatchlistItemEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpPosition,_tmpDisplayName,_tmpNotes,_tmpCreatedAt,_tmpLastScannedAt,_tmpAddedReason,_tmpIsActive,_tmpIncludeInScan,_tmpAddedAt,_tmpLastModified,_tmpDeactivatedAt);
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
  public Object getTickersByConfigId(final long configId,
      final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT ticker FROM watchlist_items WHERE configurationId = ? ORDER BY addedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            _item = _cursor.getString(0);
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
  public Flow<List<WatchlistItemEntity>> getByConfigIdFlow(final long configId) {
    final String _sql = "SELECT * FROM watchlist_items WHERE configurationId = ? ORDER BY addedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"watchlist_items"}, new Callable<List<WatchlistItemEntity>>() {
      @Override
      @NonNull
      public List<WatchlistItemEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfTicker = CursorUtil.getColumnIndexOrThrow(_cursor, "ticker");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastScannedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScannedAt");
          final int _cursorIndexOfAddedReason = CursorUtil.getColumnIndexOrThrow(_cursor, "addedReason");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfIncludeInScan = CursorUtil.getColumnIndexOrThrow(_cursor, "includeInScan");
          final int _cursorIndexOfAddedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "addedAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfDeactivatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deactivatedAt");
          final List<WatchlistItemEntity> _result = new ArrayList<WatchlistItemEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WatchlistItemEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpTicker;
            _tmpTicker = _cursor.getString(_cursorIndexOfTicker);
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final Date _tmpCreatedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_1;
            }
            final Date _tmpLastScannedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfLastScannedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfLastScannedAt);
            }
            _tmpLastScannedAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpAddedReason;
            if (_cursor.isNull(_cursorIndexOfAddedReason)) {
              _tmpAddedReason = null;
            } else {
              _tmpAddedReason = _cursor.getString(_cursorIndexOfAddedReason);
            }
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final boolean _tmpIncludeInScan;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIncludeInScan);
            _tmpIncludeInScan = _tmp_4 != 0;
            final Date _tmpAddedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfAddedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfAddedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpAddedAt = _tmp_6;
            }
            final Date _tmpLastModified;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_8;
            }
            final Date _tmpDeactivatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfDeactivatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfDeactivatedAt);
            }
            _tmpDeactivatedAt = __dateTypeConverter.toDate(_tmp_9);
            _item = new WatchlistItemEntity(_tmpId,_tmpConfigurationId,_tmpTicker,_tmpPosition,_tmpDisplayName,_tmpNotes,_tmpCreatedAt,_tmpLastScannedAt,_tmpAddedReason,_tmpIsActive,_tmpIncludeInScan,_tmpAddedAt,_tmpLastModified,_tmpDeactivatedAt);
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
  public Object getAllTickers(final long configId,
      final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT ticker FROM watchlist_items WHERE configurationId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            _item = _cursor.getString(0);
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
  public Object getTotalCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM watchlist_items";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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
