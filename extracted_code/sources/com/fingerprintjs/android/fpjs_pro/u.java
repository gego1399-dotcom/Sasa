package com.fingerprintjs.android.fpjs_pro;

/* loaded from: classes3.dex */
public final class u extends Error {

    /* renamed from: e, reason: collision with root package name */
    public static int f26937e;

    /* renamed from: f, reason: collision with root package name */
    public static int f26938f;

    public static int b() {
        int i10 = f26937e;
        int i11 = i10 % 9683574;
        f26937e = i10 + 1;
        if (i11 != 0) {
            return f26938f;
        }
        int maxMemory = (int) Runtime.getRuntime().maxMemory();
        f26938f = maxMemory;
        return maxMemory;
    }
}
