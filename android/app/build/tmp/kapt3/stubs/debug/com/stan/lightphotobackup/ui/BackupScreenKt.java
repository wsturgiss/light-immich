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

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001aJ\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u001a\u001c\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0003\u001a&\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u001a&\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a&\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u001a*\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003\u001a\u001b\u0010\u001d\u001a\u00020\u00012\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005\u00a2\u0006\u0002\b\u001fH\u0007\u001a.\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u0018\u0010$\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003\u001a\\\u0010%\u001a\u00020\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010&\u001a\n\u0018\u00010\'j\u0004\u0018\u0001`(2\u0016\b\u0002\u0010)\u001a\u0010\u0012\f\u0012\n\u0018\u00010\'j\u0004\u0018\u0001`+0*2\u001c\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00010,\u00a2\u0006\u0002\b\u001f\u00a2\u0006\u0002\b.H\u0003\u001a\u0010\u0010/\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u0003H\u0003\u001a&\u00101\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00192\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a\u001a\u00103\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u00032\b\b\u0002\u00104\u001a\u00020\u0019H\u0003\u001a\u0010\u00105\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u000e\u00106\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u000207\u001a\u0010\u00108\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H\u0002\u001a\u0018\u00109\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u0017H\u0002\u001a\u0010\u0010;\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\bH\u0002\u00a8\u0006<"}, d2 = {"ActionRow", "", "label", "", "onClick", "Lkotlin/Function0;", "BackupScreen", "state", "Lcom/stan/lightphotobackup/ui/BackupUiState;", "access", "Lcom/stan/lightphotobackup/ui/PhotoAccess;", "requestPermission", "details", "configureImmich", "vm", "Lcom/stan/lightphotobackup/ui/BackupViewModel;", "BodyMessage", "title", "message", "DetailsScreen", "back", "FrequencyRow", "minutes", "", "selected", "", "ImmichSetupScreen", "InformationRow", "value", "PhotoBackupTheme", "content", "Landroidx/compose/runtime/Composable;", "ProviderRow", "provider", "Lcom/stan/lightphotobackup/backup/BackupProvider;", "enabled", "ProviderSection", "ScreenFrame", "leftButton", "Lcom/thelightphone/sdk/ui/LightBarButton;", "Lcom/thelightphone/sdk/ui/LightTopBarButton;", "bottomItems", "", "Lcom/thelightphone/sdk/ui/LightBottomBarItem;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "SectionLabel", "text", "ToggleRow", "checked", "Value", "monospace", "failedCount", "formatDate", "", "frequencyLabel", "statusText", "waiting", "waitingCount", "app_debug"})
public final class BackupScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void PhotoBackupTheme(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ScreenFrame(java.lang.String title, com.thelightphone.sdk.ui.LightBarButton leftButton, java.util.List<? extends com.thelightphone.sdk.ui.LightBarButton> bottomItems, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.ColumnScope, kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionLabel(java.lang.String text) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void Value(java.lang.String text, boolean monospace) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void InformationRow(java.lang.String label, java.lang.String value, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ToggleRow(java.lang.String label, boolean checked, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    private static final java.lang.String frequencyLabel(int minutes) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ProviderRow(com.stan.lightphotobackup.backup.BackupProvider provider, boolean selected, boolean enabled, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ProviderSection(com.stan.lightphotobackup.ui.BackupUiState state, com.stan.lightphotobackup.ui.BackupViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FrequencyRow(int minutes, boolean selected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ActionRow(java.lang.String label, kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void BodyMessage(java.lang.String title, java.lang.String message) {
    }
    
    private static final int waitingCount(com.stan.lightphotobackup.ui.BackupUiState state) {
        return 0;
    }
    
    private static final int failedCount(com.stan.lightphotobackup.ui.BackupUiState state) {
        return 0;
    }
    
    private static final java.lang.String statusText(com.stan.lightphotobackup.ui.BackupUiState state, int waiting) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void BackupScreen(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupUiState state, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.PhotoAccess access, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> requestPermission, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> details, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> configureImmich, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    @kotlin.OptIn(markerClass = {androidx.compose.foundation.ExperimentalFoundationApi.class})
    public static final void ImmichSetupScreen(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupUiState state, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> back, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupViewModel vm) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String formatDate(long value) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DetailsScreen(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupUiState state, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> back, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.ui.BackupViewModel vm) {
    }
}