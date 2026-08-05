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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0016\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0014J\u001e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014J\u0006\u0010\u001e\u001a\u00020\u0012J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!H\u0002J\u0006\u0010\"\u001a\u00020\u0012J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0014J\u000e\u0010$\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020%J\u0016\u0010&\u001a\u00020\u00122\u0006\u0010\'\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020+J\u0006\u0010,\u001a\u00020\u0012J\u0006\u0010-\u001a\u00020\u0012J\u0006\u0010.\u001a\u00020\u0012J\u0006\u0010/\u001a\u00020\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2 = {"Lcom/stan/lightphotobackup/ui/BackupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "c", "Lcom/stan/lightphotobackup/AppContainer;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/stan/lightphotobackup/ui/BackupUiState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "transient", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/stan/lightphotobackup/ui/TransientState;", "workObserver", "Lkotlinx/coroutines/Job;", "backUpNow", "", "cellularOnce", "", "backup", "cancelPairing", "cellular", "value", "configureImmich", "baseUrl", "", "apiKey", "allowHttp", "disconnect", "observeWork", "id", "Ljava/util/UUID;", "pair", "periodic", "periodicMinutes", "", "poll", "session", "Lcom/stan/lightphotobackup/pairing/PairingSession;", "(Lcom/stan/lightphotobackup/pairing/PairingSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "provider", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "requeueImmich", "retry", "scan", "stop", "app_release"})
public final class BackupViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.AppContainer c = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job workObserver;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.stan.lightphotobackup.ui.BackupUiState> state = null;
    
    public BackupViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.stan.lightphotobackup.ui.BackupUiState> getState() {
        return null;
    }
    
    public final void scan() {
    }
    
    public final void pair() {
    }
    
    private final java.lang.Object poll(com.stan.lightphotobackup.pairing.PairingSession session, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final void cancelPairing() {
    }
    
    public final void backUpNow(boolean cellularOnce) {
    }
    
    public final void backup(boolean cellularOnce) {
    }
    
    private final void observeWork(java.util.UUID id) {
    }
    
    public final void stop() {
    }
    
    public final void cellular(boolean value) {
    }
    
    public final void periodic(boolean value) {
    }
    
    public final void periodicMinutes(int value) {
    }
    
    public final void provider(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupProvider value) {
    }
    
    public final void configureImmich(@org.jetbrains.annotations.NotNull()
    java.lang.String baseUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String apiKey, boolean allowHttp) {
    }
    
    public final void requeueImmich() {
    }
    
    public final void retry() {
    }
    
    public final void disconnect() {
    }
}