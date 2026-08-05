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

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u001a\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a8\u0006\n"}, d2 = {"canStartManual", "", "status", "Lcom/stan/lightphotobackup/ui/ManualStatus;", "cellularOverride", "manualStatusFor", "state", "Landroidx/work/WorkInfo$State;", "category", "", "app_release"})
public final class BackupViewModelKt {
    
    public static final boolean canStartManual(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.ManualStatus status, boolean cellularOverride) {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.ui.ManualStatus manualStatusFor(@org.jetbrains.annotations.NotNull()
    androidx.work.WorkInfo.State state, @org.jetbrains.annotations.Nullable()
    java.lang.String category) {
        return null;
    }
}