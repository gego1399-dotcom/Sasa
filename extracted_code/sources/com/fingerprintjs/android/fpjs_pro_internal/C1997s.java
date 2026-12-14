package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1997s extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28412b;

    /* renamed from: c, reason: collision with root package name */
    public static int f28413c;

    /* renamed from: a, reason: collision with root package name */
    public final String f28414a;

    static {
        d();
        c();
        f28412b = 0;
        f28413c = 1;
    }

    public C1997s(String str) {
        super(null);
        this.f28414a = str;
    }

    public static void c() {
    }

    public static void d() {
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final /* synthetic */ Object a() {
        int i10 = f28413c + 1;
        f28412b = i10 % 128;
        if (i10 % 2 != 0) {
            b();
            throw null;
        }
        String b7 = b();
        int i11 = f28412b;
        int i12 = (i11 ^ 101) + ((i11 & 101) << 1);
        f28413c = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 44 / 0;
        }
        return b7;
    }

    public final String b() {
        int i10 = f28413c;
        int i11 = (i10 ^ 5) + ((i10 & 5) << 1);
        f28412b = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        f28412b = (i10 + 9) % 128;
        return this.f28414a;
    }
}
