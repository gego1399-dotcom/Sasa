package com.google.android.recaptcha.internal;

import A.AbstractC0032a;
import Ak.C0111h;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;

/* renamed from: com.google.android.recaptcha.internal.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2500o0 implements InterfaceC2580x0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2552u f32560a;

    public C2500o0(P p10, AbstractC2552u abstractC2552u) {
        this.f32560a = abstractC2552u;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void a(Object obj, Object obj2) {
        AbstractC2589y0.b(obj, obj2);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final T b() {
        AbstractC2552u abstractC2552u = this.f32560a;
        return abstractC2552u instanceof T ? ((T) abstractC2552u).h() : ((Q) ((T) abstractC2552u).u(5)).d();
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final boolean c(Object obj) {
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void d(Object obj) {
        D0 d02 = ((T) obj).zzc;
        if (d02.f31583e) {
            d02.f31583e = false;
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final boolean e(T t9, T t10) {
        return t9.zzc.equals(t10.zzc);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void f(Object obj, Ac.h hVar, M m) {
        P.r(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final int g(AbstractC2552u abstractC2552u) {
        D0 d02 = ((T) abstractC2552u).zzc;
        int i10 = d02.f31582d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < d02.f31579a; i12++) {
            int i13 = d02.f31580b[i12] >>> 3;
            E e10 = (E) d02.f31581c[i12];
            int c0 = C0111h.c0(8);
            int c02 = C0111h.c0(i13) + C0111h.c0(16);
            int c03 = C0111h.c0(24);
            int s6 = e10.s();
            i11 += c0 + c0 + c02 + AbstractC1704b.r(s6, s6, c03);
        }
        d02.f31582d = i11;
        return i11;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void h(Object obj, C2446i0 c2446i0) {
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final int i(T t9) {
        return t9.zzc.hashCode();
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void j(Object obj, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        T t9 = (T) obj;
        if (t9.zzc == D0.f31578f) {
            t9.zzc = D0.a();
        }
        throw AbstractC0032a.d(obj);
    }
}
