package com.stan.lightphotobackup.backup;

import com.stan.lightphotobackup.database.BackupRecord;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&\u00a8\u0006\u000b"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupUploader;", "", "create", "", "credential", "Lcom/stan/lightphotobackup/backup/BackupCredential;", "uploadToken", "name", "uploadBytes", "item", "Lcom/stan/lightphotobackup/database/BackupRecord;", "app_release"})
public abstract interface BackupUploader {
    
    @org.jetbrains.annotations.NotNull()
    public abstract java.lang.String uploadBytes(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.database.BackupRecord item);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.String create(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.backup.BackupCredential credential, @org.jetbrains.annotations.NotNull()
    java.lang.String uploadToken, @org.jetbrains.annotations.NotNull()
    java.lang.String name);
}