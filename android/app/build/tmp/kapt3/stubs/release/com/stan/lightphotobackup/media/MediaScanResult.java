package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/stan/lightphotobackup/media/MediaScanResult;", "", "photos", "", "Lcom/stan/lightphotobackup/media/LocalPhoto;", "stats", "Lcom/stan/lightphotobackup/media/MediaScanStats;", "(Ljava/util/List;Lcom/stan/lightphotobackup/media/MediaScanStats;)V", "getPhotos", "()Ljava/util/List;", "getStats", "()Lcom/stan/lightphotobackup/media/MediaScanStats;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"})
public final class MediaScanResult {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.media.MediaScanStats stats = null;
    
    public MediaScanResult(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.media.MediaScanStats stats) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.stan.lightphotobackup.media.LocalPhoto> getPhotos() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.MediaScanStats getStats() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.stan.lightphotobackup.media.LocalPhoto> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.MediaScanStats component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.MediaScanResult copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.media.MediaScanStats stats) {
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