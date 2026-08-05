package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J%\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\b\u0012J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/stan/lightphotobackup/media/CameraMediaRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "projection", "", "", "[Ljava/lang/String;", "resolver", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "map", "Lcom/stan/lightphotobackup/media/RowResult;", "c", "Landroid/database/Cursor;", "collection", "fallbackVolume", "map$app_release", "resolveSize", "", "uri", "Landroid/net/Uri;", "reported", "scan", "Lcom/stan/lightphotobackup/media/MediaScanResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
public final class CameraMediaRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    private final android.content.ContentResolver resolver = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String[] projection = {"_id", "_display_name", "mime_type", "_size", "relative_path", "datetaken", "date_added", "date_modified", "width", "height", "volume_name"};
    
    public CameraMediaRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object scan(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.media.MediaScanResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.RowResult map$app_release(@org.jetbrains.annotations.NotNull()
    android.database.Cursor c, @org.jetbrains.annotations.NotNull()
    java.lang.String collection, @org.jetbrains.annotations.NotNull()
    java.lang.String fallbackVolume) {
        return null;
    }
    
    private final long resolveSize(android.net.Uri uri, long reported) {
        return 0L;
    }
}