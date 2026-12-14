package com.incognia.internal;

import android.os.Build;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class W6 {
    public static Long b() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                return Long.valueOf(SystemClock.currentNetworkTimeClock().millis());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
