package com.fingerprintjs.android.fpjs_pro_internal;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2001t extends F3<String> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28434b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28435c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final String f28436a;

    public C2001t(String str) {
        super(null);
        this.f28436a = str;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final /* synthetic */ Object a() {
        int i10 = f28434b + 13;
        f28435c = i10 % 128;
        if (i10 % 2 != 0) {
            return b();
        }
        b();
        throw null;
    }

    public final String b() {
        int i10 = f28435c;
        int i11 = (i10 ^ 83) + ((i10 & 83) << 1);
        f28434b = i11 % 128;
        if (i11 % 2 == 0) {
            return this.f28436a;
        }
        throw null;
    }
}
