package com.stan.lightphotobackup.google;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.stan.lightphotobackup.backup.BackupUploader;
import com.stan.lightphotobackup.backup.BackupCredential;
import com.stan.lightphotobackup.database.BackupRecord;
import kotlinx.serialization.Serializable;
import okio.BufferedSink;
import java.io.IOException;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"}, d2 = {"Lcom/stan/lightphotobackup/google/UploadException;", "Ljava/io/IOException;", "code", "", "message", "retryable", "", "retryAfterMillis", "", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getRetryAfterMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRetryable", "()Z", "app_release"})
public final class UploadException extends java.io.IOException {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String code = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String message = null;
    private final boolean retryable = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long retryAfterMillis = null;
    
    public UploadException(@org.jetbrains.annotations.NotNull()
    java.lang.String code, @org.jetbrains.annotations.NotNull()
    java.lang.String message, boolean retryable, @org.jetbrains.annotations.Nullable()
    java.lang.Long retryAfterMillis) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCode() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String getMessage() {
        return null;
    }
    
    public final boolean getRetryable() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getRetryAfterMillis() {
        return null;
    }
}