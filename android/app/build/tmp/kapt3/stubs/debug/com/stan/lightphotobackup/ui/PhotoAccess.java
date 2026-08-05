package com.stan.lightphotobackup.ui;

import android.os.Build;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.*;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.style.TextAlign;
import com.stan.lightphotobackup.BuildConfig;
import com.stan.lightphotobackup.backup.BackupProvider;
import com.stan.lightphotobackup.database.BackupStatus;
import com.thelightphone.sdk.ui.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/stan/lightphotobackup/ui/PhotoAccess;", "", "(Ljava/lang/String;I)V", "NONE", "LIMITED", "FULL", "app_debug"})
public enum PhotoAccess {
    /*public static final*/ NONE /* = new NONE() */,
    /*public static final*/ LIMITED /* = new LIMITED() */,
    /*public static final*/ FULL /* = new FULL() */;
    
    PhotoAccess() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stan.lightphotobackup.ui.PhotoAccess> getEntries() {
        return null;
    }
}