package com.stan.lightphotobackup.database;

import android.content.Context;
import androidx.room.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\b"}, d2 = {"Lcom/stan/lightphotobackup/database/BackupDatabase;", "Landroidx/room/RoomDatabase;", "()V", "records", "Lcom/stan/lightphotobackup/database/BackupRecordDao;", "summary", "Lcom/stan/lightphotobackup/database/SummaryDao;", "Companion", "app_release"})
@androidx.room.Database(entities = {com.stan.lightphotobackup.database.BackupRecord.class, com.stan.lightphotobackup.database.BackupSummary.class}, version = 1, exportSchema = true)
@androidx.room.TypeConverters(value = {com.stan.lightphotobackup.database.Converters.class})
public abstract class BackupDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.database.BackupDatabase.Companion Companion = null;
    
    public BackupDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stan.lightphotobackup.database.BackupRecordDao records();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.stan.lightphotobackup.database.SummaryDao summary();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/stan/lightphotobackup/database/BackupDatabase$Companion;", "", "()V", "create", "Lcom/stan/lightphotobackup/database/BackupDatabase;", "c", "Landroid/content/Context;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.database.BackupDatabase create(@org.jetbrains.annotations.NotNull()
        android.content.Context c) {
            return null;
        }
    }
}