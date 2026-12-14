package r3;

import A.B;
import C2.y;
import E3.s;
import F.S0;
import fe.C3304a;
import k3.F;
import k3.k;
import k3.n;
import k3.o;
import k3.p;
import k3.r;
import z2.C5387m;
import z2.D;
import z2.E;

/* renamed from: r3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4692a implements n {

    /* renamed from: b, reason: collision with root package name */
    public p f54519b;

    /* renamed from: c, reason: collision with root package name */
    public o f54520c;

    /* renamed from: d, reason: collision with root package name */
    public S0 f54521d;

    /* renamed from: e, reason: collision with root package name */
    public s f54522e;

    /* renamed from: g, reason: collision with root package name */
    public int f54524g;

    /* renamed from: h, reason: collision with root package name */
    public long f54525h;

    /* renamed from: i, reason: collision with root package name */
    public int f54526i;

    /* renamed from: a, reason: collision with root package name */
    public final y f54518a = new y(16);

    /* renamed from: j, reason: collision with root package name */
    public long f54527j = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f54523f = 0;

    @Override // k3.n
    public final void a(long j10, long j11) {
        if (j10 != 0) {
            if (this.f54523f == 3) {
                s sVar = this.f54522e;
                sVar.getClass();
                sVar.a(j10, j11);
                return;
            }
            return;
        }
        this.f54523f = 0;
        this.f54526i = 0;
        this.f54527j = -1L;
        if (this.f54522e != null) {
            this.f54522e = null;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f54519b = pVar;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return AbstractC4694c.n((k) oVar, true);
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        while (true) {
            int i10 = this.f54523f;
            if (i10 == 0) {
                int i11 = this.f54526i;
                y yVar = this.f54518a;
                if (i11 == 0) {
                    if (!oVar.r(yVar.f2399a, 0, 8, true)) {
                        p pVar = this.f54519b;
                        pVar.getClass();
                        pVar.y();
                        this.f54519b.q(new r(-9223372036854775807L));
                        this.f54523f = 4;
                        return -1;
                    }
                    this.f54526i = 8;
                    yVar.M(0);
                    this.f54525h = yVar.B();
                    this.f54524g = yVar.m();
                }
                if (this.f54525h == 1) {
                    oVar.readFully(yVar.f2399a, 8, 8);
                    this.f54526i += 8;
                    this.f54525h = yVar.F();
                }
                if (this.f54524g == 1836086884) {
                    long position = oVar.getPosition();
                    this.f54527j = position;
                    long j10 = this.f54526i;
                    t3.b bVar = new t3.b(0L, position - j10, -9223372036854775807L, position, this.f54525h - j10);
                    p pVar2 = this.f54519b;
                    pVar2.getClass();
                    F B10 = pVar2.B(1024, 4);
                    C5387m c5387m = new C5387m();
                    c5387m.f58926l = E.p("image/heic");
                    c5387m.f58925k = new D(bVar);
                    B.A(c5387m, B10);
                    this.f54523f = 2;
                } else {
                    this.f54523f = 1;
                }
            } else if (i10 == 1) {
                oVar.z((int) (this.f54525h - this.f54526i));
                this.f54526i = 0;
                this.f54523f = 0;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            return -1;
                        }
                        throw new IllegalStateException();
                    }
                    if (this.f54521d == null || oVar != this.f54520c) {
                        this.f54520c = oVar;
                        this.f54521d = new S0(oVar, this.f54527j);
                    }
                    s sVar = this.f54522e;
                    sVar.getClass();
                    int d7 = sVar.d(this.f54521d, c3304a);
                    if (d7 == 1) {
                        c3304a.f44676a += this.f54527j;
                    }
                    return d7;
                }
                if (this.f54522e == null) {
                    this.f54522e = new s(H3.k.f6149a0, 8);
                }
                S0 s02 = new S0(oVar, this.f54527j);
                this.f54521d = s02;
                if (this.f54522e.c(s02)) {
                    s sVar2 = this.f54522e;
                    long j11 = this.f54527j;
                    p pVar3 = this.f54519b;
                    pVar3.getClass();
                    sVar2.b(new S0(j11, pVar3, 7));
                    this.f54523f = 3;
                } else {
                    p pVar4 = this.f54519b;
                    pVar4.getClass();
                    pVar4.y();
                    this.f54519b.q(new r(-9223372036854775807L));
                    this.f54523f = 4;
                }
            }
        }
    }

    @Override // k3.n
    public final void release() {
        s sVar = this.f54522e;
        if (sVar != null) {
            sVar.getClass();
            this.f54522e = null;
        }
    }
}
