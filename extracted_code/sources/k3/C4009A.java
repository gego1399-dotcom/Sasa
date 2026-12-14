package k3;

import fe.C3304a;
import z2.C5387m;

/* renamed from: k3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4009A implements n {

    /* renamed from: a, reason: collision with root package name */
    public final int f50384a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50385b;

    /* renamed from: c, reason: collision with root package name */
    public final String f50386c;

    /* renamed from: d, reason: collision with root package name */
    public int f50387d;

    /* renamed from: e, reason: collision with root package name */
    public int f50388e;

    /* renamed from: f, reason: collision with root package name */
    public p f50389f;

    /* renamed from: g, reason: collision with root package name */
    public F f50390g;

    public C4009A(int i10, int i11, String str) {
        this.f50384a = i10;
        this.f50385b = i11;
        this.f50386c = str;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        if (j10 == 0 || this.f50388e == 1) {
            this.f50388e = 1;
            this.f50387d = 0;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f50389f = pVar;
        F B10 = pVar.B(1024, 4);
        this.f50390g = B10;
        C5387m c5387m = new C5387m();
        String str = this.f50386c;
        c5387m.f58926l = z2.E.p(str);
        c5387m.m = z2.E.p(str);
        A.B.A(c5387m, B10);
        this.f50389f.y();
        this.f50389f.q(new B());
        this.f50388e = 1;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        int i10 = this.f50385b;
        int i11 = this.f50384a;
        P4.y.x((i11 == -1 || i10 == -1) ? false : true);
        C2.y yVar = new C2.y(i10);
        ((k) oVar).l(yVar.f2399a, 0, i10, false);
        return yVar.G() == i11;
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        int i10 = this.f50388e;
        if (i10 != 1) {
            if (i10 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        F f6 = this.f50390g;
        f6.getClass();
        int a2 = f6.a(oVar, 1024, true);
        if (a2 != -1) {
            this.f50387d += a2;
            return 0;
        }
        this.f50388e = 2;
        this.f50390g.d(0L, 1, this.f50387d, 0, null);
        this.f50387d = 0;
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
