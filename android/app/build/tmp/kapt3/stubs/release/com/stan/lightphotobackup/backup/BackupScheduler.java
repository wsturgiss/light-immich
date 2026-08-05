package com.stan.lightphotobackup.backup;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import androidx.work.*;
import com.stan.lightphotobackup.BuildConfig;
import com.stan.lightphotobackup.PhotoBackupApplication;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013J(\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupScheduler;", "", "()V", "LEGACY_MANUAL", "", "MANUAL", "MANUAL_TAG", "PERIODIC", "manualPolicy", "Landroidx/work/ExistingWorkPolicy;", "getManualPolicy", "()Landroidx/work/ExistingWorkPolicy;", "cancelLegacyManual", "Landroidx/work/Operation;", "context", "Landroid/content/Context;", "manualNetworkType", "Landroidx/work/NetworkType;", "cellular", "", "now", "Ljava/util/UUID;", "periodic", "", "enabled", "intervalMinutes", "", "stopManual", "app_release"})
public final class BackupScheduler {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String PERIODIC = "periodic-photo-backup";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MANUAL = "photo-backup-manual";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String LEGACY_MANUAL = "manual-photo-backup";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MANUAL_TAG = "PhotoBackupManual";
    @org.jetbrains.annotations.NotNull()
    private static final androidx.work.ExistingWorkPolicy manualPolicy = androidx.work.ExistingWorkPolicy.REPLACE;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.backup.BackupScheduler INSTANCE = null;
    
    private BackupScheduler() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.work.ExistingWorkPolicy getManualPolicy() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.work.NetworkType manualNetworkType(boolean cellular) {
        return null;
    }
    
    public final void periodic(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean cellular, boolean enabled, int intervalMinutes) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.UUID now(@org.jetbrains.annotations.NotNull()
    android.content.Context context, boolean cellular) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.work.Operation stopManual(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.work.Operation cancelLegacyManual(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
}