package A;

import B.AbstractC0130d;
import B.C0128c;
import B.InterfaceC0148m;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.coroutines.Continuation;
import q1.AbstractC4632d;

/* loaded from: classes3.dex */
public final class q0 extends k0 {

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0148m f192o;

    /* renamed from: r, reason: collision with root package name */
    public boolean f195r;

    /* renamed from: p, reason: collision with root package name */
    public long f193p = androidx.compose.animation.c.f20661a;

    /* renamed from: q, reason: collision with root package name */
    public long f194q = AbstractC4632d.b(0, 0, 15);

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC3475b0 f196s = androidx.compose.runtime.d.j(null);

    public q0(InterfaceC0148m interfaceC0148m) {
        this.f192o = interfaceC0148m;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        this.f193p = androidx.compose.animation.c.f20661a;
        this.f195r = false;
    }

    @Override // t0.AbstractC4836q
    public final void E0() {
        ((H0) this.f196s).setValue(null);
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        Q0.b0 L10;
        char c2;
        long j11;
        n0 n0Var;
        long d7;
        n0 n0Var2;
        if (o3.B()) {
            this.f194q = j10;
            this.f195r = true;
            L10 = l10.L(j10);
        } else {
            L10 = l10.L(this.f195r ? this.f194q : j10);
        }
        Q0.b0 b0Var = L10;
        long j12 = (b0Var.f12598b & 4294967295L) | (b0Var.f12597a << 32);
        if (o3.B()) {
            this.f193p = j12;
            c2 = ' ';
            d7 = j12;
            j11 = d7;
        } else {
            long j13 = !q1.r.a(this.f193p, androidx.compose.animation.c.f20661a) ? this.f193p : j12;
            InterfaceC3475b0 interfaceC3475b0 = this.f196s;
            n0 n0Var3 = (n0) ((H0) interfaceC3475b0).getValue();
            if (n0Var3 != null) {
                C0128c c0128c = n0Var3.f167a;
                c2 = ' ';
                j11 = j12;
                boolean z5 = (q1.r.a(j13, ((q1.r) c0128c.d()).f54258a) || ((Boolean) ((H0) c0128c.f1135d).getValue()).booleanValue()) ? false : true;
                if (!q1.r.a(j13, ((q1.r) ((H0) c0128c.f1136e).getValue()).f54258a) || z5) {
                    n0Var3.f168b = ((q1.r) c0128c.d()).f54258a;
                    n0Var2 = n0Var3;
                    dl.J.x(y0(), null, null, new o0(n0Var2, j13, this, (Continuation) null), 3);
                } else {
                    n0Var2 = n0Var3;
                }
                n0Var = n0Var2;
            } else {
                c2 = ' ';
                j11 = j12;
                long j14 = 1;
                n0Var = new n0(new C0128c(new q1.r(j13), AbstractC0130d.f1160q, new q1.r((j14 << 32) | (j14 & 4294967295L)), 8), j13);
            }
            ((H0) interfaceC3475b0).setValue(n0Var);
            d7 = AbstractC4632d.d(j10, ((q1.r) n0Var.f167a.d()).f54258a);
        }
        int i10 = (int) (d7 >> c2);
        int i11 = (int) (d7 & 4294967295L);
        return o3.Q(i10, i11, kotlin.collections.t.f50853a, new p0(this, j11, i10, i11, o3, b0Var));
    }
}
