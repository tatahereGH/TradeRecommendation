package com.stockscanner.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.stockscanner.data.local.converter.DateTypeConverter;
import com.stockscanner.data.local.entity.ConfigurationEntity;
import java.lang.Boolean;
import java.lang.Class;
import java.lang.Double;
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
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ConfigurationDao_Impl implements ConfigurationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ConfigurationEntity> __insertionAdapterOfConfigurationEntity;

  private final DateTypeConverter __dateTypeConverter = new DateTypeConverter();

  private final EntityInsertionAdapter<ConfigurationEntity> __insertionAdapterOfConfigurationEntity_1;

  private final EntityDeletionOrUpdateAdapter<ConfigurationEntity> __deletionAdapterOfConfigurationEntity;

  private final EntityDeletionOrUpdateAdapter<ConfigurationEntity> __updateAdapterOfConfigurationEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByUserId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfClearDefaultForUser;

  private final SharedSQLiteStatement __preparedStmtOfSetActive;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLastUsed;

  private final SharedSQLiteStatement __preparedStmtOfUpdateRecipientEmail;

  private final SharedSQLiteStatement __preparedStmtOfSetEmailEnabled;

  private final SharedSQLiteStatement __preparedStmtOfUpdateMACDParameters;

  private final SharedSQLiteStatement __preparedStmtOfSetUseCustomMACD;

  private final SharedSQLiteStatement __preparedStmtOfUpdateMaxWatchlistSize;

  private final SharedSQLiteStatement __preparedStmtOfUpdateScanInterval;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUnusedConfigurations;

  private final SharedSQLiteStatement __preparedStmtOfDeactivateOldConfigurations;

  public ConfigurationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfConfigurationEntity = new EntityInsertionAdapter<ConfigurationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `configurations` (`id`,`userId`,`email`,`emailEnabled`,`scanFrequencyHours`,`includeNoSignals`,`maxWatchlistSize`,`useCustomMACDParams`,`macdFastPeriod`,`macdSlowPeriod`,`macdSignalPeriod`,`useCustomMACD`,`isDefault`,`lastUsedAt`,`recipientEmail`,`scanIntervalHours`,`pushNotificationsEnabled`,`createdAt`,`lastModified`,`isActive`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ConfigurationEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindString(2, entity.getUserId());
        statement.bindString(3, entity.getEmail());
        final int _tmp = entity.getEmailEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getScanFrequencyHours());
        final int _tmp_1 = entity.getIncludeNoSignals() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        statement.bindLong(7, entity.getMaxWatchlistSize());
        final int _tmp_2 = entity.getUseCustomMACDParams() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
        statement.bindLong(9, entity.getMacdFastPeriod());
        statement.bindLong(10, entity.getMacdSlowPeriod());
        statement.bindLong(11, entity.getMacdSignalPeriod());
        final int _tmp_3 = entity.getUseCustomMACD() ? 1 : 0;
        statement.bindLong(12, _tmp_3);
        final int _tmp_4 = entity.isDefault() ? 1 : 0;
        statement.bindLong(13, _tmp_4);
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastUsedAt());
        if (_tmp_5 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_5);
        }
        if (entity.getRecipientEmail() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getRecipientEmail());
        }
        statement.bindLong(16, entity.getScanIntervalHours());
        final int _tmp_6 = entity.getPushNotificationsEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_6);
        final Long _tmp_7 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_7 == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, _tmp_7);
        }
        final Long _tmp_8 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_8 == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, _tmp_8);
        }
        final int _tmp_9 = entity.isActive() ? 1 : 0;
        statement.bindLong(20, _tmp_9);
      }
    };
    this.__insertionAdapterOfConfigurationEntity_1 = new EntityInsertionAdapter<ConfigurationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `configurations` (`id`,`userId`,`email`,`emailEnabled`,`scanFrequencyHours`,`includeNoSignals`,`maxWatchlistSize`,`useCustomMACDParams`,`macdFastPeriod`,`macdSlowPeriod`,`macdSignalPeriod`,`useCustomMACD`,`isDefault`,`lastUsedAt`,`recipientEmail`,`scanIntervalHours`,`pushNotificationsEnabled`,`createdAt`,`lastModified`,`isActive`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ConfigurationEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindString(2, entity.getUserId());
        statement.bindString(3, entity.getEmail());
        final int _tmp = entity.getEmailEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getScanFrequencyHours());
        final int _tmp_1 = entity.getIncludeNoSignals() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        statement.bindLong(7, entity.getMaxWatchlistSize());
        final int _tmp_2 = entity.getUseCustomMACDParams() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
        statement.bindLong(9, entity.getMacdFastPeriod());
        statement.bindLong(10, entity.getMacdSlowPeriod());
        statement.bindLong(11, entity.getMacdSignalPeriod());
        final int _tmp_3 = entity.getUseCustomMACD() ? 1 : 0;
        statement.bindLong(12, _tmp_3);
        final int _tmp_4 = entity.isDefault() ? 1 : 0;
        statement.bindLong(13, _tmp_4);
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastUsedAt());
        if (_tmp_5 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_5);
        }
        if (entity.getRecipientEmail() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getRecipientEmail());
        }
        statement.bindLong(16, entity.getScanIntervalHours());
        final int _tmp_6 = entity.getPushNotificationsEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_6);
        final Long _tmp_7 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_7 == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, _tmp_7);
        }
        final Long _tmp_8 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_8 == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, _tmp_8);
        }
        final int _tmp_9 = entity.isActive() ? 1 : 0;
        statement.bindLong(20, _tmp_9);
      }
    };
    this.__deletionAdapterOfConfigurationEntity = new EntityDeletionOrUpdateAdapter<ConfigurationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `configurations` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ConfigurationEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfConfigurationEntity = new EntityDeletionOrUpdateAdapter<ConfigurationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `configurations` SET `id` = ?,`userId` = ?,`email` = ?,`emailEnabled` = ?,`scanFrequencyHours` = ?,`includeNoSignals` = ?,`maxWatchlistSize` = ?,`useCustomMACDParams` = ?,`macdFastPeriod` = ?,`macdSlowPeriod` = ?,`macdSignalPeriod` = ?,`useCustomMACD` = ?,`isDefault` = ?,`lastUsedAt` = ?,`recipientEmail` = ?,`scanIntervalHours` = ?,`pushNotificationsEnabled` = ?,`createdAt` = ?,`lastModified` = ?,`isActive` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ConfigurationEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindString(2, entity.getUserId());
        statement.bindString(3, entity.getEmail());
        final int _tmp = entity.getEmailEnabled() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getScanFrequencyHours());
        final int _tmp_1 = entity.getIncludeNoSignals() ? 1 : 0;
        statement.bindLong(6, _tmp_1);
        statement.bindLong(7, entity.getMaxWatchlistSize());
        final int _tmp_2 = entity.getUseCustomMACDParams() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
        statement.bindLong(9, entity.getMacdFastPeriod());
        statement.bindLong(10, entity.getMacdSlowPeriod());
        statement.bindLong(11, entity.getMacdSignalPeriod());
        final int _tmp_3 = entity.getUseCustomMACD() ? 1 : 0;
        statement.bindLong(12, _tmp_3);
        final int _tmp_4 = entity.isDefault() ? 1 : 0;
        statement.bindLong(13, _tmp_4);
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastUsedAt());
        if (_tmp_5 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_5);
        }
        if (entity.getRecipientEmail() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getRecipientEmail());
        }
        statement.bindLong(16, entity.getScanIntervalHours());
        final int _tmp_6 = entity.getPushNotificationsEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_6);
        final Long _tmp_7 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_7 == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, _tmp_7);
        }
        final Long _tmp_8 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_8 == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, _tmp_8);
        }
        final int _tmp_9 = entity.isActive() ? 1 : 0;
        statement.bindLong(20, _tmp_9);
        if (entity.getId() == null) {
          statement.bindNull(21);
        } else {
          statement.bindLong(21, entity.getId());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM configurations WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByUserId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM configurations WHERE userId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM configurations";
        return _query;
      }
    };
    this.__preparedStmtOfClearDefaultForUser = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET isDefault = 0 WHERE userId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetActive = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET isActive = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateLastUsed = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET lastUsedAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateRecipientEmail = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET recipientEmail = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetEmailEnabled = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET emailEnabled = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateMACDParameters = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET macdFastPeriod = ?, macdSlowPeriod = ?, macdSignalPeriod = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetUseCustomMACD = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET useCustomMACD = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateMaxWatchlistSize = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET maxWatchlistSize = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateScanInterval = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET scanIntervalHours = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteUnusedConfigurations = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM configurations WHERE isActive = 0 AND lastUsedAt < ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeactivateOldConfigurations = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE configurations SET isActive = 0 WHERE lastUsedAt < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ConfigurationEntity configuration,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfConfigurationEntity.insertAndReturnId(configuration);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<ConfigurationEntity> configurations,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfConfigurationEntity.insertAndReturnIdsList(configurations);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object upsert(final ConfigurationEntity configuration,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfConfigurationEntity_1.insertAndReturnId(configuration);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final ConfigurationEntity configuration,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfConfigurationEntity.handle(configuration);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ConfigurationEntity configuration,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfConfigurationEntity.handle(configuration);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAll(final List<ConfigurationEntity> configurations,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfConfigurationEntity.handleMultiple(configurations);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object createDefaultConfiguration(final String userId, final String email,
      final Continuation<? super ConfigurationEntity> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ConfigurationDao.DefaultImpls.createDefaultConfiguration(ConfigurationDao_Impl.this, userId, email, __cont), $completion);
  }

  @Override
  public Object setAsDefault(final long configId, final String userId,
      final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ConfigurationDao.DefaultImpls.setAsDefault(ConfigurationDao_Impl.this, configId, userId, __cont), $completion);
  }

  @Override
  public Object cloneConfiguration(final long configId, final String newUserId,
      final Continuation<? super ConfigurationEntity> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ConfigurationDao.DefaultImpls.cloneConfiguration(ConfigurationDao_Impl.this, configId, newUserId, __cont), $completion);
  }

  @Override
  public Object updateConfigurationSafely(final ConfigurationEntity configuration,
      final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ConfigurationDao.DefaultImpls.updateConfigurationSafely(ConfigurationDao_Impl.this, configuration, __cont), $completion);
  }

  @Override
  public Object deleteById(final long configId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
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
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteByUserId(final String userId,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteByUserId.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, userId);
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
          __preparedStmtOfDeleteByUserId.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAll.acquire();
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
          __preparedStmtOfDeleteAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearDefaultForUser(final String userId,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearDefaultForUser.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, userId);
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
          __preparedStmtOfClearDefaultForUser.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setActive(final long configId, final boolean active,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetActive.acquire();
        int _argIndex = 1;
        final int _tmp = active ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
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
          __preparedStmtOfSetActive.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateLastUsed(final long configId, final Date timestamp,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLastUsed.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(timestamp);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 2;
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
          __preparedStmtOfUpdateLastUsed.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateRecipientEmail(final long configId, final String email,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateRecipientEmail.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, email);
        _argIndex = 2;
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
          __preparedStmtOfUpdateRecipientEmail.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setEmailEnabled(final long configId, final boolean enabled,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetEmailEnabled.acquire();
        int _argIndex = 1;
        final int _tmp = enabled ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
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
          __preparedStmtOfSetEmailEnabled.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMACDParameters(final long configId, final int fastPeriod,
      final int slowPeriod, final int signalPeriod,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateMACDParameters.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, fastPeriod);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, slowPeriod);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, signalPeriod);
        _argIndex = 4;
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
          __preparedStmtOfUpdateMACDParameters.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setUseCustomMACD(final long configId, final boolean useCustom,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetUseCustomMACD.acquire();
        int _argIndex = 1;
        final int _tmp = useCustom ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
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
          __preparedStmtOfSetUseCustomMACD.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateMaxWatchlistSize(final long configId, final int maxSize,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateMaxWatchlistSize.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, maxSize);
        _argIndex = 2;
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
          __preparedStmtOfUpdateMaxWatchlistSize.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateScanInterval(final long configId, final int intervalHours,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateScanInterval.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, intervalHours);
        _argIndex = 2;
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
          __preparedStmtOfUpdateScanInterval.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteUnusedConfigurations(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUnusedConfigurations.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(cutoffDate);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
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
          __preparedStmtOfDeleteUnusedConfigurations.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deactivateOldConfigurations(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeactivateOldConfigurations.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(cutoffDate);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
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
          __preparedStmtOfDeactivateOldConfigurations.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long configId,
      final Continuation<? super ConfigurationEntity> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Flow<ConfigurationEntity> getByIdFlow(final long configId) {
    final String _sql = "SELECT * FROM configurations WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"configurations"}, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getByUserId(final String userId,
      final Continuation<? super ConfigurationEntity> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Flow<ConfigurationEntity> getByUserIdFlow(final String userId) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"configurations"}, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getActiveByUserId(final String userId,
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ? AND isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Flow<List<ConfigurationEntity>> getActiveByUserIdFlow(final String userId) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ? AND isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"configurations"}, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getDefaultByUserId(final String userId,
      final Continuation<? super ConfigurationEntity> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ? AND isDefault = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Flow<ConfigurationEntity> getDefaultByUserIdFlow(final String userId) {
    final String _sql = "SELECT * FROM configurations WHERE userId = ? AND isDefault = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"configurations"}, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getAll(final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Flow<List<ConfigurationEntity>> getAllFlow() {
    final String _sql = "SELECT * FROM configurations ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"configurations"}, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getConfigurationCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM configurations";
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

  @Override
  public Object getConfigurationCountByUser(final String userId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM configurations WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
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
  public Object getActiveConfigurationCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM configurations WHERE isActive = 1";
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

  @Override
  public Object findByEmailPattern(final String emailPattern,
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE recipientEmail LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, emailPattern);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object findByDateRange(final Date fromDate, final Date toDate,
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE createdAt >= ? AND createdAt <= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(fromDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    _argIndex = 2;
    final Long _tmp_1 = __dateTypeConverter.fromDate(toDate);
    if (_tmp_1 == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp_1);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp_2 != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_3 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_4 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_5 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_6 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_7);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_8;
            _tmp_8 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_8 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_10;
            }
            final Date _tmpLastModified;
            final Long _tmp_11;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_11 = null;
            } else {
              _tmp_11 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_12 = __dateTypeConverter.toDate(_tmp_11);
            if (_tmp_12 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_12;
            }
            final boolean _tmpIsActive;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_13 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object findRecentlyUsed(final Date sinceDate,
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE lastUsedAt >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(sinceDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp_1 != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_2 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_3 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_4 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_5 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_6);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_7 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_9 = __dateTypeConverter.toDate(_tmp_8);
            if (_tmp_9 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_9;
            }
            final Date _tmpLastModified;
            final Long _tmp_10;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_10 = null;
            } else {
              _tmp_10 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_11 = __dateTypeConverter.toDate(_tmp_10);
            if (_tmp_11 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_11;
            }
            final boolean _tmpIsActive;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_12 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object findWithCustomMACD(
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE useCustomMACD = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object findWithEmailEnabled(
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE emailEnabled = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object countByUserAndEmail(final long userId, final String email,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM configurations WHERE userId = ? AND recipientEmail = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    _argIndex = 2;
    _statement.bindString(_argIndex, email);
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
  public Object countDefaultByUser(final long userId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM configurations WHERE userId = ? AND isDefault = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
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
  public Object findWithInvalidWatchlistSize(final int minSize, final int maxSize,
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE maxWatchlistSize < ? OR maxWatchlistSize > ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, minSize);
    _argIndex = 2;
    _statement.bindLong(_argIndex, maxSize);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object findWithInvalidMACDPeriods(
      final Continuation<? super List<ConfigurationEntity>> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE macdFastPeriod >= macdSlowPeriod";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ConfigurationEntity>>() {
      @Override
      @NonNull
      public List<ConfigurationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<ConfigurationEntity> _result = new ArrayList<ConfigurationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ConfigurationEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _item = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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
  public Object getAverageWatchlistSize(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(maxWatchlistSize) FROM configurations WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAverageScanInterval(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(scanIntervalHours) FROM configurations WHERE isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getEmailEnabledPercentage(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM configurations WHERE isActive = 1) FROM configurations WHERE emailEnabled = 1 AND isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getCustomMACDUsagePercentage(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM configurations WHERE isActive = 1) FROM configurations WHERE useCustomMACD = 1 AND isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @Nullable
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
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getActiveConfiguration(
      final Continuation<? super ConfigurationEntity> $completion) {
    final String _sql = "SELECT * FROM configurations WHERE isActive = 1 AND isDefault = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ConfigurationEntity>() {
      @Override
      @Nullable
      public ConfigurationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfEmailEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "emailEnabled");
          final int _cursorIndexOfScanFrequencyHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanFrequencyHours");
          final int _cursorIndexOfIncludeNoSignals = CursorUtil.getColumnIndexOrThrow(_cursor, "includeNoSignals");
          final int _cursorIndexOfMaxWatchlistSize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxWatchlistSize");
          final int _cursorIndexOfUseCustomMACDParams = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACDParams");
          final int _cursorIndexOfMacdFastPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdFastPeriod");
          final int _cursorIndexOfMacdSlowPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSlowPeriod");
          final int _cursorIndexOfMacdSignalPeriod = CursorUtil.getColumnIndexOrThrow(_cursor, "macdSignalPeriod");
          final int _cursorIndexOfUseCustomMACD = CursorUtil.getColumnIndexOrThrow(_cursor, "useCustomMACD");
          final int _cursorIndexOfIsDefault = CursorUtil.getColumnIndexOrThrow(_cursor, "isDefault");
          final int _cursorIndexOfLastUsedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUsedAt");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfScanIntervalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "scanIntervalHours");
          final int _cursorIndexOfPushNotificationsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "pushNotificationsEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final ConfigurationEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final boolean _tmpEmailEnabled;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfEmailEnabled);
            _tmpEmailEnabled = _tmp != 0;
            final int _tmpScanFrequencyHours;
            _tmpScanFrequencyHours = _cursor.getInt(_cursorIndexOfScanFrequencyHours);
            final boolean _tmpIncludeNoSignals;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeNoSignals);
            _tmpIncludeNoSignals = _tmp_1 != 0;
            final int _tmpMaxWatchlistSize;
            _tmpMaxWatchlistSize = _cursor.getInt(_cursorIndexOfMaxWatchlistSize);
            final boolean _tmpUseCustomMACDParams;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfUseCustomMACDParams);
            _tmpUseCustomMACDParams = _tmp_2 != 0;
            final int _tmpMacdFastPeriod;
            _tmpMacdFastPeriod = _cursor.getInt(_cursorIndexOfMacdFastPeriod);
            final int _tmpMacdSlowPeriod;
            _tmpMacdSlowPeriod = _cursor.getInt(_cursorIndexOfMacdSlowPeriod);
            final int _tmpMacdSignalPeriod;
            _tmpMacdSignalPeriod = _cursor.getInt(_cursorIndexOfMacdSignalPeriod);
            final boolean _tmpUseCustomMACD;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfUseCustomMACD);
            _tmpUseCustomMACD = _tmp_3 != 0;
            final boolean _tmpIsDefault;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsDefault);
            _tmpIsDefault = _tmp_4 != 0;
            final Date _tmpLastUsedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastUsedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastUsedAt);
            }
            _tmpLastUsedAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpRecipientEmail;
            if (_cursor.isNull(_cursorIndexOfRecipientEmail)) {
              _tmpRecipientEmail = null;
            } else {
              _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            }
            final int _tmpScanIntervalHours;
            _tmpScanIntervalHours = _cursor.getInt(_cursorIndexOfScanIntervalHours);
            final boolean _tmpPushNotificationsEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfPushNotificationsEnabled);
            _tmpPushNotificationsEnabled = _tmp_6 != 0;
            final Date _tmpCreatedAt;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_8 = __dateTypeConverter.toDate(_tmp_7);
            if (_tmp_8 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_8;
            }
            final Date _tmpLastModified;
            final Long _tmp_9;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_9 = null;
            } else {
              _tmp_9 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_10 = __dateTypeConverter.toDate(_tmp_9);
            if (_tmp_10 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_10;
            }
            final boolean _tmpIsActive;
            final int _tmp_11;
            _tmp_11 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_11 != 0;
            _result = new ConfigurationEntity(_tmpId,_tmpUserId,_tmpEmail,_tmpEmailEnabled,_tmpScanFrequencyHours,_tmpIncludeNoSignals,_tmpMaxWatchlistSize,_tmpUseCustomMACDParams,_tmpMacdFastPeriod,_tmpMacdSlowPeriod,_tmpMacdSignalPeriod,_tmpUseCustomMACD,_tmpIsDefault,_tmpLastUsedAt,_tmpRecipientEmail,_tmpScanIntervalHours,_tmpPushNotificationsEnabled,_tmpCreatedAt,_tmpLastModified,_tmpIsActive);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
