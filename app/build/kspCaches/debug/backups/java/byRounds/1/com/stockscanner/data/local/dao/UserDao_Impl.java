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
import com.stockscanner.data.local.entity.UserEntity;
import java.lang.Boolean;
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
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final DateTypeConverter __dateTypeConverter = new DateTypeConverter();

  private final EntityDeletionOrUpdateAdapter<UserEntity> __deletionAdapterOfUserEntity;

  private final EntityDeletionOrUpdateAdapter<UserEntity> __updateAdapterOfUserEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSession;

  private final SharedSQLiteStatement __preparedStmtOfClearSession;

  private final SharedSQLiteStatement __preparedStmtOfClearExpiredSessions;

  private final SharedSQLiteStatement __preparedStmtOfUpdateLastLogin;

  private final SharedSQLiteStatement __preparedStmtOfUpdateFailedLoginAttempts;

  private final SharedSQLiteStatement __preparedStmtOfResetFailedLoginAttempts;

  private final SharedSQLiteStatement __preparedStmtOfSetUserLocked;

  private final SharedSQLiteStatement __preparedStmtOfSetUserActive;

  private final SharedSQLiteStatement __preparedStmtOfSetBiometricEnabled;

  private final SharedSQLiteStatement __preparedStmtOfSetBiometricKeyAlias;

  private final SharedSQLiteStatement __preparedStmtOfDeleteInactiveUsersOlderThan;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `users` (`id`,`userId`,`username`,`email`,`passwordHash`,`passwordSalt`,`deviceId`,`sessionToken`,`sessionExpiry`,`sessionExpiresAt`,`failedLoginAttempts`,`isLocked`,`isActive`,`lastLoginAt`,`lastFailedLoginAt`,`biometricKeyAlias`,`biometricEnabled`,`lastAuthenticated`,`createdAt`,`lastModified`,`isDeleted`,`deletedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindString(2, entity.getUserId());
        if (entity.getUsername() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getUsername());
        }
        statement.bindString(4, entity.getEmail());
        if (entity.getPasswordHash() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getPasswordHash());
        }
        if (entity.getPasswordSalt() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPasswordSalt());
        }
        if (entity.getDeviceId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDeviceId());
        }
        if (entity.getSessionToken() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getSessionToken());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getSessionExpiry());
        if (_tmp == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getSessionExpiresAt());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, _tmp_1);
        }
        statement.bindLong(11, entity.getFailedLoginAttempts());
        final int _tmp_2 = entity.isLocked() ? 1 : 0;
        statement.bindLong(12, _tmp_2);
        final int _tmp_3 = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp_3);
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getLastLoginAt());
        if (_tmp_4 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_4);
        }
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastFailedLoginAt());
        if (_tmp_5 == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, _tmp_5);
        }
        if (entity.getBiometricKeyAlias() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getBiometricKeyAlias());
        }
        final int _tmp_6 = entity.getBiometricEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_6);
        final Long _tmp_7 = __dateTypeConverter.fromDate(entity.getLastAuthenticated());
        if (_tmp_7 == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, _tmp_7);
        }
        final Long _tmp_8 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_8 == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, _tmp_8);
        }
        final Long _tmp_9 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_9 == null) {
          statement.bindNull(20);
        } else {
          statement.bindLong(20, _tmp_9);
        }
        final int _tmp_10 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(21, _tmp_10);
        final Long _tmp_11 = __dateTypeConverter.fromDate(entity.getDeletedAt());
        if (_tmp_11 == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, _tmp_11);
        }
      }
    };
    this.__deletionAdapterOfUserEntity = new EntityDeletionOrUpdateAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `users` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfUserEntity = new EntityDeletionOrUpdateAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`userId` = ?,`username` = ?,`email` = ?,`passwordHash` = ?,`passwordSalt` = ?,`deviceId` = ?,`sessionToken` = ?,`sessionExpiry` = ?,`sessionExpiresAt` = ?,`failedLoginAttempts` = ?,`isLocked` = ?,`isActive` = ?,`lastLoginAt` = ?,`lastFailedLoginAt` = ?,`biometricKeyAlias` = ?,`biometricEnabled` = ?,`lastAuthenticated` = ?,`createdAt` = ?,`lastModified` = ?,`isDeleted` = ?,`deletedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindString(2, entity.getUserId());
        if (entity.getUsername() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getUsername());
        }
        statement.bindString(4, entity.getEmail());
        if (entity.getPasswordHash() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getPasswordHash());
        }
        if (entity.getPasswordSalt() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPasswordSalt());
        }
        if (entity.getDeviceId() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDeviceId());
        }
        if (entity.getSessionToken() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getSessionToken());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getSessionExpiry());
        if (_tmp == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getSessionExpiresAt());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, _tmp_1);
        }
        statement.bindLong(11, entity.getFailedLoginAttempts());
        final int _tmp_2 = entity.isLocked() ? 1 : 0;
        statement.bindLong(12, _tmp_2);
        final int _tmp_3 = entity.isActive() ? 1 : 0;
        statement.bindLong(13, _tmp_3);
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getLastLoginAt());
        if (_tmp_4 == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, _tmp_4);
        }
        final Long _tmp_5 = __dateTypeConverter.fromDate(entity.getLastFailedLoginAt());
        if (_tmp_5 == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, _tmp_5);
        }
        if (entity.getBiometricKeyAlias() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getBiometricKeyAlias());
        }
        final int _tmp_6 = entity.getBiometricEnabled() ? 1 : 0;
        statement.bindLong(17, _tmp_6);
        final Long _tmp_7 = __dateTypeConverter.fromDate(entity.getLastAuthenticated());
        if (_tmp_7 == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, _tmp_7);
        }
        final Long _tmp_8 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_8 == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, _tmp_8);
        }
        final Long _tmp_9 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_9 == null) {
          statement.bindNull(20);
        } else {
          statement.bindLong(20, _tmp_9);
        }
        final int _tmp_10 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(21, _tmp_10);
        final Long _tmp_11 = __dateTypeConverter.fromDate(entity.getDeletedAt());
        if (_tmp_11 == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, _tmp_11);
        }
        if (entity.getId() == null) {
          statement.bindNull(23);
        } else {
          statement.bindLong(23, entity.getId());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSession = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET sessionToken = ?, sessionExpiresAt = ?, lastLoginAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearSession = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET sessionToken = NULL, sessionExpiresAt = NULL WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearExpiredSessions = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET sessionToken = NULL, sessionExpiresAt = NULL WHERE sessionExpiresAt < ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateLastLogin = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET lastLoginAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateFailedLoginAttempts = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET failedLoginAttempts = ?, lastFailedLoginAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfResetFailedLoginAttempts = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET failedLoginAttempts = 0, lastFailedLoginAt = NULL WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetUserLocked = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET isLocked = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetUserActive = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET isActive = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetBiometricEnabled = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET biometricEnabled = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetBiometricKeyAlias = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET biometricKeyAlias = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteInactiveUsersOlderThan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users WHERE isActive = 0 AND createdAt < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final UserEntity user, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfUserEntity.insertAndReturnId(user);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<UserEntity> users,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfUserEntity.insertAndReturnIdsList(users);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final UserEntity user, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfUserEntity.handle(user);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final UserEntity user, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfUserEntity.handle(user);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAll(final List<UserEntity> users,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfUserEntity.handleMultiple(users);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object createUserWithSession(final UserEntity user, final String sessionToken,
      final long sessionDurationMs, final Continuation<? super UserEntity> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> UserDao.DefaultImpls.createUserWithSession(UserDao_Impl.this, user, sessionToken, sessionDurationMs, __cont), $completion);
  }

  @Override
  public Object loginUser(final long userId, final String sessionToken,
      final long sessionDurationMs, final Continuation<? super UserEntity> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> UserDao.DefaultImpls.loginUser(UserDao_Impl.this, userId, sessionToken, sessionDurationMs, __cont), $completion);
  }

  @Override
  public Object logoutUser(final long userId, final Continuation<? super Integer> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> UserDao.DefaultImpls.logoutUser(UserDao_Impl.this, userId, __cont), $completion);
  }

  @Override
  public Object lockUserAfterFailedAttempts(final long userId, final int maxAttempts,
      final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> UserDao.DefaultImpls.lockUserAfterFailedAttempts(UserDao_Impl.this, userId, maxAttempts, __cont), $completion);
  }

  @Override
  public Object performSecurityMaintenance(final Date currentTime,
      final Continuation<? super Integer> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> UserDao.DefaultImpls.performSecurityMaintenance(UserDao_Impl.this, currentTime, __cont), $completion);
  }

  @Override
  public Object deleteById(final long userId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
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
  public Object updateSession(final long userId, final String sessionToken, final Date expiresAt,
      final Date loginTime, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSession.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, sessionToken);
        _argIndex = 2;
        final Long _tmp = __dateTypeConverter.fromDate(expiresAt);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 3;
        final Long _tmp_1 = __dateTypeConverter.fromDate(loginTime);
        if (_tmp_1 == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp_1);
        }
        _argIndex = 4;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfUpdateSession.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearSession(final long userId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearSession.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfClearSession.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearExpiredSessions(final Date currentTime,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearExpiredSessions.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(currentTime);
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
          __preparedStmtOfClearExpiredSessions.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateLastLogin(final long userId, final Date loginTime,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateLastLogin.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(loginTime);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfUpdateLastLogin.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateFailedLoginAttempts(final long userId, final int attempts,
      final Date failedTime, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateFailedLoginAttempts.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, attempts);
        _argIndex = 2;
        final Long _tmp = __dateTypeConverter.fromDate(failedTime);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfUpdateFailedLoginAttempts.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object resetFailedLoginAttempts(final long userId,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfResetFailedLoginAttempts.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfResetFailedLoginAttempts.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setUserLocked(final long userId, final boolean locked,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetUserLocked.acquire();
        int _argIndex = 1;
        final int _tmp = locked ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfSetUserLocked.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setUserActive(final long userId, final boolean active,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetUserActive.acquire();
        int _argIndex = 1;
        final int _tmp = active ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfSetUserActive.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setBiometricEnabled(final long userId, final boolean enabled,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetBiometricEnabled.acquire();
        int _argIndex = 1;
        final int _tmp = enabled ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfSetBiometricEnabled.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setBiometricKeyAlias(final long userId, final String keyAlias,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetBiometricKeyAlias.acquire();
        int _argIndex = 1;
        if (keyAlias == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, keyAlias);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, userId);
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
          __preparedStmtOfSetBiometricKeyAlias.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteInactiveUsersOlderThan(final Date cutoffTime,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteInactiveUsersOlderThan.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(cutoffTime);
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
          __preparedStmtOfDeleteInactiveUsersOlderThan.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object cleanupExpiredSessions(final Date currentTime,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearExpiredSessions.acquire();
        int _argIndex = 1;
        final Long _tmp = __dateTypeConverter.fromDate(currentTime);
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
          __preparedStmtOfClearExpiredSessions.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long userId, final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Flow<UserEntity> getByIdFlow(final long userId) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getByUsername(final String username,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE username = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, username);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getByEmail(final String email, final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, email);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getByDeviceId(final String deviceId,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE deviceId = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, deviceId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getByValidSessionToken(final String sessionToken, final Date currentTime,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE sessionToken = ? AND sessionExpiresAt > ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, sessionToken);
    _argIndex = 2;
    final Long _tmp = __dateTypeConverter.fromDate(currentTime);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp_1);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_2);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_3 != 0;
            final boolean _tmpIsActive;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_4 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_6);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_7 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_8);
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
            final boolean _tmpIsDeleted;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_13 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_14;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_14 = null;
            } else {
              _tmp_14 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_14);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getAll(final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Flow<List<UserEntity>> getAllFlow() {
    final String _sql = "SELECT * FROM users ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getActiveUsers(final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users WHERE isActive = 1 ORDER BY lastLoginAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Flow<List<UserEntity>> getActiveUsersFlow() {
    final String _sql = "SELECT * FROM users WHERE isActive = 1 ORDER BY lastLoginAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getUserCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM users";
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
  public Object getActiveUserCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM users WHERE isActive = 1";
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
  public Object authenticateUser(final String username, final String passwordHash,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE username = ? AND passwordHash = ? AND isActive = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, username);
    _argIndex = 2;
    _statement.bindString(_argIndex, passwordHash);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getBiometricUser(final String deviceId,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE biometricEnabled = 1 AND deviceId = ? AND isActive = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, deviceId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _result = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getExpiredSessions(final Date currentTime,
      final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users WHERE sessionExpiresAt < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(currentTime);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp_1);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_2);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_3 != 0;
            final boolean _tmpIsActive;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_4 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_6);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_7 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_8);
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
            final boolean _tmpIsDeleted;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_13 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_14;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_14 = null;
            } else {
              _tmp_14 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_14);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getUsersWithExcessiveFailedAttempts(final int maxAttempts,
      final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users WHERE failedLoginAttempts >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, maxAttempts);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getLockedUsers(final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users WHERE isLocked = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_1);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_2 != 0;
            final boolean _tmpIsActive;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_3 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_4);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_6;
            _tmp_6 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_6 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_7;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_7 = null;
            } else {
              _tmp_7 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_7);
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
            final boolean _tmpIsDeleted;
            final int _tmp_12;
            _tmp_12 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_12 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_13;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_13 = null;
            } else {
              _tmp_13 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_13);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
  public Object getInactiveUsers(final Date cutoffTime,
      final Continuation<? super List<UserEntity>> $completion) {
    final String _sql = "SELECT * FROM users WHERE lastLoginAt < ? AND isActive = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(cutoffTime);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<UserEntity>>() {
      @Override
      @NonNull
      public List<UserEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfUsername = CursorUtil.getColumnIndexOrThrow(_cursor, "username");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPasswordHash = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordHash");
          final int _cursorIndexOfPasswordSalt = CursorUtil.getColumnIndexOrThrow(_cursor, "passwordSalt");
          final int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
          final int _cursorIndexOfSessionToken = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionToken");
          final int _cursorIndexOfSessionExpiry = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiry");
          final int _cursorIndexOfSessionExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sessionExpiresAt");
          final int _cursorIndexOfFailedLoginAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "failedLoginAttempts");
          final int _cursorIndexOfIsLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "isLocked");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastLoginAt");
          final int _cursorIndexOfLastFailedLoginAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastFailedLoginAt");
          final int _cursorIndexOfBiometricKeyAlias = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricKeyAlias");
          final int _cursorIndexOfBiometricEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "biometricEnabled");
          final int _cursorIndexOfLastAuthenticated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAuthenticated");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final int _cursorIndexOfIsDeleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isDeleted");
          final int _cursorIndexOfDeletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedAt");
          final List<UserEntity> _result = new ArrayList<UserEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UserEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpUsername;
            if (_cursor.isNull(_cursorIndexOfUsername)) {
              _tmpUsername = null;
            } else {
              _tmpUsername = _cursor.getString(_cursorIndexOfUsername);
            }
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPasswordHash;
            if (_cursor.isNull(_cursorIndexOfPasswordHash)) {
              _tmpPasswordHash = null;
            } else {
              _tmpPasswordHash = _cursor.getString(_cursorIndexOfPasswordHash);
            }
            final String _tmpPasswordSalt;
            if (_cursor.isNull(_cursorIndexOfPasswordSalt)) {
              _tmpPasswordSalt = null;
            } else {
              _tmpPasswordSalt = _cursor.getString(_cursorIndexOfPasswordSalt);
            }
            final String _tmpDeviceId;
            if (_cursor.isNull(_cursorIndexOfDeviceId)) {
              _tmpDeviceId = null;
            } else {
              _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
            }
            final String _tmpSessionToken;
            if (_cursor.isNull(_cursorIndexOfSessionToken)) {
              _tmpSessionToken = null;
            } else {
              _tmpSessionToken = _cursor.getString(_cursorIndexOfSessionToken);
            }
            final Date _tmpSessionExpiry;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSessionExpiry)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfSessionExpiry);
            }
            _tmpSessionExpiry = __dateTypeConverter.toDate(_tmp_1);
            final Date _tmpSessionExpiresAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSessionExpiresAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSessionExpiresAt);
            }
            _tmpSessionExpiresAt = __dateTypeConverter.toDate(_tmp_2);
            final int _tmpFailedLoginAttempts;
            _tmpFailedLoginAttempts = _cursor.getInt(_cursorIndexOfFailedLoginAttempts);
            final boolean _tmpIsLocked;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsLocked);
            _tmpIsLocked = _tmp_3 != 0;
            final boolean _tmpIsActive;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp_4 != 0;
            final Date _tmpLastLoginAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfLastLoginAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfLastLoginAt);
            }
            _tmpLastLoginAt = __dateTypeConverter.toDate(_tmp_5);
            final Date _tmpLastFailedLoginAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastFailedLoginAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastFailedLoginAt);
            }
            _tmpLastFailedLoginAt = __dateTypeConverter.toDate(_tmp_6);
            final String _tmpBiometricKeyAlias;
            if (_cursor.isNull(_cursorIndexOfBiometricKeyAlias)) {
              _tmpBiometricKeyAlias = null;
            } else {
              _tmpBiometricKeyAlias = _cursor.getString(_cursorIndexOfBiometricKeyAlias);
            }
            final boolean _tmpBiometricEnabled;
            final int _tmp_7;
            _tmp_7 = _cursor.getInt(_cursorIndexOfBiometricEnabled);
            _tmpBiometricEnabled = _tmp_7 != 0;
            final Date _tmpLastAuthenticated;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfLastAuthenticated)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfLastAuthenticated);
            }
            _tmpLastAuthenticated = __dateTypeConverter.toDate(_tmp_8);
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
            final boolean _tmpIsDeleted;
            final int _tmp_13;
            _tmp_13 = _cursor.getInt(_cursorIndexOfIsDeleted);
            _tmpIsDeleted = _tmp_13 != 0;
            final Date _tmpDeletedAt;
            final Long _tmp_14;
            if (_cursor.isNull(_cursorIndexOfDeletedAt)) {
              _tmp_14 = null;
            } else {
              _tmp_14 = _cursor.getLong(_cursorIndexOfDeletedAt);
            }
            _tmpDeletedAt = __dateTypeConverter.toDate(_tmp_14);
            _item = new UserEntity(_tmpId,_tmpUserId,_tmpUsername,_tmpEmail,_tmpPasswordHash,_tmpPasswordSalt,_tmpDeviceId,_tmpSessionToken,_tmpSessionExpiry,_tmpSessionExpiresAt,_tmpFailedLoginAttempts,_tmpIsLocked,_tmpIsActive,_tmpLastLoginAt,_tmpLastFailedLoginAt,_tmpBiometricKeyAlias,_tmpBiometricEnabled,_tmpLastAuthenticated,_tmpCreatedAt,_tmpLastModified,_tmpIsDeleted,_tmpDeletedAt);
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
