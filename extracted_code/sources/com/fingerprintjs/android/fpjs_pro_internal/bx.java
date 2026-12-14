package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;

/* loaded from: classes3.dex */
public class bx {

    /* renamed from: b, reason: collision with root package name */
    public static int f27953b;

    /* renamed from: c, reason: collision with root package name */
    public static int f27954c;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f27955a;

    public bx(byte[] bArr) {
        this.f27955a = bArr;
    }

    public static int a() {
        int i10 = f27953b;
        int i11 = i10 % 8378452;
        f27953b = i10 + 1;
        if (i11 != 0) {
            return f27954c;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f27954c = elapsedRealtime;
        return elapsedRealtime;
    }

    public final byte[] component5() {
        return this.f27955a;
    }
}
