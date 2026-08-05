package com.stan.lightphotobackup.ui;

import android.app.Application;
import android.util.Log;
import androidx.lifecycle.*;
import androidx.work.*;
import com.stan.lightphotobackup.PhotoBackupApplication;
import com.stan.lightphotobackup.backup.BackupScheduler;
import com.stan.lightphotobackup.backup.BackupProvider;
import com.stan.lightphotobackup.database.*;
import com.stan.lightphotobackup.pairing.*;
import kotlinx.coroutines.*;
import kotlinx.coroutines.flow.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u000eH\u00c6\u0003J\t\u00100\u001a\u00020\u0015H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u00105\u001a\u00020\nH\u00c6\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u00c6\u0003J\t\u00107\u001a\u00020\u0010H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\u0091\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010;\u001a\u00020\u00032\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010=\u001a\u00020\u000eH\u00d6\u0001J\t\u0010>\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0011\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010*\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-\u00a8\u0006?"}, d2 = {"Lcom/stan/lightphotobackup/ui/BackupUiState;", "", "configured", "", "connected", "pairing", "Lcom/stan/lightphotobackup/pairing/PairingSession;", "pairingError", "", "summary", "Lcom/stan/lightphotobackup/database/BackupSummary;", "counts", "", "Lcom/stan/lightphotobackup/database/BackupStatus;", "", "manualStatus", "Lcom/stan/lightphotobackup/ui/ManualStatus;", "cellular", "periodic", "periodicMinutes", "provider", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "providerLocked", "(ZZLcom/stan/lightphotobackup/pairing/PairingSession;Ljava/lang/String;Lcom/stan/lightphotobackup/database/BackupSummary;Ljava/util/Map;Lcom/stan/lightphotobackup/ui/ManualStatus;ZZILcom/stan/lightphotobackup/backup/BackupProvider;Z)V", "getCellular", "()Z", "getConfigured", "getConnected", "getCounts", "()Ljava/util/Map;", "getManualStatus", "()Lcom/stan/lightphotobackup/ui/ManualStatus;", "getPairing", "()Lcom/stan/lightphotobackup/pairing/PairingSession;", "getPairingError", "()Ljava/lang/String;", "getPeriodic", "getPeriodicMinutes", "()I", "getProvider", "()Lcom/stan/lightphotobackup/backup/BackupProvider;", "getProviderLocked", "running", "getRunning", "getSummary", "()Lcom/stan/lightphotobackup/database/BackupSummary;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"})
public final class BackupUiState {
    private final boolean configured = false;
    private final boolean connected = false;
    @org.jetbrains.annotations.Nullable()
    private final com.stan.lightphotobackup.pairing.PairingSession pairing = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String pairingError = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.database.BackupSummary summary = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.stan.lightphotobackup.database.BackupStatus, java.lang.Integer> counts = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.ui.ManualStatus manualStatus = null;
    private final boolean cellular = false;
    private final boolean periodic = false;
    private final int periodicMinutes = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.backup.BackupProvider provider = null;
    private final boolean providerLocked = false;
    
    public BackupUiState(boolean configured, boolean connected, @org.jetbrains.annotations.Nullable()
    com.stan.lightphotobackup.pairing.PairingSession pairing, @org.jetbrains.annotations.Nullable()
    java.lang.String pairingError, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupSummary summary, @org.jetbrains.annotations.NotNull()
    java.util.Map<com.stan.lightphotobackup.database.BackupStatus, java.lang.Integer> counts, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.ManualStatus manualStatus, boolean cellular, boolean periodic, int periodicMinutes, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupProvider provider, boolean providerLocked) {
        super();
    }
    
    public final boolean getConfigured() {
        return false;
    }
    
    public final boolean getConnected() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.pairing.PairingSession getPairing() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPairingError() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupSummary getSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<com.stan.lightphotobackup.database.BackupStatus, java.lang.Integer> getCounts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.ManualStatus getManualStatus() {
        return null;
    }
    
    public final boolean getCellular() {
        return false;
    }
    
    public final boolean getPeriodic() {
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
    
    public final boolean getRunning() {
        return false;
    }
    
    public BackupUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    public final int component10() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.backup.BackupProvider component11() {
        return null;
    }
    
    public final boolean component12() {
        return false;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.pairing.PairingSession component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.database.BackupSummary component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<com.stan.lightphotobackup.database.BackupStatus, java.lang.Integer> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.ManualStatus component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.BackupUiState copy(boolean configured, boolean connected, @org.jetbrains.annotations.Nullable()
    com.stan.lightphotobackup.pairing.PairingSession pairing, @org.jetbrains.annotations.Nullable()
    java.lang.String pairingError, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupSummary summary, @org.jetbrains.annotations.NotNull()
    java.util.Map<com.stan.lightphotobackup.database.BackupStatus, java.lang.Integer> counts, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.ManualStatus manualStatus, boolean cellular, boolean periodic, int periodicMinutes, @org.jetbrains.annotations.NotNull()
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