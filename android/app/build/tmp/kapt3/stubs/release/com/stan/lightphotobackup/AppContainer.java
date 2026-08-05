package com.stan.lightphotobackup;

import android.app.Application;
import com.stan.lightphotobackup.backup.*;
import com.stan.lightphotobackup.database.*;
import com.stan.lightphotobackup.google.*;
import com.stan.lightphotobackup.immich.*;
import com.stan.lightphotobackup.media.*;
import com.stan.lightphotobackup.pairing.*;
import com.stan.lightphotobackup.settings.*;
import kotlinx.coroutines.*;
import okhttp3.OkHttpClient;
import java.util.concurrent.TimeUnit;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006\u001d"}, d2 = {"Lcom/stan/lightphotobackup/AppContainer;", "", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "coordinator", "Lcom/stan/lightphotobackup/backup/BackupCoordinator;", "getCoordinator", "()Lcom/stan/lightphotobackup/backup/BackupCoordinator;", "credentials", "Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;", "database", "Lcom/stan/lightphotobackup/database/BackupDatabase;", "getDatabase", "()Lcom/stan/lightphotobackup/database/BackupDatabase;", "http", "Lokhttp3/OkHttpClient;", "immich", "Lcom/stan/lightphotobackup/immich/ImmichRepository;", "getImmich", "()Lcom/stan/lightphotobackup/immich/ImmichRepository;", "pairing", "Lcom/stan/lightphotobackup/pairing/PairingRepository;", "getPairing", "()Lcom/stan/lightphotobackup/pairing/PairingRepository;", "settings", "Lcom/stan/lightphotobackup/settings/SettingsRepository;", "getSettings", "()Lcom/stan/lightphotobackup/settings/SettingsRepository;", "app_release"})
public final class AppContainer {
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.database.BackupDatabase database = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.settings.SettingsRepository settings = null;
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient http = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.pairing.SecureCredentialStore credentials = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.pairing.PairingRepository pairing = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.immich.ImmichRepository immich = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.backup.BackupCoordinator coordinator = null;
    
    public AppContainer(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.settings.SettingsRepository getSettings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.pairing.PairingRepository getPairing() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.immich.ImmichRepository getImmich() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.backup.BackupCoordinator getCoordinator() {
        return null;
    }
}