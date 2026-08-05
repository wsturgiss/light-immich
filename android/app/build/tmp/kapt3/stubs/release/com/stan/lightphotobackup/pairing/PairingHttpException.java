package com.stan.lightphotobackup.pairing;

import com.stan.lightphotobackup.BuildConfig;
import android.util.Log;
import java.io.IOException;
import java.time.Instant;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/stan/lightphotobackup/pairing/PairingHttpException;", "Ljava/io/IOException;", "status", "", "(I)V", "getStatus", "()I", "app_release"})
public final class PairingHttpException extends java.io.IOException {
    private final int status = 0;
    
    public PairingHttpException(int status) {
        super();
    }
    
    public final int getStatus() {
        return 0;
    }
}