package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2013w extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28491b = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f28492a;

    public C2013w(String str) {
        super(null);
        this.f28492a = str;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = f28491b;
        int i11 = (i10 & 9) + (i10 | 9);
        int i12 = i11 % 128;
        if (i11 % 2 == 0) {
            int i13 = i12 + 123;
            f28491b = i13 % 128;
            if (i13 % 2 != 0) {
                return this.f28492a;
            }
            throw null;
        }
        int i14 = i12 + 123;
        f28491b = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
        throw null;
    }
}
