package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.x2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2020x2 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28529c;

    /* renamed from: d, reason: collision with root package name */
    public static int f28530d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28531e;

    /* renamed from: a, reason: collision with root package name */
    public final String f28532a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28533b;

    public C2020x2(String str, String str2) {
        this.f28532a = str;
        this.f28533b = str2;
    }

    public static int a() {
        int i10 = f28530d;
        int i11 = i10 % 7930215;
        f28530d = i10 + 1;
        if (i11 != 0) {
            return f28531e;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f28531e = elapsedRealtime;
        return elapsedRealtime;
    }
}
