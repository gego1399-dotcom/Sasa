package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1982o extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28327b;

    /* renamed from: a, reason: collision with root package name */
    public final String f28328a;

    static {
        c();
        b();
        f28327b = 0;
    }

    public C1982o(String str) {
        super(null);
        this.f28328a = str;
    }

    public static void b() {
    }

    public static void c() {
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = f28327b;
        int i11 = (i10 & 9) + (i10 | 9);
        int i12 = i11 % 128;
        if (i11 % 2 == 0) {
            int i13 = i12 + 3;
            f28327b = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            int i14 = 61 / 0;
            throw null;
        }
        int i15 = i12 + 3;
        f28327b = i15 % 128;
        if (i15 % 2 != 0) {
            int i16 = 61 / 0;
        }
        int i17 = (i12 ^ 125) + ((i12 & 125) << 1);
        f28327b = i17 % 128;
        if (i17 % 2 == 0) {
            return this.f28328a;
        }
        throw null;
    }
}
