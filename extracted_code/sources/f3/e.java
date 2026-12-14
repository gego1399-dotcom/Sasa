package F3;

import C2.y;
import fe.C3304a;
import k3.n;
import k3.o;
import k3.p;
import z2.F;

/* loaded from: classes.dex */
public final class e implements n {

    /* renamed from: a, reason: collision with root package name */
    public p f4908a;

    /* renamed from: b, reason: collision with root package name */
    public j f4909b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4910c;

    @Override // k3.n
    public final void a(long j10, long j11) {
        j jVar = this.f4909b;
        if (jVar != null) {
            jVar.g(j10, j11);
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f4908a = pVar;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        try {
            return f(oVar);
        } catch (F unused) {
            return false;
        }
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        this.f4908a.getClass();
        if (this.f4909b == null) {
            if (!f(oVar)) {
                throw F.a(null, "Failed to determine bitstream type");
            }
            oVar.p();
        }
        if (!this.f4910c) {
            k3.F B10 = this.f4908a.B(0, 1);
            this.f4908a.y();
            this.f4909b.a(this.f4908a, B10);
            this.f4910c = true;
        }
        return this.f4909b.d(oVar, c3304a);
    }

    public final boolean f(o oVar) {
        g gVar = new g();
        if (gVar.a(oVar, true) && (gVar.f4916a & 2) == 2) {
            int min = Math.min(gVar.f4920e, 8);
            y yVar = new y(min);
            oVar.b(0, min, yVar.f2399a);
            yVar.M(0);
            if (d.h(yVar)) {
                this.f4909b = new d();
                return true;
            }
            yVar.M(0);
            if (k.h(yVar)) {
                this.f4909b = new k();
                return true;
            }
            yVar.M(0);
            if (i.i(yVar)) {
                this.f4909b = new i();
                return true;
            }
        }
        return false;
    }

    @Override // k3.n
    public final void release() {
    }
}
