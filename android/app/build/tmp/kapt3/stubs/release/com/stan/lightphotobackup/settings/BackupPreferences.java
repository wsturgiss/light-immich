package com.stan.lightphotobackup.settings;

import android.content.Context;
import androidx.datastore.preferences.core.*;
import com.stan.lightphotobackup.backup.BackupProvider;
import kotlinx.coroutines.flow.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u000bH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003JV\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020\tH\u00d6\u0001J\t\u0010&\u001a\u00020\'H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f\u00a8\u0006("}, d2 = {"Lcom/stan/lightphotobackup/settings/BackupPreferences;", "", "cellular", "", "periodic", "lastSuccess", "", "automaticArmed", "periodicMinutes", "", "provider", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "providerLocked", "(ZZLjava/lang/Long;ZILcom/stan/lightphotobackup/backup/BackupProvider;Z)V", "getAutomaticArmed", "()Z", "getCellular", "getLastSuccess", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPeriodic", "getPeriodicMinutes", "()I", "getProvider", "()Lcom/stan/lightphotobackup/backup/BackupProvider;", "getProviderLocked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZZLjava/lang/Long;ZILcom/stan/lightphotobackup/backup/BackupProvider;Z)Lcom/stan/lightphotobackup/settings/BackupPreferences;", "equals", "other", "hashCode", "toString", "", "app_release"})
public final class BackupPreferences {
    private final boolean cellular = false;
    private final boolean periodic = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Long lastSuccess = null;
    private final boolean automaticArmed = false;
    private final int periodicMinutes = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.backup.BackupProvider provider = null;
    private final boolean providerLocked = false;
    
    public BackupPreferences(boolean cellular, boolean periodic, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSuccess, boolean automaticArmed, int periodicMinutes, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupProvider provider, boolean providerLocked) {
        super();
    }
    
    public final boolean getCellular() {
        return false;
    }
    
    public final boolean getPeriodic() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long getLastSuccess() {
        return null;
    }
    
    public final boolean getAutomaticArmed() {
        return false;
    }
    
    public final int getPeriodicMinutes() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.backup.BackupProvider getProvider() {
        return null;
    }
    
    public final boolean getProviderLocked() {
        return false;
    }
    
    public BackupPreferences() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Long component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final int component5() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.backup.BackupProvider component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.settings.BackupPreferences copy(boolean cellular, boolean periodic, @org.jetbrains.annotations.Nullable()
    java.lang.Long lastSuccess, boolean automaticArmed, int periodicMinutes, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupProvider provider, boolean providerLocked) {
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