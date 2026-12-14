package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1990q extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28361b = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f28362a;

    public C1990q(String str) {
        super(null);
        this.f28362a = str;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = (f28361b + 75) % 128;
        int i11 = ((i10 | 67) << 1) - (i10 ^ 67);
        f28361b = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 63 / 0;
        }
        f28361b = ((i10 ^ 63) + ((i10 & 63) << 1)) % 128;
        return this.f28362a;
    }
}
