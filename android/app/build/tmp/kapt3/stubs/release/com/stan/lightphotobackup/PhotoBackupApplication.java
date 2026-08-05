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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/stan/lightphotobackup/PhotoBackupApplication;", "Landroid/app/Application;", "()V", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "container", "Lcom/stan/lightphotobackup/AppContainer;", "getContainer", "()Lcom/stan/lightphotobackup/AppContainer;", "setContainer", "(Lcom/stan/lightphotobackup/AppContainer;)V", "onCreate", "", "app_release"})
public final class PhotoBackupApplication extends android.app.Application {
    public com.stan.lightphotobackup.AppContainer container;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope appScope = null;
    
    public PhotoBackupApplication() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.stan.lightphotobackup.AppContainer getContainer() {
        return null;
    }
    
    public final void setContainer(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.AppContainer p0) {
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
}