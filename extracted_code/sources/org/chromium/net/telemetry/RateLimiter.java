package org.chromium.net.telemetry;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class RateLimiter {
    private static final long ONE_SECOND_MILLIS = 1000;
    private int mSamplesLoggedDuringSecond;
    private final int mSamplesPerSeconds;
    private final Object mLock = new Object();
    private long mLastPermitMillis = Long.MIN_VALUE;

    public RateLimiter(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Expect sample rate to be > 0 sample(s) per second");
        }
        this.mSamplesPerSeconds = i10;
    }

    public boolean tryAcquire() {
        synchronized (this.mLock) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.mLastPermitMillis + ONE_SECOND_MILLIS <= elapsedRealtime) {
                    this.mSamplesLoggedDuringSecond = 1;
                    this.mLastPermitMillis = elapsedRealtime;
                    return true;
                }
                int i10 = this.mSamplesLoggedDuringSecond;
                if (i10 >= this.mSamplesPerSeconds) {
                    return false;
                }
                this.mSamplesLoggedDuringSecond = i10 + 1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
