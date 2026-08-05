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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J7\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00100\u0016H\u0002\u00a2\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0017\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010\'\u001a\u00020\nH\u0002J\u000e\u0010(\u001a\u00020)2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/stan/lightphotobackup/immich/ImmichApi;", "Lcom/stan/lightphotobackup/backup/BackupUploader;", "resolver", "Landroid/content/ContentResolver;", "client", "Lokhttp3/OkHttpClient;", "(Landroid/content/ContentResolver;Lokhttp3/OkHttpClient;)V", "json", "Lkotlinx/serialization/json/Json;", "create", "", "credential", "Lcom/stan/lightphotobackup/backup/BackupCredential;", "uploadToken", "name", "execute", "T", "credentials", "Lcom/stan/lightphotobackup/immich/ImmichCredentials;", "request", "Lokhttp3/Request;", "parse", "Lkotlin/Function1;", "(Lcom/stan/lightphotobackup/immich/ImmichCredentials;Lokhttp3/Request;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "streamBody", "Lokhttp3/RequestBody;", "uri", "Landroid/net/Uri;", "mime", "size", "", "timestamp", "value", "(Ljava/lang/Long;)Ljava/lang/String;", "uploadBytes", "item", "Lcom/stan/lightphotobackup/database/BackupRecord;", "url", "base", "path", "validate", "", "Companion", "app_debug"})
public final class ImmichApi implements com.stan.lightphotobackup.backup.BackupUploader {
    @org.jetbrains.annotations.NotNull()
    private final android.content.ContentResolver resolver = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.serialization.json.Json json = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.immich.ImmichApi.Companion Companion = null;
    
    public ImmichApi(@org.jetbrains.annotations.NotNull()
    android.content.ContentResolver resolver, @org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient client) {
        super();
    }
    
    public final void validate(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.immich.ImmichCredentials credentials) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String uploadBytes(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupRecord item) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String create(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadToken, @org.jetbrains.annotations.NotNull()
    java.lang.String name) {
        return null;
    }
    
    private final okhttp3.RequestBody streamBody(android.net.Uri uri, java.lang.String mime, long size) {
        return null;
    }
    
    private final java.lang.String timestamp(java.lang.Long value) {
        return null;
    }
    
    private final java.lang.String url(java.lang.String base, java.lang.String path) {
        return null;
    }
    
    private final <T extends java.lang.Object>T execute(com.stan.lightphotobackup.immich.ImmichCredentials credentials, okhttp3.Request request, kotlin.jvm.functions.Function1<? super java.lang.String, ? extends T> parse) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/stan/lightphotobackup/immich/ImmichApi$Companion;", "", "()V", "unreachable", "Lcom/stan/lightphotobackup/google/UploadException;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.google.UploadException unreachable() {
            return null;
        }
    }
}