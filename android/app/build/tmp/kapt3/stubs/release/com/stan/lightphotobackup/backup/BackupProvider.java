package com.stan.lightphotobackup.backup;

import com.stan.lightphotobackup.database.BackupRecord;

/**
 * A destination registered by this build of the app.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupProvider;", "", "displayName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "GOOGLE_PHOTOS", "IMMICH", "Companion", "app_release"})
public enum BackupProvider {
    /*public static final*/ GOOGLE_PHOTOS /* = new GOOGLE_PHOTOS(null) */,
    /*public static final*/ IMMICH /* = new IMMICH(null) */;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String displayName = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.util.List<com.stan.lightphotobackup.backup.BackupProvider> available = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.stan.lightphotobackup.backup.BackupProvider.Companion Companion = null;
    
    BackupProvider(java.lang.String displayName) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.stan.lightphotobackup.backup.BackupProvider> getEntries() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000b"}, d2 = {"Lcom/stan/lightphotobackup/backup/BackupProvider$Companion;", "", "()V", "available", "", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "getAvailable", "()Ljava/util/List;", "fromStoredValue", "value", "", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.stan.lightphotobackup.backup.BackupProvider> getAvailable() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.backup.BackupProvider fromStoredValue(@org.jetbrains.annotations.Nullable()
        java.lang.String value) {
            return null;
        }
    }
}