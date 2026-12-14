package com.google.android.gms.internal.measurement;

import A.AbstractC0032a;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;

/* loaded from: classes3.dex */
public final class M0 implements T0 {

    /* renamed from: a, reason: collision with root package name */
    public final M f29816a;

    /* renamed from: b, reason: collision with root package name */
    public final C2215k0 f29817b;

    public M0(C2215k0 c2215k0, M m) {
        C2215k0 c2215k02 = AbstractC2165f0.f30199a;
        this.f29817b = c2215k0;
        this.f29816a = m;
    }

    public static M0 k(C2215k0 c2215k0, M m) {
        C2215k0 c2215k02 = AbstractC2165f0.f30199a;
        return new M0(c2215k0, m);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void a(Object obj, Object obj2) {
        U0.b(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final AbstractC2245n0 b() {
        M m = this.f29816a;
        return m instanceof AbstractC2245n0 ? ((AbstractC2245n0) m).g() : ((AbstractC2225l0) ((AbstractC2245n0) m).r(5)).e();
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final boolean c(Object obj) {
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void d(Object obj) {
        this.f29817b.getClass();
        Z0 z02 = ((AbstractC2245n0) obj).zzc;
        if (z02.f30113e) {
            z02.f30113e = false;
        }
        C2215k0 c2215k0 = AbstractC2165f0.f30199a;
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void e(Object obj, C2.x xVar, C2155e0 c2155e0) {
        this.f29817b.getClass();
        C2215k0.e(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void f(Object obj, byte[] bArr, int i10, int i11, P p10) {
        AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) obj;
        if (abstractC2245n0.zzc == Z0.f30108f) {
            abstractC2245n0.zzc = Z0.a();
        }
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void g(Object obj, V2 v22) {
        throw AbstractC0032a.d(obj);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final int h(AbstractC2245n0 abstractC2245n0) {
        return abstractC2245n0.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final int i(M m) {
        Z0 z02 = ((AbstractC2245n0) m).zzc;
        int i10 = z02.f30112d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < z02.f30109a; i12++) {
            int i13 = z02.f30110b[i12] >>> 3;
            V v10 = (V) z02.f30111c[i12];
            int n02 = AbstractC2135c0.n0(8);
            int n03 = AbstractC2135c0.n0(i13) + AbstractC2135c0.n0(16);
            int n04 = AbstractC2135c0.n0(24);
            int n = v10.n();
            i11 += n02 + n02 + n03 + AbstractC1704b.c(n, n, n04);
        }
        z02.f30112d = i11;
        return i11;
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final boolean j(AbstractC2245n0 abstractC2245n0, AbstractC2245n0 abstractC2245n02) {
        return abstractC2245n0.zzc.equals(abstractC2245n02.zzc);
    }
}
