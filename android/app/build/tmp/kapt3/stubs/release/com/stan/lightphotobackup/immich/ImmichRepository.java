package com.stan.lightphotobackup.immich;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.stan.lightphotobackup.backup.BackupCredential;
import com.stan.lightphotobackup.backup.BackupUploader;
import com.stan.lightphotobackup.database.BackupRecord;
import com.stan.lightphotobackup.google.UploadException;
import com.stan.lightphotobackup.pairing.AuthorizationExpiredException;
import com.stan.lightphotobackup.pairing.SecureCredentialStore;
import kotlinx.serialization.Serializable;
import kotlinx.coroutines.Dispatchers;
import okio.BufferedSink;
import java.io.IOException;
import java.time.Instant;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/stan/lightphotobackup/immich/ImmichRepository;", "", "api", "Lcom/stan/lightphotobackup/immich/ImmichApi;", "store", "Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;", "(Lcom/stan/lightphotobackup/immich/ImmichApi;Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;)V", "apiKey", "", "backupCredential", "Lcom/stan/lightphotobackup/backup/BackupCredential$Immich;", "configure", "", "baseUrl", "allowHttp", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connected", "disconnect", "Companion", "app_release"})
public final class ImmichRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.immich.ImmichApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.pairing.SecureCredentialStore store = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.immich.ImmichRepository.Companion Companion = null;
    
    public ImmichRepository(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.immich.ImmichApi api, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.pairing.SecureCredentialStore store) {
        super();
    }
    
    public final boolean connected() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object configure(@org.jetbrains.annotations.NotNull()
    java.lang.String baseUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, boolean allowHttp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String apiKey() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.backup.BackupCredential.Immich backupCredential() {
        return null;
    }
    
    public final void disconnect() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2 = {"Lcom/stan/lightphotobackup/immich/ImmichRepository$Companion;", "", "()V", "normalizeUrl", "", "value", "allowHttp", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String normalizeUrl(@org.jetbrains.annotations.NotNull()
        java.lang.String value, boolean allowHttp) {
            return null;
        }
    }
}