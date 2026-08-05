package com.stan.lightphotobackup.pairing;

import com.stan.lightphotobackup.BuildConfig;
import android.util.Log;
import java.io.IOException;
import java.time.Instant;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/stan/lightphotobackup/pairing/PairingRepository;", "", "api", "Lcom/stan/lightphotobackup/pairing/PairingApi;", "store", "Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;", "(Lcom/stan/lightphotobackup/pairing/PairingApi;Lcom/stan/lightphotobackup/pairing/SecureCredentialStore;)V", "cached", "Lcom/stan/lightphotobackup/pairing/AccessTokenResponse;", "configured", "", "getConfigured", "()Z", "accessToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connected", "disconnect", "", "poll", "Lcom/stan/lightphotobackup/pairing/PairingPoll;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "Lcom/stan/lightphotobackup/pairing/PairingSession;", "app_release"})
public final class PairingRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.pairing.PairingApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.stan.lightphotobackup.pairing.SecureCredentialStore store = null;
    @org.jetbrains.annotations.Nullable()
    private com.stan.lightphotobackup.pairing.AccessTokenResponse cached;
    
    public PairingRepository(@org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.pairing.PairingApi api, @org.jetbrains.annotations.NotNull()
    com.stan.lightphotobackup.pairing.SecureCredentialStore store) {
        super();
    }
    
    public final boolean connected() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object start(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.pairing.PairingSession> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object poll(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.stan.lightphotobackup.pairing.PairingPoll> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object accessToken(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object disconnect(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    public final boolean getConfigured() {
        return false;
    }
}