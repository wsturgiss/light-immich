package com.stan.lightphotobackup.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2 = {"Lcom/stan/lightphotobackup/database/BackupStatus;", "", "(Ljava/lang/String;I)V", "DISCOVERED", "PENDING", "UPLOADING_BYTES", "AWAITING_MEDIA_CREATION", "UPLOADED", "RETRYABLE_FAILURE", "PERMANENT_FAILURE", "MISSING_LOCAL_FILE", "app_release"})
public enum BackupStatus {
    /*public static final*/ DISCOVERED /* = new DISCOVERED() */,
    /*public static final*/ PENDING /* = new PENDING() */,
    /*public static final*/ UPLOADING_BYTES /* = new UPLOADING_BYTES() */,
    /*public static final*/ AWAITING_MEDIA_CREATION /* = new AWAITING_MEDIA_CREATION() */,
    /*public static final*/ UPLOADED /* = new UPLOADED() */,
    /*public static final*/ RETRYABLE_FAILURE /* = new RETRYABLE_FAILURE() */,
    /*public static final*/ PERMANENT_FAILURE /* = new PERMANENT_FAILURE() */,
    /*public static final*/ MISSING_LOCAL_FILE /* = new MISSING_LOCAL_FILE() */;
    
    BackupStatus() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stan.lightphotobackup.database.BackupStatus> getEntries() {
        return null;
    }
}