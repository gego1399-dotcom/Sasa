package com.fingerprintjs.android.fpjs_pro;

import android.os.SystemClock;

/* renamed from: com.fingerprintjs.android.fpjs_pro.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1706d extends Error {

    /* renamed from: e, reason: collision with root package name */
    public static int f26907e;

    /* renamed from: f, reason: collision with root package name */
    public static int f26908f;

    public static int b() {
        int i10 = f26907e;
        int i11 = i10 % 8910333;
        f26907e = i10 + 1;
        if (i11 != 0) {
            return f26908f;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f26908f = uptimeMillis;
        return uptimeMillis;
    }
}
