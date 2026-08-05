package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/stan/lightphotobackup/media/SettlingPolicy;", "", "()V", "isStable", "", "nowMillis", "", "dateTaken", "dateAddedSeconds", "dateModifiedSeconds", "settleMillis", "(JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;J)Z", "referenceTimeMillis", "(Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/Long;", "app_release"})
public final class SettlingPolicy {
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.media.SettlingPolicy INSTANCE = null;
    
    private SettlingPolicy() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long referenceTimeMillis(@org.jetbrains.annotations.Nullable()
    java.lang.Long dateTaken, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateAddedSeconds) {
        return null;
    }
    
    public final boolean isStable(long nowMillis, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateTaken, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateAddedSeconds, @org.jetbrains.annotations.Nullable()
    java.lang.Long dateModifiedSeconds, long settleMillis) {
        return false;
    }
}