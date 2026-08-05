package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000e"}, d2 = {"Lcom/stan/lightphotobackup/media/MediaPolicy;", "", "()V", "supported", "", "", "getSupported", "()Ljava/util/Set;", "folder", "Lcom/stan/lightphotobackup/media/PhotoFolder;", "path", "isCameraPath", "", "normalizePath", "app_release"})
public final class MediaPolicy {
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> supported = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.media.MediaPolicy INSTANCE = null;
    
    private MediaPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Set<java.lang.String> getSupported() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String normalizePath(@org.jetbrains.annotations.Nullable()
    java.lang.String path) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.media.PhotoFolder folder(@org.jetbrains.annotations.Nullable()
    java.lang.String path) {
        return null;
    }
    
    public final boolean isCameraPath(@org.jetbrains.annotations.Nullable()
    java.lang.String path) {
        return false;
    }
}