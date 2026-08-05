package com.stan.lightphotobackup.database;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SummaryDao_Impl implements SummaryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BackupSummary> __insertionAdapterOfBackupSummary;

  public SummaryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBackupSummary = new EntityInsertionAdapter<BackupSummary>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `backup_summary` (`id`,`lastScanMillis`,`lastAttemptMillis`,`lastSuccessMillis`,`discovered`,`uploaded`,`waiting`,`failed`,`currentPosition`,`operation`,`lastError`,`pathCategories`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final BackupSummary entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getLastScanMillis() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getLastScanMillis());
        }
        if (entity.getLastAttemptMillis() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getLastAttemptMillis());
        }
        if (entity.getLastSuccessMillis() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getLastSuccessMillis());
        }
        statement.bindLong(5, entity.getDiscovered());
        statement.bindLong(6, entity.getUploaded());
        statement.bindLong(7, entity.getWaiting());
        statement.bindLong(8, entity.getFailed());
        statement.bindLong(9, entity.getCurrentPosition());
        if (entity.getOperation() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getOperation());
        }
        if (entity.getLastError() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getLastError());
        }
        if (entity.getPathCategories() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getPathCategories());
        }
      }
    };
  }

  @Override
  public Object save(final BackupSummary value, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfBackupSummary.insert(value);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<BackupSummary> observe() {
    final String _sql = "SELECT * FROM backup_summary WHERE id=1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"backup_summary"}, new Callable<BackupSummary>() {
      @Override
      @Nullable
      public BackupSummary call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLastScanMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastScanMillis");
          final int _cursorIndexOfLastAttemptMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAttemptMillis");
          final int _cursorIndexOfLastSuccessMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSuccessMillis");
          final int _cursorIndexOfDiscovered = CursorUtil.getColumnIndexOrThrow(_cursor, "discovered");
          final int _cursorIndexOfUploaded = CursorUtil.getColumnIndexOrThrow(_cursor, "uploaded");
          final int _cursorIndexOfWaiting = CursorUtil.getColumnIndexOrThrow(_cursor, "waiting");
          final int _cursorIndexOfFailed = CursorUtil.getColumnIndexOrThrow(_cursor, "failed");
          final int _cursorIndexOfCurrentPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPosition");
          final int _cursorIndexOfOperation = CursorUtil.getColumnIndexOrThrow(_cursor, "operation");
          final int _cursorIndexOfLastError = CursorUtil.getColumnIndexOrThrow(_cursor, "lastError");
          final int _cursorIndexOfPathCategories = CursorUtil.getColumnIndexOrThrow(_cursor, "pathCategories");
          final BackupSummary _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final Long _tmpLastScanMillis;
            if (_cursor.isNull(_cursorIndexOfLastScanMillis)) {
              _tmpLastScanMillis = null;
            } else {
              _tmpLastScanMillis = _cursor.getLong(_cursorIndexOfLastScanMillis);
            }
            final Long _tmpLastAttemptMillis;
            if (_cursor.isNull(_cursorIndexOfLastAttemptMillis)) {
              _tmpLastAttemptMillis = null;
            } else {
              _tmpLastAttemptMillis = _cursor.getLong(_cursorIndexOfLastAttemptMillis);
            }
            final Long _tmpLastSuccessMillis;
            if (_cursor.isNull(_cursorIndexOfLastSuccessMillis)) {
              _tmpLastSuccessMillis = null;
            } else {
              _tmpLastSuccessMillis = _cursor.getLong(_cursorIndexOfLastSuccessMillis);
            }
            final int _tmpDiscovered;
            _tmpDiscovered = _cursor.getInt(_cursorIndexOfDiscovered);
            final int _tmpUploaded;
            _tmpUploaded = _cursor.getInt(_cursorIndexOfUploaded);
            final int _tmpWaiting;
            _tmpWaiting = _cursor.getInt(_cursorIndexOfWaiting);
            final int _tmpFailed;
            _tmpFailed = _cursor.getInt(_cursorIndexOfFailed);
            final int _tmpCurrentPosition;
            _tmpCurrentPosition = _cursor.getInt(_cursorIndexOfCurrentPosition);
            final String _tmpOperation;
            if (_cursor.isNull(_cursorIndexOfOperation)) {
              _tmpOperation = null;
            } else {
              _tmpOperation = _cursor.getString(_cursorIndexOfOperation);
            }
            final String _tmpLastError;
            if (_cursor.isNull(_cursorIndexOfLastError)) {
              _tmpLastError = null;
            } else {
              _tmpLastError = _cursor.getString(_cursorIndexOfLastError);
            }
            final String _tmpPathCategories;
            if (_cursor.isNull(_cursorIndexOfPathCategories)) {
              _tmpPathCategories = null;
            } else {
              _tmpPathCategories = _cursor.getString(_cursorIndexOfPathCategories);
            }
            _result = new BackupSummary(_tmpId,_tmpLastScanMillis,_tmpLastAttemptMillis,_tmpLastSuccessMillis,_tmpDiscovered,_tmpUploaded,_tmpWaiting,_tmpFailed,_tmpCurrentPosition,_tmpOperation,_tmpLastError,_tmpPathCategories);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
