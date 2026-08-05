package com.stan.lightphotobackup.backup;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import com.stan.lightphotobackup.database.*;
import com.stan.lightphotobackup.google.UploadException;
import com.stan.lightphotobackup.media.*;
import com.stan.lightphotobackup.pairing.PairingRepository;
import com.stan.lightphotobackup.settings.SettingsRepository;
import kotlinx.coroutines.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R,\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupCoordinator;", "", "context", "Landroid/content/Context;", "db", "Lcom/stan/lightphotobackup/database/BackupDatabase;", "media", "Lcom/stan/lightphotobackup/media/CameraMediaRepository;", "credential", "Lkotlin/Function2;", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "Lkotlin/coroutines/Continuation;", "Lcom/stan/lightphotobackup/backup/BackupCredential;", "uploaders", "", "Lcom/stan/lightphotobackup/backup/BackupUploader;", "settings", "Lcom/stan/lightphotobackup/settings/SettingsRepository;", "(Landroid/content/Context;Lcom/stan/lightphotobackup/database/BackupDatabase;Lcom/stan/lightphotobackup/media/CameraMediaRepository;Lkotlin/jvm/functions/Function2;Ljava/util/Map;Lcom/stan/lightphotobackup/settings/SettingsRepository;)V", "Lkotlin/jvm/functions/Function2;", "discover", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/stan/lightphotobackup/backup/BackupResult;", "Companion", "app_release"})
public final class BackupCoordinator {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.database.BackupDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.media.CameraMediaRepository media = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function2<com.stan.lightphotobackup.backup.BackupProvider, kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.backup.BackupCredential>, java.lang.Object> credential = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<com.stan.lightphotobackup.backup.BackupProvider, com.stan.lightphotobackup.backup.BackupUploader> uploaders = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.settings.SettingsRepository settings = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.sync.Mutex mutex = null;
    public static final long SETTLE_MS = 30000L;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.backup.BackupCoordinator.Companion Companion = null;
    
    public BackupCoordinator(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupDatabase db, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.media.CameraMediaRepository media, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.stan.lightphotobackup.backup.BackupProvider, ? super kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.backup.BackupCredential>, ? extends java.lang.Object> credential, @org.jetbrains.annotations.NotNull()
    java.util.Map<com.stan.lightphotobackup.backup.BackupProvider, ? extends com.stan.lightphotobackup.backup.BackupUploader> uploaders, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.settings.SettingsRepository settings) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object discover(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object run(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.backup.BackupResult> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupCoordinator$Companion;", "", "()V", "SETTLE_MS", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}