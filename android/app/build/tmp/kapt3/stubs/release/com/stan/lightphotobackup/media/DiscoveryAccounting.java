package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006J\u0014\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006J.\u0010\r\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u0010J.\u0010\u0014\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u0010\u00a8\u0006\u0015"}, d2 = {"Lcom/stan/lightphotobackup/media/DiscoveryAccounting;", "", "()V", "counts", "Lcom/stan/lightphotobackup/media/FolderCounts;", "photos", "", "Lcom/stan/lightphotobackup/media/LocalPhoto;", "deduplicate", "deduplicateItems", "Lcom/stan/lightphotobackup/media/DiscoveryItem;", "items", "itemCounts", "newIdentityCount", "", "existing", "", "Lkotlin/Pair;", "", "", "newItemCount", "app_release"})
public final class DiscoveryAccounting {
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.media.DiscoveryAccounting INSTANCE = null;
    
    private DiscoveryAccounting() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.stan.lightphotobackup.media.LocalPhoto> deduplicate(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos) {
        return null;
    }
    
    public final int newIdentityCount(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos, @org.jetbrains.annotations.NotNull()
    java.util.Set<kotlin.Pair<java.lang.String, java.lang.Long>> existing) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.FolderCounts counts(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.LocalPhoto> photos) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.stan.lightphotobackup.media.DiscoveryItem> deduplicateItems(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.DiscoveryItem> items) {
        return null;
    }
    
    public final int newItemCount(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.DiscoveryItem> items, @org.jetbrains.annotations.NotNull()
    java.util.Set<kotlin.Pair<java.lang.String, java.lang.Long>> existing) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.media.FolderCounts itemCounts(@org.jetbrains.annotations.NotNull()
    java.util.List<com.stan.lightphotobackup.media.DiscoveryItem> items) {
        return null;
    }
}