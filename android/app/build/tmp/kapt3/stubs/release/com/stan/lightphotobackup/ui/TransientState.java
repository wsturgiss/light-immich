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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/stan/lightphotobackup/ui/TransientState;", "", "pairing", "Lcom/stan/lightphotobackup/pairing/PairingSession;", "error", "", "manualStatus", "Lcom/stan/lightphotobackup/ui/ManualStatus;", "(Lcom/stan/lightphotobackup/pairing/PairingSession;Ljava/lang/String;Lcom/stan/lightphotobackup/ui/ManualStatus;)V", "getError", "()Ljava/lang/String;", "getManualStatus", "()Lcom/stan/lightphotobackup/ui/ManualStatus;", "getPairing", "()Lcom/stan/lightphotobackup/pairing/PairingSession;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"})
final class TransientState {
    @org.jetbrains.annotations.Nullable()
    private final com.stan.lightphotobackup.pairing.PairingSession pairing = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.ui.ManualStatus manualStatus = null;
    
    public TransientState(@org.jetbrains.annotations.Nullable()
    com.stan.lightphotobackup.pairing.PairingSession pairing, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.ManualStatus manualStatus) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.pairing.PairingSession getPairing() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.ManualStatus getManualStatus() {
        return null;
    }
    
    public TransientState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.stan.lightphotobackup.pairing.PairingSession component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.ManualStatus component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.ui.TransientState copy(@org.jetbrains.annotations.Nullable()
    com.stan.lightphotobackup.pairing.PairingSession pairing, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.ManualStatus manualStatus) {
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