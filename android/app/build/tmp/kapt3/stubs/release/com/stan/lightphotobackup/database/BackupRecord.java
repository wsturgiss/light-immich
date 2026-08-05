package com.stan.lightphotobackup.database;

import androidx.room.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bK\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u00a2\u0006\u0002\u0010 J\t\u0010C\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010F\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00100J\u0010\u0010G\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u00100J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010I\u001a\u00020\u0014H\u00c6\u0003J\t\u0010J\u001a\u00020\u0010H\u00c6\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\t\u0010N\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u000b\u0010R\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010T\u001a\u00020\u0003H\u00c6\u0003J\t\u0010U\u001a\u00020\u0003H\u00c6\u0003J\t\u0010V\u001a\u00020\u0006H\u00c6\u0003J\t\u0010W\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010Z\u001a\u00020\u0006H\u00c6\u0003J\t\u0010[\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010)J\u00b2\u0002\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020`2\b\u0010a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010b\u001a\u00020\u0010H\u00d6\u0001J\t\u0010c\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0015\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u001e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b,\u0010)R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\'R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b3\u0010)R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\'R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010$R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010$R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b9\u0010)R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\'R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u001f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010$R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\b@\u0010)R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010*\u001a\u0004\bA\u0010)R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u00101\u001a\u0004\bB\u00100\u00a8\u0006d"}, d2 = {"Lcom/stan/lightphotobackup/database/BackupRecord;", "", "id", "", "mediaStoreId", "mediaStoreVolume", "", "contentUri", "displayName", "relativePath", "mimeType", "sizeBytes", "dateTakenMillis", "dateAddedSeconds", "dateModifiedSeconds", "width", "", "height", "contentFingerprint", "status", "Lcom/stan/lightphotobackup/database/BackupStatus;", "attemptCount", "lastAttemptMillis", "nextRetryMillis", "uploadedAtMillis", "googleMediaItemId", "uploadToken", "uploadTokenCreatedAtMillis", "lastErrorCode", "lastErrorMessage", "createdAtMillis", "updatedAtMillis", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/stan/lightphotobackup/database/BackupStatus;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JJ)V", "getAttemptCount", "()I", "getContentFingerprint", "()Ljava/lang/String;", "getContentUri", "getCreatedAtMillis", "()J", "getDateAddedSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDateModifiedSeconds", "getDateTakenMillis", "getDisplayName", "getGoogleMediaItemId", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getLastAttemptMillis", "getLastErrorCode", "getLastErrorMessage", "getMediaStoreId", "getMediaStoreVolume", "getMimeType", "getNextRetryMillis", "getRelativePath", "getSizeBytes", "getStatus", "()Lcom/stan/lightphotobackup/database/BackupStatus;", "getUpdatedAtMillis", "getUploadToken", "getUploadTokenCreatedAtMillis", "getUploadedAtMillis", "getWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/stan/lightphotobackup/database/BackupStatus;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JJ)Lcom/stan/lightphotobackup/database/BackupRecord;", "equals", "", "other", "hashCode", "toString", "app_release"})
@androidx.room.Entity(tableName = "backup_records", indices = {@androidx.room.Index(value = {"mediaStoreVolume", "mediaStoreId"}, unique = true), @androidx.room.Index(value = {"status"}), @androidx.room.Index(value = {"dateTakenMillis"}), @androidx.room.Index(value = {"contentFingerprint"})})
public final class BackupRecord {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    private final long mediaStoreId = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String mediaStoreVolume = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String contentUri = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String displayName = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String relativePath = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String mimeType = null;
    private final long sizeBytes = 0L;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long dateTakenMillis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long dateAddedSeconds = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long dateModifiedSeconds = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer width = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer height = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String contentFingerprint = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.database.BackupStatus status = null;
    private final int attemptCount = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastAttemptMillis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long nextRetryMillis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long uploadedAtMillis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String googleMediaItemId = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String uploadToken = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long uploadTokenCreatedAtMillis = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String lastErrorCode = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String lastErrorMessage = null;
    private final long createdAtMillis = 0L;
    private final long updatedAtMillis = 0L;
    
    public BackupRecord(long id, long mediaStoreId, @org.jetbrains.annotations.NotNull()
    java.lang.String mediaStoreVolume, @org.jetbrains.annotations.NotNull()
    java.lang.String contentUri, @org.jetbrains.annotations.Nullable()
    java.lang.String displayName, @org.jetbrains.annotations.Nullable()
    java.lang.String relativePath, @org.jetbrains.annotations.NotNull()
    java.lang.String mimeType, long sizeBytes, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateTakenMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateAddedSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateModifiedSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.Integer width, @org.jetbrains.annotations.Nullable()
    java.lang.Integer height, @org.jetbrains.annotations.Nullable()
    java.lang.String contentFingerprint, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupStatus status, int attemptCount, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastAttemptMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long nextRetryMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long uploadedAtMillis, @org.jetbrains.annotations.Nullable()
    java.lang.String googleMediaItemId, @org.jetbrains.annotations.Nullable()
    java.lang.String uploadToken, @org.jetbrains.annotations.Nullable()
    java.lang.Long uploadTokenCreatedAtMillis, @org.jetbrains.annotations.Nullable()
    java.lang.String lastErrorCode, @org.jetbrains.annotations.Nullable()
    java.lang.String lastErrorMessage, long createdAtMillis, long updatedAtMillis) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    public final long getMediaStoreId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMediaStoreVolume() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getContentUri() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getRelativePath() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMimeType() {
        return null;
    }
    
    public final long getSizeBytes() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getDateTakenMillis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getDateAddedSeconds() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getDateModifiedSeconds() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getWidth() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getHeight() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getContentFingerprint() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupStatus getStatus() {
        return null;
    }
    
    public final int getAttemptCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastAttemptMillis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getNextRetryMillis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getUploadedAtMillis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getGoogleMediaItemId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getUploadToken() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getUploadTokenCreatedAtMillis() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLastErrorCode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLastErrorMessage() {
        return null;
    }
    
    public final long getCreatedAtMillis() {
        return 0L;
    }
    
    public final long getUpdatedAtMillis() {
        return 0L;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupStatus component15() {
        return null;
    }
    
    public final int component16() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component17() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component18() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component19() {
        return null;
    }
    
    public final long component2() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component20() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component21() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component22() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component23() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component24() {
        return null;
    }
    
    public final long component25() {
        return 0L;
    }
    
    public final long component26() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    public final long component8() {
        return 0L;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupRecord copy(long id, long mediaStoreId, @org.jetbrains.annotations.NotNull()
    java.lang.String mediaStoreVolume, @org.jetbrains.annotations.NotNull()
    java.lang.String contentUri, @org.jetbrains.annotations.Nullable()
    java.lang.String displayName, @org.jetbrains.annotations.Nullable()
    java.lang.String relativePath, @org.jetbrains.annotations.NotNull()
    java.lang.String mimeType, long sizeBytes, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateTakenMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateAddedSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateModifiedSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.Integer width, @org.jetbrains.annotations.Nullable()
    java.lang.Integer height, @org.jetbrains.annotations.Nullable()
    java.lang.String contentFingerprint, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupStatus status, int attemptCount, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastAttemptMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long nextRetryMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long uploadedAtMillis, @org.jetbrains.annotations.Nullable()
    java.lang.String googleMediaItemId, @org.jetbrains.annotations.Nullable()
    java.lang.String uploadToken, @org.jetbrains.annotations.Nullable()
    java.lang.Long uploadTokenCreatedAtMillis, @org.jetbrains.annotations.Nullable()
    java.lang.String lastErrorCode, @org.jetbrains.annotations.Nullable()
    java.lang.String lastErrorMessage, long createdAtMillis, long updatedAtMillis) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}