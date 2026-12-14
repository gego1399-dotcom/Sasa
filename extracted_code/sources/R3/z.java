package R3;

import C2.M;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final h f13738a;

    /* renamed from: b, reason: collision with root package name */
    public final M f13739b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.x f13740c = new C2.x(64, new byte[64]);

    /* renamed from: d, reason: collision with root package name */
    public boolean f13741d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13742e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13743f;

    /* renamed from: g, reason: collision with root package name */
    public long f13744g;

    public z(h hVar, M m) {
        this.f13738a = hVar;
        this.f13739b = m;
    }

    public final void a(C2.y yVar) {
        C2.x xVar = this.f13740c;
        yVar.k(0, 3, (byte[]) xVar.f2391b);
        xVar.q(0);
        xVar.t(8);
        this.f13741d = xVar.h();
        this.f13742e = xVar.h();
        xVar.t(6);
        yVar.k(0, xVar.i(8), (byte[]) xVar.f2391b);
        xVar.q(0);
        this.f13744g = 0L;
        if (this.f13741d) {
            xVar.t(4);
            xVar.t(1);
            xVar.t(1);
            long i10 = (xVar.i(3) << 30) | (xVar.i(15) << 15) | xVar.i(15);
            xVar.t(1);
            boolean z5 = this.f13743f;
            M m = this.f13739b;
            if (!z5 && this.f13742e) {
                xVar.t(4);
                xVar.t(1);
                xVar.t(1);
                xVar.t(1);
                m.b((xVar.i(3) << 30) | (xVar.i(15) << 15) | xVar.i(15));
                this.f13743f = true;
            }
            this.f13744g = m.b(i10);
        }
        long j10 = this.f13744g;
        h hVar = this.f13738a;
        hVar.f(4, j10);
        hVar.a(yVar);
        hVar.d(false);
    }

    public final void b() {
        this.f13743f = false;
        this.f13738a.c();
    }
}
