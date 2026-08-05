package com.stan.lightphotobackup.pairing;

import android.content.Context;
import android.security.keystore.*;
import android.util.Base64;
import com.stan.lightphotobackup.immich.ImmichCredentials;
import java.security.KeyStore;
import java.util.UUID;
import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0006J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000fJ\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alias", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "clear", "", "clearImmich", "get", "getImmich", "Lcom/stan/lightphotobackup/immich/ImmichCredentials;", "getValue", "name", "immichDeviceId", "key", "Ljavax/crypto/SecretKey;", "save", "value", "saveImmich", "saveValue", "app_release"})
public final class SecureCredentialStore {
    private final android.content.SharedPreferences prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String alias = "photo_backup_device_key";
    
    public SecureCredentialStore(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    private final javax.crypto.SecretKey key() {
        return null;
    }
    
    private final void saveValue(java.lang.String name, java.lang.String value) {
    }
    
    private final java.lang.String getValue(java.lang.String name) {
        return null;
    }
    
    public final void save(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String get() {
        return null;
    }
    
    public final void clear() {
    }
    
    public final void saveImmich(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.immich.ImmichCredentials value) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.immich.ImmichCredentials getImmich() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String immichDeviceId() {
        return null;
    }
    
    public final void clearImmich() {
    }
}