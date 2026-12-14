package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1986p extends F3<Integer> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28344b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28345c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final int f28346a;

    public C1986p(int i10) {
        super(null);
        this.f28346a = i10;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final /* synthetic */ Object a() {
        int i10 = f28345c + 39;
        f28344b = i10 % 128;
        if (i10 % 2 == 0) {
            return b();
        }
        b();
        throw null;
    }

    public final Integer b() {
        int i10 = f28344b;
        int i11 = ((i10 | 21) << 1) - (i10 ^ 21);
        f28345c = i11 % 128;
        if (i11 % 2 != 0) {
            return Integer.valueOf(this.f28346a);
        }
        throw null;
    }
}
