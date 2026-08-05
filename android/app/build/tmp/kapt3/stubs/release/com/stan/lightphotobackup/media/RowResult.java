package com.stan.lightphotobackup.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.stan.lightphotobackup.BuildConfig;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007\u00a8\u0006\b"}, d2 = {"Lcom/stan/lightphotobackup/media/RowResult;", "", "Accepted", "MimeRejected", "PathRejected", "Lcom/stan/lightphotobackup/media/RowResult$Accepted;", "Lcom/stan/lightphotobackup/media/RowResult$MimeRejected;", "Lcom/stan/lightphotobackup/media/RowResult$PathRejected;", "app_release"})
public abstract interface RowResult {
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/stan/lightphotobackup/media/RowResult$Accepted;", "Lcom/stan/lightphotobackup/media/RowResult;", "photo", "Lcom/stan/lightphotobackup/media/LocalPhoto;", "folder", "Lcom/stan/lightphotobackup/media/PhotoFolder;", "(Lcom/stan/lightphotobackup/media/LocalPhoto;Lcom/stan/lightphotobackup/media/PhotoFolder;)V", "getFolder", "()Lcom/stan/lightphotobackup/media/PhotoFolder;", "getPhoto", "()Lcom/stan/lightphotobackup/media/LocalPhoto;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"})
    public static final class Accepted implements com.stan.lightphotobackup.media.RowResult {
        @org.jetbrains.annotations.NotNull()
        private final com.stan.lightphotobackup.media.LocalPhoto photo = null;
        @org.jetbrains.annotations.NotNull()
        private final com.stan.lightphotobackup.media.PhotoFolder folder = null;
        
        public Accepted(@org.jetbrains.annotations.NotNull()
        com.stan.lightphotobackup.media.LocalPhoto photo, @org.jetbrains.annotations.NotNull()
        com.stan.lightphotobackup.media.PhotoFolder folder) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.media.LocalPhoto getPhoto() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.media.PhotoFolder getFolder() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.media.LocalPhoto component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.media.PhotoFolder component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.stan.lightphotobackup.media.RowResult.Accepted copy(@org.jetbrains.annotations.NotNull()
        com.stan.lightphotobackup.media.LocalPhoto photo, @org.jetbrains.annotations.NotNull()
        com.stan.lightphotobackup.media.PhotoFolder folder) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/stan/lightphotobackup/media/RowResult$MimeRejected;", "Lcom/stan/lightphotobackup/media/RowResult;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"})
    public static final class MimeRejected implements com.stan.lightphotobackup.media.RowResult {
        @org.jetbrains.annotations.NotNull()
        public static final com.stan.lightphotobackup.media.RowResult.MimeRejected INSTANCE = null;
        
        private MimeRejected() {
            super();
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c7\n\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00d6\u0003J\t\u0010\u0007\u001a\u00020\bH\u00d6\u0001J\t\u0010\t\u001a\u00020\nH\u00d6\u0001\u00a8\u0006\u000b"}, d2 = {"Lcom/stan/lightphotobackup/media/RowResult$PathRejected;", "Lcom/stan/lightphotobackup/media/RowResult;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"})
    public static final class PathRejected implements com.stan.lightphotobackup.media.RowResult {
        @org.jetbrains.annotations.NotNull()
        public static final com.stan.lightphotobackup.media.RowResult.PathRejected INSTANCE = null;
        
        private PathRejected() {
            super();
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
}