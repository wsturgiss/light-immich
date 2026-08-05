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

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u00b4\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\"\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003\u001a(\u0010\r\u001a\u00020\u00062\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0018\u00010\bj\u0004\u0018\u0001`\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001a0\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007\u001av\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\'H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b(\u0010)\u001a%\u0010*\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u00022\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00060-\u00a2\u0006\u0002\b.H\u0007\u001aB\u0010/\u001a\u00020\u00062\u0010\b\u0002\u00100\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`12\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\u0010\b\u0002\u00104\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`12\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002\u001a\u0010\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u000206H\u0002\u001a\u0011\u0010;\u001a\u00020<*\u00020\nH\u0007\u00a2\u0006\u0002\u0010=\u001aB\u0010>\u001a\u00020\u0012*\u00020\u00122\b\b\u0002\u0010?\u001a\u00020\f2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010A\u001a\u0004\u0018\u00010B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060-\u00f8\u0001\u0000\u00a2\u0006\u0002\bD\u001a\f\u0010E\u001a\u00020F*\u00020FH\u0003\u001a\u0016\u0010E\u001a\u00020G*\u00020GH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\bH\u0010I\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000*\n\u0010J\"\u00020\b2\u00020\b*\n\u0010K\"\u00020\b2\u00020\b\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006L"}, d2 = {"LocalLightColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/thelightphone/sdk/ui/LightColors;", "LocalLightTypography", "Lcom/thelightphone/sdk/ui/LightTypography;", "LightBarButtonView", "", "button", "Lcom/thelightphone/sdk/ui/LightBarButton;", "heightUnits", "", "useSpacerWhenNull", "", "LightBottomBar", "items", "", "Lcom/thelightphone/sdk/ui/LightBottomBarItem;", "modifier", "Landroidx/compose/ui/Modifier;", "LightIcon", "icon", "Lcom/thelightphone/sdk/ui/LightIconConfiguration;", "size", "contentDescription", "", "LightText", "text", "variant", "Lcom/thelightphone/sdk/ui/LightTextVariant;", "align", "Landroidx/compose/ui/text/style/TextAlign;", "lighten", "underline", "monospace", "maxLines", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "color", "Landroidx/compose/ui/graphics/Color;", "LightText-IlRUd1k", "(Ljava/lang/String;Lcom/thelightphone/sdk/ui/LightTextVariant;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/style/TextAlign;ZZZIILandroidx/compose/ui/graphics/Color;)V", "LightTheme", "colors", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "LightTopBar", "leftButton", "Lcom/thelightphone/sdk/ui/LightTopBarButton;", "center", "Lcom/thelightphone/sdk/ui/LightTopBarCenter;", "rightButton", "lightFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "context", "Landroid/content/Context;", "typography", "font", "gridUnitsAsDp", "Landroidx/compose/ui/unit/Dp;", "(F)F", "lightClickable", "enabled", "onClickLabel", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "lightClickable-XHw0xAI", "scaled", "Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/unit/TextUnit;", "scaled--R2X_6o", "(J)J", "LightBottomBarItem", "LightTopBarButton", "app_release"})
public final class LightUiKt {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.compose.runtime.ProvidableCompositionLocal<com.thelightphone.sdk.ui.LightColors> LocalLightColors = null;
    @org.jetbrains.annotations.NotNull()
    private static final androidx.compose.runtime.ProvidableCompositionLocal<com.thelightphone.sdk.ui.LightTypography> LocalLightTypography = null;
    
    private static final com.thelightphone.sdk.ui.LightTypography typography(androidx.compose.ui.text.font.FontFamily font) {
        return null;
    }
    
    private static final androidx.compose.ui.text.font.FontFamily lightFontFamily(android.content.Context context) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LightTheme(@org.jetbrains.annotations.NotNull()
    com.thelightphone.sdk.ui.LightColors colors, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final float gridUnitsAsDp(float $this$gridUnitsAsDp) {
        return 0.0F;
    }
    
    @androidx.compose.runtime.Composable()
    private static final androidx.compose.ui.text.TextStyle scaled(androidx.compose.ui.text.TextStyle $this$scaled) {
        return null;
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LightIcon(@org.jetbrains.annotations.NotNull()
    com.thelightphone.sdk.ui.LightIconConfiguration icon, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, float size, @org.jetbrains.annotations.Nullable()
    java.lang.String contentDescription) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void LightBarButtonView(com.thelightphone.sdk.ui.LightBarButton button, float heightUnits, boolean useSpacerWhenNull) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LightTopBar(@org.jetbrains.annotations.Nullable()
    com.thelightphone.sdk.ui.LightBarButton leftButton, @org.jetbrains.annotations.Nullable()
    com.thelightphone.sdk.ui.LightTopBarCenter center, @org.jetbrains.annotations.Nullable()
    com.thelightphone.sdk.ui.LightBarButton rightButton, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LightBottomBar(@org.jetbrains.annotations.NotNull()
    java.util.List<? extends com.thelightphone.sdk.ui.LightBarButton> items, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}