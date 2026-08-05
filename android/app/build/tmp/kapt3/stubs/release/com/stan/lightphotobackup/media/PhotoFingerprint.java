package com.stan.lightphotobackup.media;

import android.content.ContentResolver;
import android.net.Uri;
import java.security.MessageDigest;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/stan/lightphotobackup/media/PhotoFingerprint;", "", "()V", "CHUNK", "", "calculate", "", "resolver", "Landroid/content/ContentResolver;", "uri", "Landroid/net/Uri;", "size", "", "mime", "app_release"})
public final class PhotoFingerprint {
    public static final int CHUNK = 262144;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.media.PhotoFingerprint INSTANCE = null;
    
    private PhotoFingerprint() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String calculate(@org.jetbrains.annotations.NotNull()
    android.content.ContentResolver resolver, @org.jetbrains.annotations.NotNull()
    android.net.Uri uri, long size, @org.jetbrains.annotations.NotNull()
    java.lang.String mime) {
        return null;
    }
}