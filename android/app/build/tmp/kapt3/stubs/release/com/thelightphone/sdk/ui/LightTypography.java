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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u0081\u0001\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020/H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u00060"}, d2 = {"Lcom/thelightphone/sdk/ui/LightTypography;", "", "title", "Landroidx/compose/ui/text/TextStyle;", "subtitle", "heading", "subheading", "copy", "button", "paragraph", "paragraphWide", "detail", "fine", "superfine", "micro", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "getButton", "()Landroidx/compose/ui/text/TextStyle;", "getCopy", "getDetail", "getFine", "getHeading", "getMicro", "getParagraph", "getParagraphWide", "getSubheading", "getSubtitle", "getSuperfine", "getTitle", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "equals", "", "other", "hashCode", "", "toString", "", "app_release"})
@androidx.compose.runtime.Immutable()
public final class LightTypography {
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle title = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle subtitle = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle heading = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle subheading = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle copy = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle button = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle paragraph = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle paragraphWide = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle detail = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle fine = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle superfine = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.text.TextStyle micro = null;
    
    public LightTypography(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle title, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle subtitle, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle heading, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle subheading, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle copy, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle button, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle paragraph, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle paragraphWide, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle detail, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle fine, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle superfine, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle micro) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getTitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getSubtitle() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getHeading() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getSubheading() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getCopy() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getButton() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getParagraph() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getParagraphWide() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getDetail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getFine() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getSuperfine() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle getMicro() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.text.TextStyle component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.thelightphone.sdk.ui.LightTypography copy(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle title, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle subtitle, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle heading, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle subheading, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle copy, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle button, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle paragraph, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle paragraphWide, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle detail, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle fine, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle superfine, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.text.TextStyle micro) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}