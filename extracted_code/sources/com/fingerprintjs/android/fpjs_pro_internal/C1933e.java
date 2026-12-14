package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1933e {

    /* renamed from: a, reason: collision with root package name */
    public static int f28037a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28038b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28039c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28040d = 1;

    public static int component5() {
        int i10 = f28037a;
        int i11 = i10 % 8716838;
        f28037a = i10 + 1;
        if (i11 != 0) {
            return f28038b;
        }
        int myTid = Process.myTid();
        f28038b = myTid;
        return myTid;
    }
}
