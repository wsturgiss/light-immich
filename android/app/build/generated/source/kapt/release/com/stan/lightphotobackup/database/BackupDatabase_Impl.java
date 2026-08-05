package com.stan.lightphotobackup.database;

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
public final class BackupDatabase_Impl extends BackupDatabase {
  private volatile BackupRecordDao _backupRecordDao;

  private volatile SummaryDao _summaryDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `backup_records` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mediaStoreId` INTEGER NOT NULL, `mediaStoreVolume` TEXT NOT NULL, `contentUri` TEXT NOT NULL, `displayName` TEXT, `relativePath` TEXT, `mimeType` TEXT NOT NULL, `sizeBytes` INTEGER NOT NULL, `dateTakenMillis` INTEGER, `dateAddedSeconds` INTEGER, `dateModifiedSeconds` INTEGER, `width` INTEGER, `height` INTEGER, `contentFingerprint` TEXT, `status` TEXT NOT NULL, `attemptCount` INTEGER NOT NULL, `lastAttemptMillis` INTEGER, `nextRetryMillis` INTEGER, `uploadedAtMillis` INTEGER, `googleMediaItemId` TEXT, `uploadToken` TEXT, `uploadTokenCreatedAtMillis` INTEGER, `lastErrorCode` TEXT, `lastErrorMessage` TEXT, `createdAtMillis` INTEGER NOT NULL, `updatedAtMillis` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_backup_records_mediaStoreVolume_mediaStoreId` ON `backup_records` (`mediaStoreVolume`, `mediaStoreId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_backup_records_status` ON `backup_records` (`status`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_backup_records_dateTakenMillis` ON `backup_records` (`dateTakenMillis`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_backup_records_contentFingerprint` ON `backup_records` (`contentFingerprint`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `backup_summary` (`id` INTEGER NOT NULL, `lastScanMillis` INTEGER, `lastAttemptMillis` INTEGER, `lastSuccessMillis` INTEGER, `discovered` INTEGER NOT NULL, `uploaded` INTEGER NOT NULL, `waiting` INTEGER NOT NULL, `failed` INTEGER NOT NULL, `currentPosition` INTEGER NOT NULL, `operation` TEXT NOT NULL, `lastError` TEXT, `pathCategories` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '810226b170e4176ae3889bc501271daa')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `backup_records`");
        db.execSQL("DROP TABLE IF EXISTS `backup_summary`");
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
        final HashMap<String, TableInfo.Column> _columnsBackupRecords = new HashMap<String, TableInfo.Column>(26);
        _columnsBackupRecords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("mediaStoreId", new TableInfo.Column("mediaStoreId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("mediaStoreVolume", new TableInfo.Column("mediaStoreVolume", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("contentUri", new TableInfo.Column("contentUri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("displayName", new TableInfo.Column("displayName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("relativePath", new TableInfo.Column("relativePath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("mimeType", new TableInfo.Column("mimeType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("sizeBytes", new TableInfo.Column("sizeBytes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("dateTakenMillis", new TableInfo.Column("dateTakenMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("dateAddedSeconds", new TableInfo.Column("dateAddedSeconds", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("dateModifiedSeconds", new TableInfo.Column("dateModifiedSeconds", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("width", new TableInfo.Column("width", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("height", new TableInfo.Column("height", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("contentFingerprint", new TableInfo.Column("contentFingerprint", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("attemptCount", new TableInfo.Column("attemptCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("lastAttemptMillis", new TableInfo.Column("lastAttemptMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("nextRetryMillis", new TableInfo.Column("nextRetryMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("uploadedAtMillis", new TableInfo.Column("uploadedAtMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("googleMediaItemId", new TableInfo.Column("googleMediaItemId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("uploadToken", new TableInfo.Column("uploadToken", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("uploadTokenCreatedAtMillis", new TableInfo.Column("uploadTokenCreatedAtMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("lastErrorCode", new TableInfo.Column("lastErrorCode", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("lastErrorMessage", new TableInfo.Column("lastErrorMessage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("createdAtMillis", new TableInfo.Column("createdAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupRecords.put("updatedAtMillis", new TableInfo.Column("updatedAtMillis", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBackupRecords = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBackupRecords = new HashSet<TableInfo.Index>(4);
        _indicesBackupRecords.add(new TableInfo.Index("index_backup_records_mediaStoreVolume_mediaStoreId", true, Arrays.asList("mediaStoreVolume", "mediaStoreId"), Arrays.asList("ASC", "ASC")));
        _indicesBackupRecords.add(new TableInfo.Index("index_backup_records_status", false, Arrays.asList("status"), Arrays.asList("ASC")));
        _indicesBackupRecords.add(new TableInfo.Index("index_backup_records_dateTakenMillis", false, Arrays.asList("dateTakenMillis"), Arrays.asList("ASC")));
        _indicesBackupRecords.add(new TableInfo.Index("index_backup_records_contentFingerprint", false, Arrays.asList("contentFingerprint"), Arrays.asList("ASC")));
        final TableInfo _infoBackupRecords = new TableInfo("backup_records", _columnsBackupRecords, _foreignKeysBackupRecords, _indicesBackupRecords);
        final TableInfo _existingBackupRecords = TableInfo.read(db, "backup_records");
        if (!_infoBackupRecords.equals(_existingBackupRecords)) {
          return new RoomOpenHelper.ValidationResult(false, "backup_records(com.stan.lightphotobackup.database.BackupRecord).\n"
                  + " Expected:\n" + _infoBackupRecords + "\n"
                  + " Found:\n" + _existingBackupRecords);
        }
        final HashMap<String, TableInfo.Column> _columnsBackupSummary = new HashMap<String, TableInfo.Column>(12);
        _columnsBackupSummary.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("lastScanMillis", new TableInfo.Column("lastScanMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("lastAttemptMillis", new TableInfo.Column("lastAttemptMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("lastSuccessMillis", new TableInfo.Column("lastSuccessMillis", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("discovered", new TableInfo.Column("discovered", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("uploaded", new TableInfo.Column("uploaded", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("waiting", new TableInfo.Column("waiting", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("failed", new TableInfo.Column("failed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("currentPosition", new TableInfo.Column("currentPosition", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("operation", new TableInfo.Column("operation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("lastError", new TableInfo.Column("lastError", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBackupSummary.put("pathCategories", new TableInfo.Column("pathCategories", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBackupSummary = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBackupSummary = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBackupSummary = new TableInfo("backup_summary", _columnsBackupSummary, _foreignKeysBackupSummary, _indicesBackupSummary);
        final TableInfo _existingBackupSummary = TableInfo.read(db, "backup_summary");
        if (!_infoBackupSummary.equals(_existingBackupSummary)) {
          return new RoomOpenHelper.ValidationResult(false, "backup_summary(com.stan.lightphotobackup.database.BackupSummary).\n"
                  + " Expected:\n" + _infoBackupSummary + "\n"
                  + " Found:\n" + _existingBackupSummary);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "810226b170e4176ae3889bc501271daa", "17a9b3273fbb7d8bd3c83a6a9987d7b9");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "backup_records","backup_summary");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `backup_records`");
      _db.execSQL("DELETE FROM `backup_summary`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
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
    _typeConvertersMap.put(BackupRecordDao.class, BackupRecordDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SummaryDao.class, SummaryDao_Impl.getRequiredConverters());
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
  public BackupRecordDao records() {
    if (_backupRecordDao != null) {
      return _backupRecordDao;
    } else {
      synchronized(this) {
        if(_backupRecordDao == null) {
          _backupRecordDao = new BackupRecordDao_Impl(this);
        }
        return _backupRecordDao;
      }
    }
  }

  @Override
  public SummaryDao summary() {
    if (_summaryDao != null) {
      return _summaryDao;
    } else {
      synchronized(this) {
        if(_summaryDao == null) {
          _summaryDao = new SummaryDao_Impl(this);
        }
        return _summaryDao;
      }
    }
  }
}
