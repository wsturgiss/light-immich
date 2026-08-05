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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Lcom/stan/lightphotobackup/google/GooglePhotosUploader;", "Lcom/stan/lightphotobackup/backup/BackupUploader;", "resolver", "Landroid/content/ContentResolver;", "client", "Lokhttp3/OkHttpClient;", "(Landroid/content/ContentResolver;Lokhttp3/OkHttpClient;)V", "json", "Lkotlinx/serialization/json/Json;", "create", "", "credential", "Lcom/stan/lightphotobackup/backup/BackupCredential;", "uploadToken", "name", "uploadBytes", "item", "Lcom/stan/lightphotobackup/database/BackupRecord;", "Companion", "app_release"})
public final class GooglePhotosUploader implements com.stan.lightphotobackup.backup.BackupUploader {
    @org.jetbrains.annotations.NotNull()
    private final android.content.ContentResolver resolver = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.serialization.json.Json json = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.google.GooglePhotosUploader.Companion Companion = null;
    
    public GooglePhotosUploader(@org.jetbrains.annotations.NotNull()
    android.content.ContentResolver resolver, @org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String uploadBytes(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupRecord item) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.String create(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadToken, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a8\u0006\t"}, d2 = {"Lcom/stan/lightphotobackup/google/GooglePhotosUploader$Companion;", "", "()V", "classify", "Lcom/stan/lightphotobackup/google/UploadException;", "code", "", "retry", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.google.UploadException classify(int code, @org.jetbrains.annotations.Nullable()
        java.lang.String retry) {
            return null;
        }
    }
}