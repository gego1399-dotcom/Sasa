package c3;

import java.util.ArrayList;

/* renamed from: c3.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1564h extends p0 {

    /* renamed from: l, reason: collision with root package name */
    public final long f23446l;
    public final boolean m;
    public final ArrayList n;

    /* renamed from: o, reason: collision with root package name */
    public final z2.P f23447o;

    /* renamed from: p, reason: collision with root package name */
    public C1562f f23448p;

    /* renamed from: q, reason: collision with root package name */
    public C1563g f23449q;

    /* renamed from: r, reason: collision with root package name */
    public long f23450r;

    /* renamed from: s, reason: collision with root package name */
    public long f23451s;

    public C1564h(C1561e c1561e) {
        super(c1561e.f23438a);
        this.f23446l = c1561e.f23439b;
        this.m = c1561e.f23440c;
        this.n = new ArrayList();
        this.f23447o = new z2.P();
    }

    @Override // c3.p0
    public final void D(z2.Q q5) {
        if (this.f23449q != null) {
            return;
        }
        G(q5);
    }

    public final void G(z2.Q q5) {
        long j10;
        z2.P p10 = this.f23447o;
        q5.n(0, p10);
        long j11 = p10.f58805p;
        C1562f c1562f = this.f23448p;
        long j12 = this.f23446l;
        ArrayList arrayList = this.n;
        if (c1562f == null || arrayList.isEmpty()) {
            this.f23450r = j11;
            this.f23451s = j12 != Long.MIN_VALUE ? j11 + j12 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C1560d c1560d = (C1560d) arrayList.get(i10);
                long j13 = this.f23450r;
                long j14 = this.f23451s;
                c1560d.f23405f = j13;
                c1560d.f23406g = j14;
            }
            j10 = 0;
        } else {
            j10 = this.f23450r - j11;
            j12 = j12 == Long.MIN_VALUE ? Long.MIN_VALUE : this.f23451s - j11;
        }
        try {
            C1562f c1562f2 = new C1562f(q5, j10, j12);
            this.f23448p = c1562f2;
            n(c1562f2);
        } catch (C1563g e10) {
            this.f23449q = e10;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((C1560d) arrayList.get(i11)).f23407h = this.f23449q;
            }
        }
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        C1560d c1560d = new C1560d(this.f23505k.b(c1550c, bVar, j10), this.m, this.f23450r, this.f23451s);
        this.n.add(c1560d);
        return c1560d;
    }

    @Override // c3.AbstractC1568l, c3.AbstractC1557a
    public final void k() {
        C1563g c1563g = this.f23449q;
        if (c1563g != null) {
            throw c1563g;
        }
        super.k();
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        ArrayList arrayList = this.n;
        P4.y.x(arrayList.remove(interfaceC1548A));
        this.f23505k.q(((C1560d) interfaceC1548A).f23400a);
        if (arrayList.isEmpty()) {
            C1562f c1562f = this.f23448p;
            c1562f.getClass();
            G(c1562f.f23506b);
        }
    }

    @Override // c3.AbstractC1568l, c3.AbstractC1557a
    public final void s() {
        super.s();
        this.f23449q = null;
        this.f23448p = null;
    }
}
