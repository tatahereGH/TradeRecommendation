package com.stockscanner.data.local.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.stockscanner.data.local.dao.ConfigurationDao;
import com.stockscanner.data.local.dao.ConfigurationDao_Impl;
import com.stockscanner.data.local.dao.ReportDao;
import com.stockscanner.data.local.dao.ReportDao_Impl;
import com.stockscanner.data.local.dao.ScanResultDao;
import com.stockscanner.data.local.dao.ScanResultDao_Impl;
import com.stockscanner.data.local.dao.UserDao;
import com.stockscanner.data.local.dao.UserDao_Impl;
import com.stockscanner.data.local.dao.WatchlistItemDao;
import com.stockscanner.data.local.dao.WatchlistItemDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class StockScannerDatabase_Impl extends StockScannerDatabase {
  private volatile UserDao _userDao;

  private volatile ConfigurationDao _configurationDao;

  private volatile WatchlistItemDao _watchlistItemDao;

  private volatile ScanResultDao _scanResultDao;

  private volatile ReportDao _reportDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `userId` TEXT NOT NULL, `username` TEXT, `email` TEXT NOT NULL, `passwordHash` TEXT, `passwordSalt` TEXT, `deviceId` TEXT, `sessionToken` TEXT, `sessionExpiry` INTEGER, `sessionExpiresAt` INTEGER, `failedLoginAttempts` INTEGER NOT NULL, `isLocked` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `lastLoginAt` INTEGER, `lastFailedLoginAt` INTEGER, `biometricKeyAlias` TEXT, `biometricEnabled` INTEGER NOT NULL, `lastAuthenticated` INTEGER, `createdAt` INTEGER NOT NULL, `lastModified` INTEGER NOT NULL, `isDeleted` INTEGER NOT NULL, `deletedAt` INTEGER)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_users_userId` ON `users` (`userId`)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_users_email` ON `users` (`email`)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_users_sessionToken` ON `users` (`sessionToken`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `configurations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `userId` TEXT NOT NULL, `email` TEXT NOT NULL, `emailEnabled` INTEGER NOT NULL, `scanFrequencyHours` INTEGER NOT NULL, `includeNoSignals` INTEGER NOT NULL, `maxWatchlistSize` INTEGER NOT NULL, `useCustomMACDParams` INTEGER NOT NULL, `macdFastPeriod` INTEGER NOT NULL, `macdSlowPeriod` INTEGER NOT NULL, `macdSignalPeriod` INTEGER NOT NULL, `useCustomMACD` INTEGER NOT NULL, `isDefault` INTEGER NOT NULL, `lastUsedAt` INTEGER, `recipientEmail` TEXT, `scanIntervalHours` INTEGER NOT NULL, `pushNotificationsEnabled` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `lastModified` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`userId`) ON UPDATE CASCADE ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_configurations_userId` ON `configurations` (`userId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_configurations_createdAt` ON `configurations` (`createdAt`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_configurations_lastModified` ON `configurations` (`lastModified`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `watchlist_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `configurationId` INTEGER NOT NULL, `ticker` TEXT NOT NULL, `position` INTEGER NOT NULL, `displayName` TEXT, `notes` TEXT, `createdAt` INTEGER NOT NULL, `lastScannedAt` INTEGER, `addedReason` TEXT, `isActive` INTEGER NOT NULL, `includeInScan` INTEGER NOT NULL, `addedAt` INTEGER NOT NULL, `lastModified` INTEGER NOT NULL, `deactivatedAt` INTEGER, FOREIGN KEY(`configurationId`) REFERENCES `configurations`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_watchlist_items_configurationId_ticker` ON `watchlist_items` (`configurationId`, `ticker`)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_watchlist_items_configurationId_position` ON `watchlist_items` (`configurationId`, `position`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_watchlist_items_ticker` ON `watchlist_items` (`ticker`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_watchlist_items_addedAt` ON `watchlist_items` (`addedAt`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_watchlist_items_isActive` ON `watchlist_items` (`isActive`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `scan_results` (`id` TEXT NOT NULL, `configurationId` INTEGER NOT NULL, `ticker` TEXT NOT NULL, `closePrice` REAL NOT NULL, `ema200Value` REAL NOT NULL, `macdLine` REAL NOT NULL, `signalLine` REAL NOT NULL, `macdHistogram` REAL NOT NULL, `hasBuySignal` INTEGER NOT NULL, `scanTimestamp` INTEGER NOT NULL, `dataSource` TEXT NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`configurationId`) REFERENCES `configurations`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_scan_results_configurationId_ticker_scanTimestamp` ON `scan_results` (`configurationId`, `ticker`, `scanTimestamp`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_scan_results_scanTimestamp` ON `scan_results` (`scanTimestamp`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_scan_results_ticker` ON `scan_results` (`ticker`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_scan_results_hasBuySignal` ON `scan_results` (`hasBuySignal`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `reports` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `configurationId` INTEGER NOT NULL, `reportType` TEXT NOT NULL, `subject` TEXT NOT NULL, `recipientEmail` TEXT NOT NULL, `totalScanned` INTEGER NOT NULL, `buySignalsFound` INTEGER NOT NULL, `generationStatus` TEXT NOT NULL, `deliveryStatus` TEXT NOT NULL, `htmlContent` TEXT, `textContent` TEXT, `contentSizeBytes` INTEGER, `generationTimeMs` INTEGER, `deliveryTimeMs` INTEGER, `generatedAt` INTEGER NOT NULL, `sentAt` INTEGER, `errorMessage` TEXT, `retryCount` INTEGER NOT NULL, `maxRetries` INTEGER NOT NULL, `nextRetryAt` INTEGER, `smtpResponse` TEXT, `createdAt` INTEGER NOT NULL, `lastModified` INTEGER NOT NULL, FOREIGN KEY(`configurationId`) REFERENCES `configurations`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_reports_configurationId` ON `reports` (`configurationId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_reports_generatedAt` ON `reports` (`generatedAt`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_reports_deliveryStatus` ON `reports` (`deliveryStatus`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_reports_reportType` ON `reports` (`reportType`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_reports_sentAt` ON `reports` (`sentAt`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b9c064b65dd950bf1e3b73fe67e65c5e')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `configurations`");
        db.execSQL("DROP TABLE IF EXISTS `watchlist_items`");
        db.execSQL("DROP TABLE IF EXISTS `scan_results`");
        db.execSQL("DROP TABLE IF EXISTS `reports`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(22);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("username", new TableInfo.Column("username", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("passwordHash", new TableInfo.Column("passwordHash", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("passwordSalt", new TableInfo.Column("passwordSalt", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("deviceId", new TableInfo.Column("deviceId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("sessionToken", new TableInfo.Column("sessionToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("sessionExpiry", new TableInfo.Column("sessionExpiry", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("sessionExpiresAt", new TableInfo.Column("sessionExpiresAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("failedLoginAttempts", new TableInfo.Column("failedLoginAttempts", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isLocked", new TableInfo.Column("isLocked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastLoginAt", new TableInfo.Column("lastLoginAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastFailedLoginAt", new TableInfo.Column("lastFailedLoginAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("biometricKeyAlias", new TableInfo.Column("biometricKeyAlias", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("biometricEnabled", new TableInfo.Column("biometricEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastAuthenticated", new TableInfo.Column("lastAuthenticated", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastModified", new TableInfo.Column("lastModified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("deletedAt", new TableInfo.Column("deletedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(3);
        _indicesUsers.add(new TableInfo.Index("index_users_userId", true, Arrays.asList("userId"), Arrays.asList("ASC")));
        _indicesUsers.add(new TableInfo.Index("index_users_email", true, Arrays.asList("email"), Arrays.asList("ASC")));
        _indicesUsers.add(new TableInfo.Index("index_users_sessionToken", true, Arrays.asList("sessionToken"), Arrays.asList("ASC")));
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.stockscanner.data.local.entity.UserEntity).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsConfigurations = new HashMap<String, TableInfo.Column>(20);
        _columnsConfigurations.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("emailEnabled", new TableInfo.Column("emailEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("scanFrequencyHours", new TableInfo.Column("scanFrequencyHours", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("includeNoSignals", new TableInfo.Column("includeNoSignals", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("maxWatchlistSize", new TableInfo.Column("maxWatchlistSize", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("useCustomMACDParams", new TableInfo.Column("useCustomMACDParams", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("macdFastPeriod", new TableInfo.Column("macdFastPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("macdSlowPeriod", new TableInfo.Column("macdSlowPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("macdSignalPeriod", new TableInfo.Column("macdSignalPeriod", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("useCustomMACD", new TableInfo.Column("useCustomMACD", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("isDefault", new TableInfo.Column("isDefault", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("lastUsedAt", new TableInfo.Column("lastUsedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("recipientEmail", new TableInfo.Column("recipientEmail", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("scanIntervalHours", new TableInfo.Column("scanIntervalHours", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("pushNotificationsEnabled", new TableInfo.Column("pushNotificationsEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("lastModified", new TableInfo.Column("lastModified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsConfigurations.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysConfigurations = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysConfigurations.add(new TableInfo.ForeignKey("users", "CASCADE", "CASCADE", Arrays.asList("userId"), Arrays.asList("userId")));
        final HashSet<TableInfo.Index> _indicesConfigurations = new HashSet<TableInfo.Index>(3);
        _indicesConfigurations.add(new TableInfo.Index("index_configurations_userId", true, Arrays.asList("userId"), Arrays.asList("ASC")));
        _indicesConfigurations.add(new TableInfo.Index("index_configurations_createdAt", false, Arrays.asList("createdAt"), Arrays.asList("ASC")));
        _indicesConfigurations.add(new TableInfo.Index("index_configurations_lastModified", false, Arrays.asList("lastModified"), Arrays.asList("ASC")));
        final TableInfo _infoConfigurations = new TableInfo("configurations", _columnsConfigurations, _foreignKeysConfigurations, _indicesConfigurations);
        final TableInfo _existingConfigurations = TableInfo.read(db, "configurations");
        if (!_infoConfigurations.equals(_existingConfigurations)) {
          return new RoomOpenHelper.ValidationResult(false, "configurations(com.stockscanner.data.local.entity.ConfigurationEntity).\n"
                  + " Expected:\n" + _infoConfigurations + "\n"
                  + " Found:\n" + _existingConfigurations);
        }
        final HashMap<String, TableInfo.Column> _columnsWatchlistItems = new HashMap<String, TableInfo.Column>(14);
        _columnsWatchlistItems.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("configurationId", new TableInfo.Column("configurationId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("ticker", new TableInfo.Column("ticker", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("position", new TableInfo.Column("position", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("displayName", new TableInfo.Column("displayName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("lastScannedAt", new TableInfo.Column("lastScannedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("addedReason", new TableInfo.Column("addedReason", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("includeInScan", new TableInfo.Column("includeInScan", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("addedAt", new TableInfo.Column("addedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("lastModified", new TableInfo.Column("lastModified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWatchlistItems.put("deactivatedAt", new TableInfo.Column("deactivatedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWatchlistItems = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysWatchlistItems.add(new TableInfo.ForeignKey("configurations", "CASCADE", "CASCADE", Arrays.asList("configurationId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesWatchlistItems = new HashSet<TableInfo.Index>(5);
        _indicesWatchlistItems.add(new TableInfo.Index("index_watchlist_items_configurationId_ticker", true, Arrays.asList("configurationId", "ticker"), Arrays.asList("ASC", "ASC")));
        _indicesWatchlistItems.add(new TableInfo.Index("index_watchlist_items_configurationId_position", true, Arrays.asList("configurationId", "position"), Arrays.asList("ASC", "ASC")));
        _indicesWatchlistItems.add(new TableInfo.Index("index_watchlist_items_ticker", false, Arrays.asList("ticker"), Arrays.asList("ASC")));
        _indicesWatchlistItems.add(new TableInfo.Index("index_watchlist_items_addedAt", false, Arrays.asList("addedAt"), Arrays.asList("ASC")));
        _indicesWatchlistItems.add(new TableInfo.Index("index_watchlist_items_isActive", false, Arrays.asList("isActive"), Arrays.asList("ASC")));
        final TableInfo _infoWatchlistItems = new TableInfo("watchlist_items", _columnsWatchlistItems, _foreignKeysWatchlistItems, _indicesWatchlistItems);
        final TableInfo _existingWatchlistItems = TableInfo.read(db, "watchlist_items");
        if (!_infoWatchlistItems.equals(_existingWatchlistItems)) {
          return new RoomOpenHelper.ValidationResult(false, "watchlist_items(com.stockscanner.data.local.entity.WatchlistItemEntity).\n"
                  + " Expected:\n" + _infoWatchlistItems + "\n"
                  + " Found:\n" + _existingWatchlistItems);
        }
        final HashMap<String, TableInfo.Column> _columnsScanResults = new HashMap<String, TableInfo.Column>(11);
        _columnsScanResults.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("configurationId", new TableInfo.Column("configurationId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("ticker", new TableInfo.Column("ticker", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("closePrice", new TableInfo.Column("closePrice", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("ema200Value", new TableInfo.Column("ema200Value", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("macdLine", new TableInfo.Column("macdLine", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("signalLine", new TableInfo.Column("signalLine", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("macdHistogram", new TableInfo.Column("macdHistogram", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("hasBuySignal", new TableInfo.Column("hasBuySignal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("scanTimestamp", new TableInfo.Column("scanTimestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScanResults.put("dataSource", new TableInfo.Column("dataSource", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScanResults = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysScanResults.add(new TableInfo.ForeignKey("configurations", "CASCADE", "CASCADE", Arrays.asList("configurationId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesScanResults = new HashSet<TableInfo.Index>(4);
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_configurationId_ticker_scanTimestamp", false, Arrays.asList("configurationId", "ticker", "scanTimestamp"), Arrays.asList("ASC", "ASC", "ASC")));
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_scanTimestamp", false, Arrays.asList("scanTimestamp"), Arrays.asList("ASC")));
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_ticker", false, Arrays.asList("ticker"), Arrays.asList("ASC")));
        _indicesScanResults.add(new TableInfo.Index("index_scan_results_hasBuySignal", false, Arrays.asList("hasBuySignal"), Arrays.asList("ASC")));
        final TableInfo _infoScanResults = new TableInfo("scan_results", _columnsScanResults, _foreignKeysScanResults, _indicesScanResults);
        final TableInfo _existingScanResults = TableInfo.read(db, "scan_results");
        if (!_infoScanResults.equals(_existingScanResults)) {
          return new RoomOpenHelper.ValidationResult(false, "scan_results(com.stockscanner.data.local.entity.ScanResultEntity).\n"
                  + " Expected:\n" + _infoScanResults + "\n"
                  + " Found:\n" + _existingScanResults);
        }
        final HashMap<String, TableInfo.Column> _columnsReports = new HashMap<String, TableInfo.Column>(23);
        _columnsReports.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("configurationId", new TableInfo.Column("configurationId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("reportType", new TableInfo.Column("reportType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("subject", new TableInfo.Column("subject", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("recipientEmail", new TableInfo.Column("recipientEmail", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("totalScanned", new TableInfo.Column("totalScanned", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("buySignalsFound", new TableInfo.Column("buySignalsFound", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("generationStatus", new TableInfo.Column("generationStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("deliveryStatus", new TableInfo.Column("deliveryStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("htmlContent", new TableInfo.Column("htmlContent", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("textContent", new TableInfo.Column("textContent", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("contentSizeBytes", new TableInfo.Column("contentSizeBytes", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("generationTimeMs", new TableInfo.Column("generationTimeMs", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("deliveryTimeMs", new TableInfo.Column("deliveryTimeMs", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("generatedAt", new TableInfo.Column("generatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("sentAt", new TableInfo.Column("sentAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("errorMessage", new TableInfo.Column("errorMessage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("retryCount", new TableInfo.Column("retryCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("maxRetries", new TableInfo.Column("maxRetries", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("nextRetryAt", new TableInfo.Column("nextRetryAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("smtpResponse", new TableInfo.Column("smtpResponse", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsReports.put("lastModified", new TableInfo.Column("lastModified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysReports = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysReports.add(new TableInfo.ForeignKey("configurations", "CASCADE", "CASCADE", Arrays.asList("configurationId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesReports = new HashSet<TableInfo.Index>(5);
        _indicesReports.add(new TableInfo.Index("index_reports_configurationId", false, Arrays.asList("configurationId"), Arrays.asList("ASC")));
        _indicesReports.add(new TableInfo.Index("index_reports_generatedAt", false, Arrays.asList("generatedAt"), Arrays.asList("ASC")));
        _indicesReports.add(new TableInfo.Index("index_reports_deliveryStatus", false, Arrays.asList("deliveryStatus"), Arrays.asList("ASC")));
        _indicesReports.add(new TableInfo.Index("index_reports_reportType", false, Arrays.asList("reportType"), Arrays.asList("ASC")));
        _indicesReports.add(new TableInfo.Index("index_reports_sentAt", false, Arrays.asList("sentAt"), Arrays.asList("ASC")));
        final TableInfo _infoReports = new TableInfo("reports", _columnsReports, _foreignKeysReports, _indicesReports);
        final TableInfo _existingReports = TableInfo.read(db, "reports");
        if (!_infoReports.equals(_existingReports)) {
          return new RoomOpenHelper.ValidationResult(false, "reports(com.stockscanner.data.local.entity.ReportEntity).\n"
                  + " Expected:\n" + _infoReports + "\n"
                  + " Found:\n" + _existingReports);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "b9c064b65dd950bf1e3b73fe67e65c5e", "a7a63c58ba26d75cccf7496d11d46ce5");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","configurations","watchlist_items","scan_results","reports");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `configurations`");
      _db.execSQL("DELETE FROM `watchlist_items`");
      _db.execSQL("DELETE FROM `scan_results`");
      _db.execSQL("DELETE FROM `reports`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ConfigurationDao.class, ConfigurationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WatchlistItemDao.class, WatchlistItemDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ScanResultDao.class, ScanResultDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReportDao.class, ReportDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public ConfigurationDao configurationDao() {
    if (_configurationDao != null) {
      return _configurationDao;
    } else {
      synchronized(this) {
        if(_configurationDao == null) {
          _configurationDao = new ConfigurationDao_Impl(this);
        }
        return _configurationDao;
      }
    }
  }

  @Override
  public WatchlistItemDao watchlistItemDao() {
    if (_watchlistItemDao != null) {
      return _watchlistItemDao;
    } else {
      synchronized(this) {
        if(_watchlistItemDao == null) {
          _watchlistItemDao = new WatchlistItemDao_Impl(this);
        }
        return _watchlistItemDao;
      }
    }
  }

  @Override
  public ScanResultDao scanResultDao() {
    if (_scanResultDao != null) {
      return _scanResultDao;
    } else {
      synchronized(this) {
        if(_scanResultDao == null) {
          _scanResultDao = new ScanResultDao_Impl(this);
        }
        return _scanResultDao;
      }
    }
  }

  @Override
  public ReportDao reportDao() {
    if (_reportDao != null) {
      return _reportDao;
    } else {
      synchronized(this) {
        if(_reportDao == null) {
          _reportDao = new ReportDao_Impl(this);
        }
        return _reportDao;
      }
    }
  }
}
