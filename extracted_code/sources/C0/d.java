package C0;

import A0.AbstractC0073q;
import A0.C0064h;
import A0.C0067k;
import A0.C0070n;
import S0.M;
import com.google.android.gms.auth.api.signin.internal.i;
import q1.InterfaceC4633e;
import q1.s;
import q1.t;

/* loaded from: classes3.dex */
public interface d extends InterfaceC4633e {
    static void A(M m, AbstractC0073q abstractC0073q, long j10, long j11, long j12, e eVar, int i10) {
        long j13 = (i10 & 2) != 0 ? 0L : j10;
        long d02 = (i10 & 4) != 0 ? d0(m.f14674a.d(), j13) : j11;
        e eVar2 = (i10 & 32) != 0 ? g.f2206a : eVar;
        b bVar = m.f14674a;
        int i11 = (int) (j13 >> 32);
        int i12 = (int) (j13 & 4294967295L);
        bVar.f2200a.f2198c.p(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (d02 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (d02 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), bVar.b(abstractC0073q, eVar2, 1.0f, null, 3, 1));
    }

    static /* synthetic */ void S(d dVar, long j10, float f6, long j11, e eVar, int i10) {
        if ((i10 & 4) != 0) {
            j11 = dVar.o0();
        }
        long j12 = j11;
        if ((i10 & 16) != 0) {
            eVar = g.f2206a;
        }
        dVar.T(j10, f6, j12, eVar);
    }

    static long d0(long j10, long j11) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    static /* synthetic */ void g0(d dVar, long j10, long j11, float f6, int i10) {
        if ((i10 & 4) != 0) {
            j11 = d0(dVar.d(), 0L);
        }
        long j12 = j11;
        if ((i10 & 8) != 0) {
            f6 = 1.0f;
        }
        dVar.t0(j10, 0L, j12, f6, (i10 & 64) != 0 ? 3 : 0);
    }

    static void w(d dVar, C0064h c0064h, long j10, long j11, float f6, C0070n c0070n, int i10, int i11) {
        dVar.K(c0064h, 0L, j10, (i11 & 16) != 0 ? j10 : j11, (i11 & 32) != 0 ? 1.0f : f6, c0070n, (i11 & 512) != 0 ? 1 : i10);
    }

    static /* synthetic */ void x0(d dVar, C0067k c0067k, AbstractC0073q abstractC0073q, float f6, h hVar, int i10) {
        if ((i10 & 4) != 0) {
            f6 = 1.0f;
        }
        float f10 = f6;
        e eVar = hVar;
        if ((i10 & 8) != 0) {
            eVar = g.f2206a;
        }
        dVar.w0(c0067k, abstractC0073q, f10, eVar, (i10 & 32) != 0 ? 3 : 0);
    }

    void H(long j10, long j11, long j12, long j13, e eVar);

    void K(C0064h c0064h, long j10, long j11, long j12, float f6, C0070n c0070n, int i10);

    void R(long j10, float f6, float f10, long j11, long j12, e eVar);

    void T(long j10, float f6, long j11, e eVar);

    default long d() {
        return j0().G();
    }

    t getLayoutDirection();

    i j0();

    void n(C0067k c0067k, long j10, e eVar);

    default long o0() {
        return s.e(j0().G());
    }

    void p(long j10, long j11, long j12, float f6);

    void t0(long j10, long j11, long j12, float f6, int i10);

    void w0(C0067k c0067k, AbstractC0073q abstractC0073q, float f6, e eVar, int i10);
}
