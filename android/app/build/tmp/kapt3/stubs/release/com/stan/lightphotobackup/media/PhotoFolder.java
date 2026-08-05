package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/stan/lightphotobackup/media/PhotoFolder;", "", "(Ljava/lang/String;I)V", "LIGHT", "SCREENSHOTS", "app_release"})
public enum PhotoFolder {
    /*public static final*/ LIGHT /* = new LIGHT() */,
    /*public static final*/ SCREENSHOTS /* = new SCREENSHOTS() */;
    
    PhotoFolder() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stan.lightphotobackup.media.PhotoFolder> getEntries() {
        return null;
    }
}