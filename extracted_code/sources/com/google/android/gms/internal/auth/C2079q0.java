package com.google.android.gms.internal.auth;

import A.AbstractC0032a;

/* renamed from: com.google.android.gms.internal.auth.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2079q0 implements InterfaceC2092x0 {

    /* renamed from: a, reason: collision with root package name */
    public final M f29434a;

    /* renamed from: b, reason: collision with root package name */
    public final B0 f29435b;

    public C2079q0(B0 b0, V v10, M m) {
        this.f29435b = b0;
        this.f29434a = m;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void a(Object obj) {
        this.f29435b.getClass();
        A0 a02 = ((Y) obj).zzc;
        if (a02.f29338d) {
            a02.f29338d = false;
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final boolean b(Y y6, Y y10) {
        this.f29435b.getClass();
        return y6.zzc.equals(y10.zzc);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final int c(Y y6) {
        this.f29435b.getClass();
        return y6.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void d(Object obj, byte[] bArr, int i10, int i11, P p10) {
        Y y6 = (Y) obj;
        if (y6.zzc == A0.f29334e) {
            y6.zzc = A0.a();
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void e(Object obj, Object obj2) {
        y0.a(this.f29435b, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final Y f() {
        M m = this.f29434a;
        return m instanceof Y ? ((Y) m).b() : ((L0) ((Y) m).h(5)).a();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final boolean g(Object obj) {
        throw AbstractC0032a.d(obj);
    }
}
