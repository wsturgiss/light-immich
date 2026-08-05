package com.thelightphone.sdk.ui;

import android.content.Context;
import android.graphics.fonts.SystemFonts;
import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.*;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.*;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/thelightphone/sdk/ui/LightThemeController;", "", "()V", "colors", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/thelightphone/sdk/ui/LightColors;", "getColors", "()Lkotlinx/coroutines/flow/StateFlow;", "mutableColors", "Lkotlinx/coroutines/flow/MutableStateFlow;", "setDarkTheme", "", "setLightTheme", "toggle", "app_release"})
public final class LightThemeController {
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.MutableStateFlow<com.thelightphone.sdk.ui.LightColors> mutableColors = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlinx.coroutines.flow.StateFlow<com.thelightphone.sdk.ui.LightColors> colors = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.thelightphone.sdk.ui.LightThemeController INSTANCE = null;
    
    private LightThemeController() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.thelightphone.sdk.ui.LightColors> getColors() {
        return null;
    }
    
    public final void setDarkTheme() {
    }
    
    public final void setLightTheme() {
    }
    
    public final void toggle() {
    }
}