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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n"}, d2 = {"Lcom/stan/lightphotobackup/ui/ManualStatus;", "", "(Ljava/lang/String;I)V", "IDLE", "STARTING", "WAITING_FOR_NETWORK", "RUNNING", "SUCCEEDED", "FAILED", "AUTHORIZATION_EXPIRED", "app_release"})
public enum ManualStatus {
    /*public static final*/ IDLE /* = new IDLE() */,
    /*public static final*/ STARTING /* = new STARTING() */,
    /*public static final*/ WAITING_FOR_NETWORK /* = new WAITING_FOR_NETWORK() */,
    /*public static final*/ RUNNING /* = new RUNNING() */,
    /*public static final*/ SUCCEEDED /* = new SUCCEEDED() */,
    /*public static final*/ FAILED /* = new FAILED() */,
    /*public static final*/ AUTHORIZATION_EXPIRED /* = new AUTHORIZATION_EXPIRED() */;
    
    ManualStatus() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stan.lightphotobackup.ui.ManualStatus> getEntries() {
        return null;
    }
}