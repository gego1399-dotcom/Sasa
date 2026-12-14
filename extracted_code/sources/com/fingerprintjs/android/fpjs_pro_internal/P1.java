package com.fingerprintjs.android.fpjs_pro_internal;

/* loaded from: classes3.dex */
public final class P1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f27322a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f27323b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static int f27324c;

    /* renamed from: d, reason: collision with root package name */
    public static int f27325d;

    public static int a() {
        int i10 = f27324c;
        int i11 = i10 % 5185439;
        f27324c = i10 + 1;
        if (i11 != 0) {
            return f27325d;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f27325d = maxMemory;
        return maxMemory;
    }
}
