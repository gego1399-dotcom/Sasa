package com.fingerprintjs.android.fpjs_pro_internal;

/* loaded from: classes3.dex */
public final class Q0 {

    /* renamed from: d, reason: collision with root package name */
    public static int f27751d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Integer f27752a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f27753b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f27754c;

    public Q0(Integer num, Boolean bool, Boolean bool2) {
        this.f27752a = num;
        this.f27753b = bool;
        this.f27754c = bool2;
    }

    public final Boolean a() {
        int i10 = f27751d;
        if (((i10 ^ 111) + ((i10 & 111) << 1)) % 2 == 0) {
            return this.f27753b;
        }
        throw null;
    }
}
