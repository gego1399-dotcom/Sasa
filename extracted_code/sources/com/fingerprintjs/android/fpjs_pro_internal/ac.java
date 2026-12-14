package com.fingerprintjs.android.fpjs_pro_internal;

/* loaded from: classes3.dex */
public final class ac extends F3<Long> {

    /* renamed from: b, reason: collision with root package name */
    public static int f27892b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27893c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final long f27894a;

    public ac(long j10) {
        super(null);
        this.f27894a = j10;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final /* synthetic */ Object a() {
        int i10 = f27892b;
        int i11 = ((i10 | 123) << 1) - (i10 ^ 123);
        f27893c = i11 % 128;
        if (i11 % 2 == 0) {
            b();
            throw null;
        }
        Long b7 = b();
        int i12 = f27893c;
        int i13 = (i12 ^ 117) + ((i12 & 117) << 1);
        f27892b = i13 % 128;
        if (i13 % 2 == 0) {
            return b7;
        }
        throw null;
    }

    public final Long b() {
        int i10 = f27892b;
        int i11 = (i10 ^ 101) + ((i10 & 101) << 1);
        f27893c = i11 % 128;
        if (i11 % 2 != 0) {
            return Long.valueOf(this.f27894a);
        }
        throw null;
    }
}
