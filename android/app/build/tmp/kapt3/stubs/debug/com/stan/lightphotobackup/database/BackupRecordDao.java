package com.stan.lightphotobackup.database;

import androidx.room.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u00a7@\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0014\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012J.\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u001e\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u0016J\u009c\u0001\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\'\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010(\u001a\u00020\u00152\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010-J\u000e\u0010.\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010/\u001a\u0002002\u0006\u0010#\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u00101\u00a8\u00062"}, d2 = {"Lcom/stan/lightphotobackup/database/BackupRecordDao;", "", "counts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/stan/lightphotobackup/database/StatusCount;", "insert", "", "records", "Lcom/stan/lightphotobackup/database/BackupRecord;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markMissing", "", "uris", "", "now", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "next", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextDelayedRetryError", "pendingCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverInterrupted", "repairSize", "volume", "mediaId", "size", "(Ljava/lang/String;JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requeueAll", "retryFailed", "updateState", "id", "status", "Lcom/stan/lightphotobackup/database/BackupStatus;", "fingerprint", "token", "tokenAt", "googleId", "uploadedAt", "attemptDelta", "attemptAt", "retryAt", "errorCode", "errorMessage", "(JLcom/stan/lightphotobackup/database/BackupStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadedCount", "uploadedFingerprint", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao()
public abstract interface BackupRecordDao {
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.database.BackupRecord> records, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM backup_records WHERE (status IN (\'DISCOVERED\',\'PENDING\',\'RETRYABLE_FAILURE\',\'AWAITING_MEDIA_CREATION\')) AND (nextRetryMillis IS NULL OR nextRetryMillis<=:now) ORDER BY COALESCE(dateTakenMillis,createdAtMillis),id LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object next(long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.database.BackupRecord> $completion);
    
    @androidx.room.Query(value = "SELECT lastErrorMessage FROM backup_records WHERE status=\'RETRYABLE_FAILURE\' AND nextRetryMillis>:now ORDER BY nextRetryMillis LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object nextDelayedRetryError(long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion);
    
    @androidx.room.Query(value = "SELECT EXISTS(SELECT 1 FROM backup_records WHERE contentFingerprint=:fingerprint AND status=\'UPLOADED\')")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadedFingerprint(@org.jetbrains.annotations.NotNull()
    java.lang.String fingerprint, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET status=:status, contentFingerprint=COALESCE(:fingerprint,contentFingerprint), uploadToken=:token, uploadTokenCreatedAtMillis=:tokenAt, googleMediaItemId=:googleId, uploadedAtMillis=:uploadedAt, attemptCount=attemptCount+:attemptDelta,lastAttemptMillis=:attemptAt,nextRetryMillis=:retryAt,lastErrorCode=:errorCode,lastErrorMessage=:errorMessage,updatedAtMillis=:now WHERE id=:id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateState(long id, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupStatus status, @org.jetbrains.annotations.Nullable()
    java.lang.String fingerprint, @org.jetbrains.annotations.Nullable()
    java.lang.String token, @org.jetbrains.annotations.Nullable()
    java.lang.Long tokenAt, @org.jetbrains.annotations.Nullable()
    java.lang.String googleId, @org.jetbrains.annotations.Nullable()
    java.lang.Long uploadedAt, int attemptDelta, @org.jetbrains.annotations.Nullable()
    java.lang.Long attemptAt, @org.jetbrains.annotations.Nullable()
    java.lang.Long retryAt, @org.jetbrains.annotations.Nullable()
    java.lang.String errorCode, @org.jetbrains.annotations.Nullable()
    java.lang.String errorMessage, long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET status=\'MISSING_LOCAL_FILE\',updatedAtMillis=:now WHERE contentUri NOT IN (:uris) AND status!=\'UPLOADED\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markMissing(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> uris, long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT status,COUNT(*) count FROM backup_records GROUP BY status")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.stan.lightphotobackup.database.StatusCount>> counts();
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM backup_records WHERE status=\'UPLOADED\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadedCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM backup_records WHERE status IN (\'DISCOVERED\',\'PENDING\',\'RETRYABLE_FAILURE\',\'AWAITING_MEDIA_CREATION\')")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object pendingCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET status=\'PENDING\',nextRetryMillis=NULL WHERE status IN (\'RETRYABLE_FAILURE\',\'PERMANENT_FAILURE\')")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object retryFailed(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET status=\'PENDING\',uploadToken=NULL,uploadTokenCreatedAtMillis=NULL,nextRetryMillis=NULL,lastErrorCode=NULL,lastErrorMessage=NULL,updatedAtMillis=:now WHERE status!=\'MISSING_LOCAL_FILE\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object requeueAll(long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET status=\'PENDING\',lastErrorCode=\'interrupted\',lastErrorMessage=\'Previous upload was interrupted\',updatedAtMillis=:now WHERE status=\'UPLOADING_BYTES\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object recoverInterrupted(long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "UPDATE backup_records SET sizeBytes=:size,updatedAtMillis=:now WHERE mediaStoreVolume=:volume AND mediaStoreId=:mediaId AND sizeBytes<=0 AND :size>0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object repairSize(@org.jetbrains.annotations.NotNull()
    java.lang.String volume, long mediaId, long size, long now, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}