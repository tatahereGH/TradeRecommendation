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
import com.stockscanner.data.local.entity.ReportEntity;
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
public final class ReportDao_Impl implements ReportDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ReportEntity> __insertionAdapterOfReportEntity;

  private final DateTypeConverter __dateTypeConverter = new DateTypeConverter();

  private final EntityDeletionOrUpdateAdapter<ReportEntity> __deletionAdapterOfReportEntity;

  private final EntityDeletionOrUpdateAdapter<ReportEntity> __updateAdapterOfReportEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfDeleteByConfigurationId;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOlderThan;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAll;

  private final SharedSQLiteStatement __preparedStmtOfUpdateGenerationStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateDeliveryStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateRetryInfo;

  private final SharedSQLiteStatement __preparedStmtOfUpdateErrorMessage;

  private final SharedSQLiteStatement __preparedStmtOfUpdateSmtpResponse;

  private final SharedSQLiteStatement __preparedStmtOfUpdateContent;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldDeliveredReports;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldFailedReports;

  private final SharedSQLiteStatement __preparedStmtOfClearOldReportContent;

  public ReportDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReportEntity = new EntityInsertionAdapter<ReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `reports` (`id`,`configurationId`,`reportType`,`subject`,`recipientEmail`,`totalScanned`,`buySignalsFound`,`generationStatus`,`deliveryStatus`,`htmlContent`,`textContent`,`contentSizeBytes`,`generationTimeMs`,`deliveryTimeMs`,`generatedAt`,`sentAt`,`errorMessage`,`retryCount`,`maxRetries`,`nextRetryAt`,`smtpResponse`,`createdAt`,`lastModified`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReportEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getReportType());
        statement.bindString(4, entity.getSubject());
        statement.bindString(5, entity.getRecipientEmail());
        statement.bindLong(6, entity.getTotalScanned());
        statement.bindLong(7, entity.getBuySignalsFound());
        statement.bindString(8, entity.getGenerationStatus());
        statement.bindString(9, entity.getDeliveryStatus());
        if (entity.getHtmlContent() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getHtmlContent());
        }
        if (entity.getTextContent() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getTextContent());
        }
        if (entity.getContentSizeBytes() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getContentSizeBytes());
        }
        if (entity.getGenerationTimeMs() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getGenerationTimeMs());
        }
        if (entity.getDeliveryTimeMs() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getDeliveryTimeMs());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getGeneratedAt());
        if (_tmp == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getSentAt());
        if (_tmp_1 == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, _tmp_1);
        }
        if (entity.getErrorMessage() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getErrorMessage());
        }
        statement.bindLong(18, entity.getRetryCount());
        statement.bindLong(19, entity.getMaxRetries());
        final Long _tmp_2 = __dateTypeConverter.fromDate(entity.getNextRetryAt());
        if (_tmp_2 == null) {
          statement.bindNull(20);
        } else {
          statement.bindLong(20, _tmp_2);
        }
        if (entity.getSmtpResponse() == null) {
          statement.bindNull(21);
        } else {
          statement.bindString(21, entity.getSmtpResponse());
        }
        final Long _tmp_3 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_3 == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, _tmp_3);
        }
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_4 == null) {
          statement.bindNull(23);
        } else {
          statement.bindLong(23, _tmp_4);
        }
      }
    };
    this.__deletionAdapterOfReportEntity = new EntityDeletionOrUpdateAdapter<ReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `reports` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReportEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfReportEntity = new EntityDeletionOrUpdateAdapter<ReportEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `reports` SET `id` = ?,`configurationId` = ?,`reportType` = ?,`subject` = ?,`recipientEmail` = ?,`totalScanned` = ?,`buySignalsFound` = ?,`generationStatus` = ?,`deliveryStatus` = ?,`htmlContent` = ?,`textContent` = ?,`contentSizeBytes` = ?,`generationTimeMs` = ?,`deliveryTimeMs` = ?,`generatedAt` = ?,`sentAt` = ?,`errorMessage` = ?,`retryCount` = ?,`maxRetries` = ?,`nextRetryAt` = ?,`smtpResponse` = ?,`createdAt` = ?,`lastModified` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ReportEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindLong(1, entity.getId());
        }
        statement.bindLong(2, entity.getConfigurationId());
        statement.bindString(3, entity.getReportType());
        statement.bindString(4, entity.getSubject());
        statement.bindString(5, entity.getRecipientEmail());
        statement.bindLong(6, entity.getTotalScanned());
        statement.bindLong(7, entity.getBuySignalsFound());
        statement.bindString(8, entity.getGenerationStatus());
        statement.bindString(9, entity.getDeliveryStatus());
        if (entity.getHtmlContent() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getHtmlContent());
        }
        if (entity.getTextContent() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getTextContent());
        }
        if (entity.getContentSizeBytes() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getContentSizeBytes());
        }
        if (entity.getGenerationTimeMs() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getGenerationTimeMs());
        }
        if (entity.getDeliveryTimeMs() == null) {
          statement.bindNull(14);
        } else {
          statement.bindLong(14, entity.getDeliveryTimeMs());
        }
        final Long _tmp = __dateTypeConverter.fromDate(entity.getGeneratedAt());
        if (_tmp == null) {
          statement.bindNull(15);
        } else {
          statement.bindLong(15, _tmp);
        }
        final Long _tmp_1 = __dateTypeConverter.fromDate(entity.getSentAt());
        if (_tmp_1 == null) {
          statement.bindNull(16);
        } else {
          statement.bindLong(16, _tmp_1);
        }
        if (entity.getErrorMessage() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getErrorMessage());
        }
        statement.bindLong(18, entity.getRetryCount());
        statement.bindLong(19, entity.getMaxRetries());
        final Long _tmp_2 = __dateTypeConverter.fromDate(entity.getNextRetryAt());
        if (_tmp_2 == null) {
          statement.bindNull(20);
        } else {
          statement.bindLong(20, _tmp_2);
        }
        if (entity.getSmtpResponse() == null) {
          statement.bindNull(21);
        } else {
          statement.bindString(21, entity.getSmtpResponse());
        }
        final Long _tmp_3 = __dateTypeConverter.fromDate(entity.getCreatedAt());
        if (_tmp_3 == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, _tmp_3);
        }
        final Long _tmp_4 = __dateTypeConverter.fromDate(entity.getLastModified());
        if (_tmp_4 == null) {
          statement.bindNull(23);
        } else {
          statement.bindLong(23, _tmp_4);
        }
        if (entity.getId() == null) {
          statement.bindNull(24);
        } else {
          statement.bindLong(24, entity.getId());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteByConfigurationId = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE configurationId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOlderThan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE generatedAt < ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateGenerationStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET generationStatus = ?, generationTimeMs = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateDeliveryStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET deliveryStatus = ?, deliveryTimeMs = ?, sentAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateRetryInfo = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET retryCount = ?, nextRetryAt = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateErrorMessage = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET errorMessage = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateSmtpResponse = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET smtpResponse = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateContent = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET htmlContent = ?, textContent = ?, contentSizeBytes = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldDeliveredReports = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE deliveryStatus = 'DELIVERED' AND generatedAt < ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldFailedReports = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM reports WHERE deliveryStatus = 'FAILED' AND retryCount >= maxRetries AND generatedAt < ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearOldReportContent = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE reports SET htmlContent = NULL, textContent = NULL WHERE generatedAt < ? AND deliveryStatus = 'DELIVERED'";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ReportEntity report, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfReportEntity.insertAndReturnId(report);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<ReportEntity> reports,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfReportEntity.insertAndReturnIdsList(reports);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final ReportEntity report, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfReportEntity.handle(report);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ReportEntity report, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfReportEntity.handle(report);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAll(final List<ReportEntity> reports,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfReportEntity.handleMultiple(reports);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object createAndStartReport(final long configId, final String recipientEmail,
      final int totalScanned, final int buySignalsFound,
      final Continuation<? super ReportEntity> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ReportDao.DefaultImpls.createAndStartReport(ReportDao_Impl.this, configId, recipientEmail, totalScanned, buySignalsFound, __cont), $completion);
  }

  @Override
  public Object completeReportGeneration(final long reportId, final String htmlContent,
      final String textContent, final long generationTimeMs,
      final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ReportDao.DefaultImpls.completeReportGeneration(ReportDao_Impl.this, reportId, htmlContent, textContent, generationTimeMs, __cont), $completion);
  }

  @Override
  public Object completeReportDelivery(final long reportId, final long deliveryTimeMs,
      final String smtpResponse, final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ReportDao.DefaultImpls.completeReportDelivery(ReportDao_Impl.this, reportId, deliveryTimeMs, smtpResponse, __cont), $completion);
  }

  @Override
  public Object markReportForRetry(final long reportId, final String errorMessage,
      final Continuation<? super Boolean> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ReportDao.DefaultImpls.markReportForRetry(ReportDao_Impl.this, reportId, errorMessage, __cont), $completion);
  }

  @Override
  public Object performMaintenanceCleanup(final int retentionDays,
      final Continuation<? super Integer> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> ReportDao.DefaultImpls.performMaintenanceCleanup(ReportDao_Impl.this, retentionDays, __cont), $completion);
  }

  @Override
  public Object deleteById(final long reportId, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, reportId);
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
  public Object deleteOlderThan(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOlderThan.acquire();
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
          __preparedStmtOfDeleteOlderThan.release(_stmt);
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
  public Object updateGenerationStatus(final long reportId, final String status, final Long timeMs,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateGenerationStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        if (timeMs == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, timeMs);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateGenerationStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDeliveryStatus(final long reportId, final String status, final Long timeMs,
      final Date sentAt, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateDeliveryStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        if (timeMs == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, timeMs);
        }
        _argIndex = 3;
        final Long _tmp = __dateTypeConverter.fromDate(sentAt);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 4;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateDeliveryStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateRetryInfo(final long reportId, final int retryCount, final Date nextRetryAt,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateRetryInfo.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, retryCount);
        _argIndex = 2;
        final Long _tmp = __dateTypeConverter.fromDate(nextRetryAt);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, _tmp);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateRetryInfo.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateErrorMessage(final long reportId, final String errorMessage,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateErrorMessage.acquire();
        int _argIndex = 1;
        if (errorMessage == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, errorMessage);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateErrorMessage.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSmtpResponse(final long reportId, final String response,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateSmtpResponse.acquire();
        int _argIndex = 1;
        if (response == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, response);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateSmtpResponse.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateContent(final long reportId, final String htmlContent,
      final String textContent, final Long sizeBytes,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateContent.acquire();
        int _argIndex = 1;
        if (htmlContent == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, htmlContent);
        }
        _argIndex = 2;
        if (textContent == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, textContent);
        }
        _argIndex = 3;
        if (sizeBytes == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, sizeBytes);
        }
        _argIndex = 4;
        _stmt.bindLong(_argIndex, reportId);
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
          __preparedStmtOfUpdateContent.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldDeliveredReports(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldDeliveredReports.acquire();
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
          __preparedStmtOfDeleteOldDeliveredReports.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldFailedReports(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldFailedReports.acquire();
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
          __preparedStmtOfDeleteOldFailedReports.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearOldReportContent(final Date cutoffDate,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearOldReportContent.acquire();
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
          __preparedStmtOfClearOldReportContent.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getById(final long reportId, final Continuation<? super ReportEntity> $completion) {
    final String _sql = "SELECT * FROM reports WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, reportId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ReportEntity>() {
      @Override
      @Nullable
      public ReportEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final ReportEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _result = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Flow<ReportEntity> getByIdFlow(final long reportId) {
    final String _sql = "SELECT * FROM reports WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, reportId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<ReportEntity>() {
      @Override
      @Nullable
      public ReportEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final ReportEntity _result;
          if (_cursor.moveToFirst()) {
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _result = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByConfigurationId(final long configId,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE configurationId = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Flow<List<ReportEntity>> getByConfigurationIdFlow(final long configId) {
    final String _sql = "SELECT * FROM reports WHERE configurationId = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, configId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByRecipientEmail(final String email,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE recipientEmail = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, email);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Flow<List<ReportEntity>> getByRecipientEmailFlow(final String email) {
    final String _sql = "SELECT * FROM reports WHERE recipientEmail = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, email);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getAll(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Flow<List<ReportEntity>> getAllFlow() {
    final String _sql = "SELECT * FROM reports ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"reports"}, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByGenerationStatus(final String status,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE generationStatus = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, status);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByDeliveryStatus(final String status,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, status);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getPendingGeneration(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE generationStatus = 'PENDING' OR generationStatus = 'GENERATING' ORDER BY generatedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getPendingDelivery(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus = 'PENDING' OR deliveryStatus = 'SENDING' ORDER BY generatedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getDeliveredReports(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus = 'DELIVERED' ORDER BY sentAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getFailedReports(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus = 'FAILED' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsForRetry(final Date currentTime,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus IN ('PENDING', 'RETRYING') AND retryCount < maxRetries AND (nextRetryAt IS NULL OR nextRetryAt <= ?) ORDER BY generatedAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(currentTime);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_2;
            }
            final Date _tmpSentAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_4);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_6;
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
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getExceededMaxRetries(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE retryCount >= maxRetries AND deliveryStatus != 'DELIVERED' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getRetryingReports(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryStatus = 'RETRYING' ORDER BY nextRetryAt ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByReportType(final String type,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE reportType = ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, type);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getWeeklyReports(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE reportType = 'WEEKLY_SCAN' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getDailyReports(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE reportType = 'DAILY_SCAN' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getByDateRange(final Date fromDate, final Date toDate,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE generatedAt >= ? AND generatedAt <= ? ORDER BY generatedAt DESC";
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
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_3 = __dateTypeConverter.toDate(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_3;
            }
            final Date _tmpSentAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_4);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_7;
            }
            final Date _tmpLastModified;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_9 = __dateTypeConverter.toDate(_tmp_8);
            if (_tmp_9 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_9;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getBySentDateRange(final Date fromDate, final Date toDate,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE sentAt >= ? AND sentAt <= ? ORDER BY sentAt DESC";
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
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_3 = __dateTypeConverter.toDate(_tmp_2);
            if (_tmp_3 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_3;
            }
            final Date _tmpSentAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_4);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_5);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_7;
            }
            final Date _tmpLastModified;
            final Long _tmp_8;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_8 = null;
            } else {
              _tmp_8 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_9 = __dateTypeConverter.toDate(_tmp_8);
            if (_tmp_9 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_9;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getRecentReports(final Date sinceDate,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE generatedAt >= ? ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(sinceDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_2 = __dateTypeConverter.toDate(_tmp_1);
            if (_tmp_2 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_2;
            }
            final Date _tmpSentAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_4);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_5;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_5 = null;
            } else {
              _tmp_5 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_6 = __dateTypeConverter.toDate(_tmp_5);
            if (_tmp_6 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_6;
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
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsWithBuySignals(
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE buySignalsFound > 0 ORDER BY buySignalsFound DESC, generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsWithoutBuySignals(
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE buySignalsFound = 0 ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsByGenerationTime(
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE generationTimeMs IS NOT NULL ORDER BY generationTimeMs ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsByDeliveryTime(
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE deliveryTimeMs IS NOT NULL ORDER BY deliveryTimeMs ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getLargeReports(final long minSize,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE contentSizeBytes > ? ORDER BY contentSizeBytes DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, minSize);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsWithHtmlContent(
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE htmlContent IS NOT NULL ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportsWithErrors(final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE errorMessage IS NOT NULL ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object getReportCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports";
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
  public Object getReportCountByConfig(final long configId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE configurationId = ?";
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
  public Object getReportCountByEmail(final String email,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE recipientEmail = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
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
  public Object getDeliveredReportCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE deliveryStatus = 'DELIVERED'";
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
  public Object getFailedReportCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE deliveryStatus = 'FAILED'";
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
  public Object getReportsWithSignalsCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE buySignalsFound > 0";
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
  public Object getRecentReportCount(final Date sinceDate,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM reports WHERE generatedAt >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final Long _tmp = __dateTypeConverter.fromDate(sinceDate);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindLong(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(0);
            _result = _tmp_1;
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
  public Object getUniqueRecipientCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(DISTINCT recipientEmail) FROM reports";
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
  public Object getUniqueConfigurationCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(DISTINCT configurationId) FROM reports";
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
  public Object getAverageScannedCount(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(totalScanned) FROM reports WHERE totalScanned > 0";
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
  public Object getAverageBuySignalsFound(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(buySignalsFound) FROM reports";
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
  public Object getAverageBuySignalRate(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(CAST(buySignalsFound AS REAL) / totalScanned * 100) FROM reports WHERE totalScanned > 0";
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
  public Object getAverageGenerationTime(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(generationTimeMs) FROM reports WHERE generationTimeMs IS NOT NULL";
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
  public Object getAverageDeliveryTime(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(deliveryTimeMs) FROM reports WHERE deliveryTimeMs IS NOT NULL";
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
  public Object getAverageContentSize(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(contentSizeBytes) FROM reports WHERE contentSizeBytes IS NOT NULL";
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
  public Object getAverageRetryCount(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(retryCount) FROM reports WHERE deliveryStatus = 'DELIVERED'";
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
  public Object getDeliverySuccessRate(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT COUNT(*) * 100.0 / (SELECT COUNT(*) FROM reports) FROM reports WHERE deliveryStatus = 'DELIVERED'";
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
  public Object getTopRecipients(final int limit,
      final Continuation<? super List<ReportDao.RecipientReportCount>> $completion) {
    final String _sql = "SELECT recipientEmail, COUNT(*) as report_count FROM reports GROUP BY recipientEmail ORDER BY report_count DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportDao.RecipientReportCount>>() {
      @Override
      @NonNull
      public List<ReportDao.RecipientReportCount> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRecipientEmail = 0;
          final int _cursorIndexOfReportCount = 1;
          final List<ReportDao.RecipientReportCount> _result = new ArrayList<ReportDao.RecipientReportCount>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportDao.RecipientReportCount _item;
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpReport_count;
            _tmpReport_count = _cursor.getInt(_cursorIndexOfReportCount);
            _item = new ReportDao.RecipientReportCount(_tmpRecipientEmail,_tmpReport_count);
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
  public Object getTopConfigurations(final int limit,
      final Continuation<? super List<ReportDao.ConfigReportCount>> $completion) {
    final String _sql = "SELECT configurationId, COUNT(*) as report_count FROM reports GROUP BY configurationId ORDER BY report_count DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportDao.ConfigReportCount>>() {
      @Override
      @NonNull
      public List<ReportDao.ConfigReportCount> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfConfigurationId = 0;
          final int _cursorIndexOfReportCount = 1;
          final List<ReportDao.ConfigReportCount> _result = new ArrayList<ReportDao.ConfigReportCount>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportDao.ConfigReportCount _item;
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final int _tmpReport_count;
            _tmpReport_count = _cursor.getInt(_cursorIndexOfReportCount);
            _item = new ReportDao.ConfigReportCount(_tmpConfigurationId,_tmpReport_count);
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
  public Object getBestPerformingRecipients(final int limit,
      final Continuation<? super List<ReportDao.RecipientPerformance>> $completion) {
    final String _sql = "SELECT recipientEmail, AVG(CAST(buySignalsFound AS REAL) / totalScanned * 100) as avg_signal_rate FROM reports WHERE totalScanned > 0 GROUP BY recipientEmail ORDER BY avg_signal_rate DESC LIMIT ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, limit);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportDao.RecipientPerformance>>() {
      @Override
      @NonNull
      public List<ReportDao.RecipientPerformance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfRecipientEmail = 0;
          final int _cursorIndexOfAvgSignalRate = 1;
          final List<ReportDao.RecipientPerformance> _result = new ArrayList<ReportDao.RecipientPerformance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportDao.RecipientPerformance _item;
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final double _tmpAvg_signal_rate;
            _tmpAvg_signal_rate = _cursor.getDouble(_cursorIndexOfAvgSignalRate);
            _item = new ReportDao.RecipientPerformance(_tmpRecipientEmail,_tmpAvg_signal_rate);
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
  public Object searchReports(final String searchTerm,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE subject LIKE '%' || ? || '%' OR recipientEmail LIKE '%' || ? || '%' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, searchTerm);
    _argIndex = 2;
    _statement.bindString(_argIndex, searchTerm);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
  public Object searchByErrorMessage(final String errorPattern,
      final Continuation<? super List<ReportEntity>> $completion) {
    final String _sql = "SELECT * FROM reports WHERE errorMessage LIKE '%' || ? || '%' ORDER BY generatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, errorPattern);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReportEntity>>() {
      @Override
      @NonNull
      public List<ReportEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfConfigurationId = CursorUtil.getColumnIndexOrThrow(_cursor, "configurationId");
          final int _cursorIndexOfReportType = CursorUtil.getColumnIndexOrThrow(_cursor, "reportType");
          final int _cursorIndexOfSubject = CursorUtil.getColumnIndexOrThrow(_cursor, "subject");
          final int _cursorIndexOfRecipientEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientEmail");
          final int _cursorIndexOfTotalScanned = CursorUtil.getColumnIndexOrThrow(_cursor, "totalScanned");
          final int _cursorIndexOfBuySignalsFound = CursorUtil.getColumnIndexOrThrow(_cursor, "buySignalsFound");
          final int _cursorIndexOfGenerationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "generationStatus");
          final int _cursorIndexOfDeliveryStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryStatus");
          final int _cursorIndexOfHtmlContent = CursorUtil.getColumnIndexOrThrow(_cursor, "htmlContent");
          final int _cursorIndexOfTextContent = CursorUtil.getColumnIndexOrThrow(_cursor, "textContent");
          final int _cursorIndexOfContentSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "contentSizeBytes");
          final int _cursorIndexOfGenerationTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "generationTimeMs");
          final int _cursorIndexOfDeliveryTimeMs = CursorUtil.getColumnIndexOrThrow(_cursor, "deliveryTimeMs");
          final int _cursorIndexOfGeneratedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "generatedAt");
          final int _cursorIndexOfSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "sentAt");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfMaxRetries = CursorUtil.getColumnIndexOrThrow(_cursor, "maxRetries");
          final int _cursorIndexOfNextRetryAt = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryAt");
          final int _cursorIndexOfSmtpResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "smtpResponse");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfLastModified = CursorUtil.getColumnIndexOrThrow(_cursor, "lastModified");
          final List<ReportEntity> _result = new ArrayList<ReportEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReportEntity _item;
            final Long _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getLong(_cursorIndexOfId);
            }
            final long _tmpConfigurationId;
            _tmpConfigurationId = _cursor.getLong(_cursorIndexOfConfigurationId);
            final String _tmpReportType;
            _tmpReportType = _cursor.getString(_cursorIndexOfReportType);
            final String _tmpSubject;
            _tmpSubject = _cursor.getString(_cursorIndexOfSubject);
            final String _tmpRecipientEmail;
            _tmpRecipientEmail = _cursor.getString(_cursorIndexOfRecipientEmail);
            final int _tmpTotalScanned;
            _tmpTotalScanned = _cursor.getInt(_cursorIndexOfTotalScanned);
            final int _tmpBuySignalsFound;
            _tmpBuySignalsFound = _cursor.getInt(_cursorIndexOfBuySignalsFound);
            final String _tmpGenerationStatus;
            _tmpGenerationStatus = _cursor.getString(_cursorIndexOfGenerationStatus);
            final String _tmpDeliveryStatus;
            _tmpDeliveryStatus = _cursor.getString(_cursorIndexOfDeliveryStatus);
            final String _tmpHtmlContent;
            if (_cursor.isNull(_cursorIndexOfHtmlContent)) {
              _tmpHtmlContent = null;
            } else {
              _tmpHtmlContent = _cursor.getString(_cursorIndexOfHtmlContent);
            }
            final String _tmpTextContent;
            if (_cursor.isNull(_cursorIndexOfTextContent)) {
              _tmpTextContent = null;
            } else {
              _tmpTextContent = _cursor.getString(_cursorIndexOfTextContent);
            }
            final Long _tmpContentSizeBytes;
            if (_cursor.isNull(_cursorIndexOfContentSizeBytes)) {
              _tmpContentSizeBytes = null;
            } else {
              _tmpContentSizeBytes = _cursor.getLong(_cursorIndexOfContentSizeBytes);
            }
            final Long _tmpGenerationTimeMs;
            if (_cursor.isNull(_cursorIndexOfGenerationTimeMs)) {
              _tmpGenerationTimeMs = null;
            } else {
              _tmpGenerationTimeMs = _cursor.getLong(_cursorIndexOfGenerationTimeMs);
            }
            final Long _tmpDeliveryTimeMs;
            if (_cursor.isNull(_cursorIndexOfDeliveryTimeMs)) {
              _tmpDeliveryTimeMs = null;
            } else {
              _tmpDeliveryTimeMs = _cursor.getLong(_cursorIndexOfDeliveryTimeMs);
            }
            final Date _tmpGeneratedAt;
            final Long _tmp;
            if (_cursor.isNull(_cursorIndexOfGeneratedAt)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getLong(_cursorIndexOfGeneratedAt);
            }
            final Date _tmp_1 = __dateTypeConverter.toDate(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpGeneratedAt = _tmp_1;
            }
            final Date _tmpSentAt;
            final Long _tmp_2;
            if (_cursor.isNull(_cursorIndexOfSentAt)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getLong(_cursorIndexOfSentAt);
            }
            _tmpSentAt = __dateTypeConverter.toDate(_tmp_2);
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final int _tmpMaxRetries;
            _tmpMaxRetries = _cursor.getInt(_cursorIndexOfMaxRetries);
            final Date _tmpNextRetryAt;
            final Long _tmp_3;
            if (_cursor.isNull(_cursorIndexOfNextRetryAt)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getLong(_cursorIndexOfNextRetryAt);
            }
            _tmpNextRetryAt = __dateTypeConverter.toDate(_tmp_3);
            final String _tmpSmtpResponse;
            if (_cursor.isNull(_cursorIndexOfSmtpResponse)) {
              _tmpSmtpResponse = null;
            } else {
              _tmpSmtpResponse = _cursor.getString(_cursorIndexOfSmtpResponse);
            }
            final Date _tmpCreatedAt;
            final Long _tmp_4;
            if (_cursor.isNull(_cursorIndexOfCreatedAt)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getLong(_cursorIndexOfCreatedAt);
            }
            final Date _tmp_5 = __dateTypeConverter.toDate(_tmp_4);
            if (_tmp_5 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpCreatedAt = _tmp_5;
            }
            final Date _tmpLastModified;
            final Long _tmp_6;
            if (_cursor.isNull(_cursorIndexOfLastModified)) {
              _tmp_6 = null;
            } else {
              _tmp_6 = _cursor.getLong(_cursorIndexOfLastModified);
            }
            final Date _tmp_7 = __dateTypeConverter.toDate(_tmp_6);
            if (_tmp_7 == null) {
              throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
            } else {
              _tmpLastModified = _tmp_7;
            }
            _item = new ReportEntity(_tmpId,_tmpConfigurationId,_tmpReportType,_tmpSubject,_tmpRecipientEmail,_tmpTotalScanned,_tmpBuySignalsFound,_tmpGenerationStatus,_tmpDeliveryStatus,_tmpHtmlContent,_tmpTextContent,_tmpContentSizeBytes,_tmpGenerationTimeMs,_tmpDeliveryTimeMs,_tmpGeneratedAt,_tmpSentAt,_tmpErrorMessage,_tmpRetryCount,_tmpMaxRetries,_tmpNextRetryAt,_tmpSmtpResponse,_tmpCreatedAt,_tmpLastModified);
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
