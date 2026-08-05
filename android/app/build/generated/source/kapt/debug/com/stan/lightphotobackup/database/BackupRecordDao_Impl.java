package com.stan.lightphotobackup.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Boolean;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class BackupRecordDao_Impl implements BackupRecordDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BackupRecord> __insertionAdapterOfBackupRecord;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfUpdateState;

  private final SharedSQLiteStatement __preparedStmtOfRetryFailed;

  private final SharedSQLiteStatement __preparedStmtOfRequeueAll;

  private final SharedSQLiteStatement __preparedStmtOfRecoverInterrupted;

  private final SharedSQLiteStatement __preparedStmtOfRepairSize;

  public BackupRecordDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBackupRecord = new EntityInsertionAdapter<BackupRecord>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `backup_records` (`id`,`mediaStoreId`,`mediaStoreVolume`,`contentUri`,`displayName`,`relativePath`,`mimeType`,`sizeBytes`,`dateTakenMillis`,`dateAddedSeconds`,`dateModifiedSeconds`,`width`,`height`,`contentFingerprint`,`status`,`attemptCount`,`lastAttemptMillis`,`nextRetryMillis`,`uploadedAtMillis`,`googleMediaItemId`,`uploadToken`,`uploadTokenCreatedAtMillis`,`lastErrorCode`,`lastErrorMessage`,`createdAtMillis`,`updatedAtMillis`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BackupRecord entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getMediaStoreId());
        if (entity.getMediaStoreVolume() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getMediaStoreVolume());
        }
        if (entity.getContentUri() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getContentUri());
        }
        if (entity.getDisplayName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDisplayName());
        }
        if (entity.getRelativePath() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getRelativePath());
        }
        if (entity.getMimeType() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getMimeType());
        }
        statement.bindLong(8, entity.getSizeBytes());
        if (entity.getDateTakenMillis() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getDateTakenMillis());
        }
        if (entity.getDateAddedSeconds() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getDateAddedSeconds());
        }
        if (entity.getDateModifiedSeconds() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getDateModifiedSeconds());
        }
        if (entity.getWidth() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getWidth());
        }
        if (entity.getHeight() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getHeight());
        }
        if (entity.getContentFingerprint() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getContentFingerprint());
        }
        final String _tmp = __converters.from(entity.getStatus());
        if (_tmp == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, _tmp);
        }
        statement.bindLong(16, entity.getAttemptCount());
        if (entity.getLastAttemptMillis() == null) {
          statement.bindNull(17);
        } else {
          statement.bindLong(17, entity.getLastAttemptMillis());
        }
        if (entity.getNextRetryMillis() == null) {
          statement.bindNull(18);
        } else {
          statement.bindLong(18, entity.getNextRetryMillis());
        }
        if (entity.getUploadedAtMillis() == null) {
          statement.bindNull(19);
        } else {
          statement.bindLong(19, entity.getUploadedAtMillis());
        }
        if (entity.getGoogleMediaItemId() == null) {
          statement.bindNull(20);
        } else {
          statement.bindString(20, entity.getGoogleMediaItemId());
        }
        if (entity.getUploadToken() == null) {
          statement.bindNull(21);
        } else {
          statement.bindString(21, entity.getUploadToken());
        }
        if (entity.getUploadTokenCreatedAtMillis() == null) {
          statement.bindNull(22);
        } else {
          statement.bindLong(22, entity.getUploadTokenCreatedAtMillis());
        }
        if (entity.getLastErrorCode() == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, entity.getLastErrorCode());
        }
        if (entity.getLastErrorMessage() == null) {
          statement.bindNull(24);
        } else {
          statement.bindString(24, entity.getLastErrorMessage());
        }
        statement.bindLong(25, entity.getCreatedAtMillis());
        statement.bindLong(26, entity.getUpdatedAtMillis());
      }
    };
    this.__preparedStmtOfUpdateState = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE backup_records SET status=?, contentFingerprint=COALESCE(?,contentFingerprint), uploadToken=?, uploadTokenCreatedAtMillis=?, googleMediaItemId=?, uploadedAtMillis=?, attemptCount=attemptCount+?,lastAttemptMillis=?,nextRetryMillis=?,lastErrorCode=?,lastErrorMessage=?,updatedAtMillis=? WHERE id=?";
        return _query;
      }
    };
    this.__preparedStmtOfRetryFailed = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE backup_records SET status='PENDING',nextRetryMillis=NULL WHERE status IN ('RETRYABLE_FAILURE','PERMANENT_FAILURE')";
        return _query;
      }
    };
    this.__preparedStmtOfRequeueAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE backup_records SET status='PENDING',uploadToken=NULL,uploadTokenCreatedAtMillis=NULL,nextRetryMillis=NULL,lastErrorCode=NULL,lastErrorMessage=NULL,updatedAtMillis=? WHERE status!='MISSING_LOCAL_FILE'";
        return _query;
      }
    };
    this.__preparedStmtOfRecoverInterrupted = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE backup_records SET status='PENDING',lastErrorCode='interrupted',lastErrorMessage='Previous upload was interrupted',updatedAtMillis=? WHERE status='UPLOADING_BYTES'";
        return _query;
      }
    };
    this.__preparedStmtOfRepairSize = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE backup_records SET sizeBytes=?,updatedAtMillis=? WHERE mediaStoreVolume=? AND mediaStoreId=? AND sizeBytes<=0 AND ?>0";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final List<BackupRecord> records,
      final Continuation<? super List<Long>> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<List<Long>>() {
      @Override
      @NonNull
      public List<Long> call() throws Exception {
        __db.beginTransaction();
        try {
          final List<Long> _result = __insertionAdapterOfBackupRecord.insertAndReturnIdsList(records);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateState(final long id, final BackupStatus status, final String fingerprint,
      final String token, final Long tokenAt, final String googleId, final Long uploadedAt,
      final int attemptDelta, final Long attemptAt, final Long retryAt, final String errorCode,
      final String errorMessage, final long now, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateState.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.from(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        if (fingerprint == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, fingerprint);
        }
        _argIndex = 3;
        if (token == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, token);
        }
        _argIndex = 4;
        if (tokenAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, tokenAt);
        }
        _argIndex = 5;
        if (googleId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, googleId);
        }
        _argIndex = 6;
        if (uploadedAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, uploadedAt);
        }
        _argIndex = 7;
        _stmt.bindLong(_argIndex, attemptDelta);
        _argIndex = 8;
        if (attemptAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, attemptAt);
        }
        _argIndex = 9;
        if (retryAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, retryAt);
        }
        _argIndex = 10;
        if (errorCode == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, errorCode);
        }
        _argIndex = 11;
        if (errorMessage == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, errorMessage);
        }
        _argIndex = 12;
        _stmt.bindLong(_argIndex, now);
        _argIndex = 13;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateState.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object retryFailed(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRetryFailed.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfRetryFailed.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object requeueAll(final long now, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRequeueAll.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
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
          __preparedStmtOfRequeueAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object recoverInterrupted(final long now,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRecoverInterrupted.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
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
          __preparedStmtOfRecoverInterrupted.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object repairSize(final String volume, final long mediaId, final long size, final long now,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfRepairSize.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, size);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, now);
        _argIndex = 3;
        if (volume == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, volume);
        }
        _argIndex = 4;
        _stmt.bindLong(_argIndex, mediaId);
        _argIndex = 5;
        _stmt.bindLong(_argIndex, size);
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
          __preparedStmtOfRepairSize.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object next(final long now, final Continuation<? super BackupRecord> $completion) {
    final String _sql = "SELECT * FROM backup_records WHERE (status IN ('DISCOVERED','PENDING','RETRYABLE_FAILURE','AWAITING_MEDIA_CREATION')) AND (nextRetryMillis IS NULL OR nextRetryMillis<=?) ORDER BY COALESCE(dateTakenMillis,createdAtMillis),id LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<BackupRecord>() {
      @Override
      @Nullable
      public BackupRecord call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMediaStoreId = CursorUtil.getColumnIndexOrThrow(_cursor, "mediaStoreId");
          final int _cursorIndexOfMediaStoreVolume = CursorUtil.getColumnIndexOrThrow(_cursor, "mediaStoreVolume");
          final int _cursorIndexOfContentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "contentUri");
          final int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
          final int _cursorIndexOfRelativePath = CursorUtil.getColumnIndexOrThrow(_cursor, "relativePath");
          final int _cursorIndexOfMimeType = CursorUtil.getColumnIndexOrThrow(_cursor, "mimeType");
          final int _cursorIndexOfSizeBytes = CursorUtil.getColumnIndexOrThrow(_cursor, "sizeBytes");
          final int _cursorIndexOfDateTakenMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "dateTakenMillis");
          final int _cursorIndexOfDateAddedSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "dateAddedSeconds");
          final int _cursorIndexOfDateModifiedSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "dateModifiedSeconds");
          final int _cursorIndexOfWidth = CursorUtil.getColumnIndexOrThrow(_cursor, "width");
          final int _cursorIndexOfHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "height");
          final int _cursorIndexOfContentFingerprint = CursorUtil.getColumnIndexOrThrow(_cursor, "contentFingerprint");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfAttemptCount = CursorUtil.getColumnIndexOrThrow(_cursor, "attemptCount");
          final int _cursorIndexOfLastAttemptMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAttemptMillis");
          final int _cursorIndexOfNextRetryMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "nextRetryMillis");
          final int _cursorIndexOfUploadedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadedAtMillis");
          final int _cursorIndexOfGoogleMediaItemId = CursorUtil.getColumnIndexOrThrow(_cursor, "googleMediaItemId");
          final int _cursorIndexOfUploadToken = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadToken");
          final int _cursorIndexOfUploadTokenCreatedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadTokenCreatedAtMillis");
          final int _cursorIndexOfLastErrorCode = CursorUtil.getColumnIndexOrThrow(_cursor, "lastErrorCode");
          final int _cursorIndexOfLastErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "lastErrorMessage");
          final int _cursorIndexOfCreatedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAtMillis");
          final int _cursorIndexOfUpdatedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAtMillis");
          final BackupRecord _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpMediaStoreId;
            _tmpMediaStoreId = _cursor.getLong(_cursorIndexOfMediaStoreId);
            final String _tmpMediaStoreVolume;
            if (_cursor.isNull(_cursorIndexOfMediaStoreVolume)) {
              _tmpMediaStoreVolume = null;
            } else {
              _tmpMediaStoreVolume = _cursor.getString(_cursorIndexOfMediaStoreVolume);
            }
            final String _tmpContentUri;
            if (_cursor.isNull(_cursorIndexOfContentUri)) {
              _tmpContentUri = null;
            } else {
              _tmpContentUri = _cursor.getString(_cursorIndexOfContentUri);
            }
            final String _tmpDisplayName;
            if (_cursor.isNull(_cursorIndexOfDisplayName)) {
              _tmpDisplayName = null;
            } else {
              _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
            }
            final String _tmpRelativePath;
            if (_cursor.isNull(_cursorIndexOfRelativePath)) {
              _tmpRelativePath = null;
            } else {
              _tmpRelativePath = _cursor.getString(_cursorIndexOfRelativePath);
            }
            final String _tmpMimeType;
            if (_cursor.isNull(_cursorIndexOfMimeType)) {
              _tmpMimeType = null;
            } else {
              _tmpMimeType = _cursor.getString(_cursorIndexOfMimeType);
            }
            final long _tmpSizeBytes;
            _tmpSizeBytes = _cursor.getLong(_cursorIndexOfSizeBytes);
            final Long _tmpDateTakenMillis;
            if (_cursor.isNull(_cursorIndexOfDateTakenMillis)) {
              _tmpDateTakenMillis = null;
            } else {
              _tmpDateTakenMillis = _cursor.getLong(_cursorIndexOfDateTakenMillis);
            }
            final Long _tmpDateAddedSeconds;
            if (_cursor.isNull(_cursorIndexOfDateAddedSeconds)) {
              _tmpDateAddedSeconds = null;
            } else {
              _tmpDateAddedSeconds = _cursor.getLong(_cursorIndexOfDateAddedSeconds);
            }
            final Long _tmpDateModifiedSeconds;
            if (_cursor.isNull(_cursorIndexOfDateModifiedSeconds)) {
              _tmpDateModifiedSeconds = null;
            } else {
              _tmpDateModifiedSeconds = _cursor.getLong(_cursorIndexOfDateModifiedSeconds);
            }
            final Integer _tmpWidth;
            if (_cursor.isNull(_cursorIndexOfWidth)) {
              _tmpWidth = null;
            } else {
              _tmpWidth = _cursor.getInt(_cursorIndexOfWidth);
            }
            final Integer _tmpHeight;
            if (_cursor.isNull(_cursorIndexOfHeight)) {
              _tmpHeight = null;
            } else {
              _tmpHeight = _cursor.getInt(_cursorIndexOfHeight);
            }
            final String _tmpContentFingerprint;
            if (_cursor.isNull(_cursorIndexOfContentFingerprint)) {
              _tmpContentFingerprint = null;
            } else {
              _tmpContentFingerprint = _cursor.getString(_cursorIndexOfContentFingerprint);
            }
            final BackupStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.to(_tmp);
            final int _tmpAttemptCount;
            _tmpAttemptCount = _cursor.getInt(_cursorIndexOfAttemptCount);
            final Long _tmpLastAttemptMillis;
            if (_cursor.isNull(_cursorIndexOfLastAttemptMillis)) {
              _tmpLastAttemptMillis = null;
            } else {
              _tmpLastAttemptMillis = _cursor.getLong(_cursorIndexOfLastAttemptMillis);
            }
            final Long _tmpNextRetryMillis;
            if (_cursor.isNull(_cursorIndexOfNextRetryMillis)) {
              _tmpNextRetryMillis = null;
            } else {
              _tmpNextRetryMillis = _cursor.getLong(_cursorIndexOfNextRetryMillis);
            }
            final Long _tmpUploadedAtMillis;
            if (_cursor.isNull(_cursorIndexOfUploadedAtMillis)) {
              _tmpUploadedAtMillis = null;
            } else {
              _tmpUploadedAtMillis = _cursor.getLong(_cursorIndexOfUploadedAtMillis);
            }
            final String _tmpGoogleMediaItemId;
            if (_cursor.isNull(_cursorIndexOfGoogleMediaItemId)) {
              _tmpGoogleMediaItemId = null;
            } else {
              _tmpGoogleMediaItemId = _cursor.getString(_cursorIndexOfGoogleMediaItemId);
            }
            final String _tmpUploadToken;
            if (_cursor.isNull(_cursorIndexOfUploadToken)) {
              _tmpUploadToken = null;
            } else {
              _tmpUploadToken = _cursor.getString(_cursorIndexOfUploadToken);
            }
            final Long _tmpUploadTokenCreatedAtMillis;
            if (_cursor.isNull(_cursorIndexOfUploadTokenCreatedAtMillis)) {
              _tmpUploadTokenCreatedAtMillis = null;
            } else {
              _tmpUploadTokenCreatedAtMillis = _cursor.getLong(_cursorIndexOfUploadTokenCreatedAtMillis);
            }
            final String _tmpLastErrorCode;
            if (_cursor.isNull(_cursorIndexOfLastErrorCode)) {
              _tmpLastErrorCode = null;
            } else {
              _tmpLastErrorCode = _cursor.getString(_cursorIndexOfLastErrorCode);
            }
            final String _tmpLastErrorMessage;
            if (_cursor.isNull(_cursorIndexOfLastErrorMessage)) {
              _tmpLastErrorMessage = null;
            } else {
              _tmpLastErrorMessage = _cursor.getString(_cursorIndexOfLastErrorMessage);
            }
            final long _tmpCreatedAtMillis;
            _tmpCreatedAtMillis = _cursor.getLong(_cursorIndexOfCreatedAtMillis);
            final long _tmpUpdatedAtMillis;
            _tmpUpdatedAtMillis = _cursor.getLong(_cursorIndexOfUpdatedAtMillis);
            _result = new BackupRecord(_tmpId,_tmpMediaStoreId,_tmpMediaStoreVolume,_tmpContentUri,_tmpDisplayName,_tmpRelativePath,_tmpMimeType,_tmpSizeBytes,_tmpDateTakenMillis,_tmpDateAddedSeconds,_tmpDateModifiedSeconds,_tmpWidth,_tmpHeight,_tmpContentFingerprint,_tmpStatus,_tmpAttemptCount,_tmpLastAttemptMillis,_tmpNextRetryMillis,_tmpUploadedAtMillis,_tmpGoogleMediaItemId,_tmpUploadToken,_tmpUploadTokenCreatedAtMillis,_tmpLastErrorCode,_tmpLastErrorMessage,_tmpCreatedAtMillis,_tmpUpdatedAtMillis);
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
  public Object nextDelayedRetryError(final long now,
      final Continuation<? super String> $completion) {
    final String _sql = "SELECT lastErrorMessage FROM backup_records WHERE status='RETRYABLE_FAILURE' AND nextRetryMillis>? ORDER BY nextRetryMillis LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<String>() {
      @Override
      @Nullable
      public String call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final String _result;
          if (_cursor.moveToFirst()) {
            if (_cursor.isNull(0)) {
              _result = null;
            } else {
              _result = _cursor.getString(0);
            }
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
  public Object uploadedFingerprint(final String fingerprint,
      final Continuation<? super Boolean> $completion) {
    final String _sql = "SELECT EXISTS(SELECT 1 FROM backup_records WHERE contentFingerprint=? AND status='UPLOADED')";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (fingerprint == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, fingerprint);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Boolean>() {
      @Override
      @NonNull
      public Boolean call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Boolean _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp == null ? null : _tmp != 0;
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
  public Flow<List<StatusCount>> counts() {
    final String _sql = "SELECT status,COUNT(*) count FROM backup_records GROUP BY status";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"backup_records"}, new Callable<List<StatusCount>>() {
      @Override
      @NonNull
      public List<StatusCount> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfStatus = 0;
          final int _cursorIndexOfCount = 1;
          final List<StatusCount> _result = new ArrayList<StatusCount>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final StatusCount _item;
            final BackupStatus _tmpStatus;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfStatus);
            }
            _tmpStatus = __converters.to(_tmp);
            final int _tmpCount;
            _tmpCount = _cursor.getInt(_cursorIndexOfCount);
            _item = new StatusCount(_tmpStatus,_tmpCount);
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
  public Object uploadedCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM backup_records WHERE status='UPLOADED'";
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
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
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
  public Object pendingCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM backup_records WHERE status IN ('DISCOVERED','PENDING','RETRYABLE_FAILURE','AWAITING_MEDIA_CREATION')";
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
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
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
  public Object markMissing(final List<String> uris, final long now,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
        _stringBuilder.append("UPDATE backup_records SET status='MISSING_LOCAL_FILE',updatedAtMillis=");
        _stringBuilder.append("?");
        _stringBuilder.append(" WHERE contentUri NOT IN (");
        final int _inputSize = uris.size();
        StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
        _stringBuilder.append(") AND status!='UPLOADED'");
        final String _sql = _stringBuilder.toString();
        final SupportSQLiteStatement _stmt = __db.compileStatement(_sql);
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, now);
        _argIndex = 2;
        for (String _item : uris) {
          if (_item == null) {
            _stmt.bindNull(_argIndex);
          } else {
            _stmt.bindString(_argIndex, _item);
          }
          _argIndex++;
        }
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
