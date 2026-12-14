package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2005u extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28447b;

    /* renamed from: c, reason: collision with root package name */
    public static int f28448c;

    /* renamed from: a, reason: collision with root package name */
    public final String f28449a;

    public C2005u(String str) {
        super(null);
        this.f28449a = str;
    }

    public static int b() {
        int i10 = f28447b;
        int i11 = i10 % 5367566;
        f28447b = i10 + 1;
        if (i11 != 0) {
            return f28448c;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f28448c = elapsedCpuTime;
        return elapsedCpuTime;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        return this.f28449a;
    }
}
