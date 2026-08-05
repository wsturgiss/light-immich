package com.stan.lightphotobackup;

import com.stan.lightphotobackup.database.BackupStatus;
import com.stan.lightphotobackup.google.GooglePhotosUploader;
import com.stan.lightphotobackup.media.*;
import com.stan.lightphotobackup.ui.*;
import com.stan.lightphotobackup.backup.BackupScheduler;
import com.stan.lightphotobackup.backup.BackupProvider;
import com.stan.lightphotobackup.immich.ImmichRepository;
import com.stan.lightphotobackup.immich.ImmichApi;
import androidx.work.*;
import org.junit.Test;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\b\u0010\u000f\u001a\u00020\u0004H\u0007J\b\u0010\u0010\u001a\u00020\u0004H\u0007J\b\u0010\u0011\u001a\u00020\u0004H\u0007J\b\u0010\u0012\u001a\u00020\u0004H\u0007J\b\u0010\u0013\u001a\u00020\u0004H\u0007J\b\u0010\u0014\u001a\u00020\u0004H\u0007J\b\u0010\u0015\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0004H\u0007J\b\u0010\u0017\u001a\u00020\u0004H\u0007J\b\u0010\u0018\u001a\u00020\u0004H\u0007J\b\u0010\u0019\u001a\u00020\u0004H\u0007J\b\u0010\u001a\u001a\u00020\u0004H\u0007J\b\u0010\u001b\u001a\u00020\u0004H\u0007J\b\u0010\u001c\u001a\u00020\u0004H\u0007\u00a8\u0006\u001d"}, d2 = {"Lcom/stan/lightphotobackup/PolicyTest;", "", "()V", "existingRecordsAndCountsAggregate", "", "immichUrlAddsHttpsAndRemovesTrailingSlash", "item", "Lcom/stan/lightphotobackup/media/DiscoveryItem;", "id", "", "volume", "", "path", "lightPathsAccepted", "manualWorkReplacesStaleRequests", "mimeTypesAreNarrow", "nullDateTakenFallsBackToDateAdded", "periodicFrequenciesAreLegalAndDefaultToThirtyMinutes", "providerDefaultsToGooglePhotosForNewOrUnknownPreferences", "repeatedTapsAreBoundedAndButtonReenables", "retryClassification", "screenshotPathsAccepted", "stableExistingAndRecentSettling", "stateAndDateUtilities", "unreachableImmichServerIsRetryable", "unrelatedPathsRejected", "volumesAndIdentityDeduplicate", "workInfoReachesVisibleUiStates", "zeroMediaStoreSizeUsesStreamingLength", "app_debugUnitTest"})
public final class PolicyTest {
    
    public PolicyTest() {
        super();
    }
    
    @org.junit.Test()
    public final void lightPathsAccepted() {
    }
    
    @org.junit.Test()
    public final void screenshotPathsAccepted() {
    }
    
    @org.junit.Test()
    public final void unrelatedPathsRejected() {
    }
    
    @org.junit.Test()
    public final void mimeTypesAreNarrow() {
    }
    
    @org.junit.Test()
    public final void nullDateTakenFallsBackToDateAdded() {
    }
    
    @org.junit.Test()
    public final void stableExistingAndRecentSettling() {
    }
    
    @org.junit.Test()
    public final void volumesAndIdentityDeduplicate() {
    }
    
    @org.junit.Test()
    public final void existingRecordsAndCountsAggregate() {
    }
    
    @org.junit.Test()
    public final void retryClassification() {
    }
    
    @org.junit.Test()
    public final void unreachableImmichServerIsRetryable() {
    }
    
    @org.junit.Test()
    public final void zeroMediaStoreSizeUsesStreamingLength() {
    }
    
    @org.junit.Test()
    public final void stateAndDateUtilities() {
    }
    
    @org.junit.Test()
    public final void manualWorkReplacesStaleRequests() {
    }
    
    @org.junit.Test()
    public final void workInfoReachesVisibleUiStates() {
    }
    
    @org.junit.Test()
    public final void repeatedTapsAreBoundedAndButtonReenables() {
    }
    
    @org.junit.Test()
    public final void periodicFrequenciesAreLegalAndDefaultToThirtyMinutes() {
    }
    
    @org.junit.Test()
    public final void providerDefaultsToGooglePhotosForNewOrUnknownPreferences() {
    }
    
    @org.junit.Test()
    public final void immichUrlAddsHttpsAndRemovesTrailingSlash() {
    }
    
    private final com.stan.lightphotobackup.media.DiscoveryItem item(long id, java.lang.String volume, java.lang.String path) {
        return null;
    }
}