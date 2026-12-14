package s3;

import A.B;
import C2.y;
import E3.s;
import F.S0;
import fe.C3304a;
import java.util.Objects;
import k3.F;
import k3.k;
import k3.n;
import k3.o;
import k3.p;
import k3.r;
import z2.C5387m;
import z2.D;
import z2.E;

/* renamed from: s3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4770a implements n {

    /* renamed from: b, reason: collision with root package name */
    public p f54727b;

    /* renamed from: c, reason: collision with root package name */
    public int f54728c;

    /* renamed from: d, reason: collision with root package name */
    public int f54729d;

    /* renamed from: e, reason: collision with root package name */
    public int f54730e;

    /* renamed from: g, reason: collision with root package name */
    public t3.b f54732g;

    /* renamed from: h, reason: collision with root package name */
    public o f54733h;

    /* renamed from: i, reason: collision with root package name */
    public S0 f54734i;

    /* renamed from: j, reason: collision with root package name */
    public s f54735j;

    /* renamed from: a, reason: collision with root package name */
    public final y f54726a = new y(2);

    /* renamed from: f, reason: collision with root package name */
    public long f54731f = -1;

    @Override // k3.n
    public final void a(long j10, long j11) {
        if (j10 == 0) {
            this.f54728c = 0;
            this.f54735j = null;
        } else if (this.f54728c == 5) {
            s sVar = this.f54735j;
            sVar.getClass();
            sVar.a(j10, j11);
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f54727b = pVar;
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        k kVar = (k) oVar;
        y yVar = this.f54726a;
        yVar.J(2);
        kVar.l(yVar.f2399a, 0, 2, false);
        if (yVar.G() == 65496) {
            while (true) {
                yVar.J(2);
                kVar.l(yVar.f2399a, 0, 2, false);
                int G5 = yVar.G();
                this.f54729d = G5;
                if (G5 == 65498) {
                    break;
                }
                yVar.J(2);
                kVar.b(0, 2, yVar.f2399a);
                int G10 = yVar.G() - 2;
                if (G10 < 0) {
                    break;
                }
                if (this.f54729d != 65505) {
                    kVar.a(G10, false);
                } else {
                    yVar.J(G10);
                    kVar.l(yVar.f2399a, 0, G10, false);
                    if (!Objects.equals(yVar.u(), "http://ns.adobe.com/xap/1.0/") ? false : AbstractC4772c.a(yVar.u())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        String u;
        S0 b7;
        int i10 = this.f54728c;
        y yVar = this.f54726a;
        if (i10 == 0) {
            yVar.J(2);
            oVar.readFully(yVar.f2399a, 0, 2);
            int G5 = yVar.G();
            this.f54729d = G5;
            if (G5 == 65498) {
                if (this.f54731f != -1) {
                    this.f54728c = 4;
                    return 0;
                }
                f();
                return 0;
            }
            if ((G5 < 65488 || G5 > 65497) && G5 != 65281) {
                this.f54728c = 1;
            }
            return 0;
        }
        if (i10 == 1) {
            yVar.J(2);
            oVar.b(0, 2, yVar.f2399a);
            this.f54730e = yVar.G() - 2;
            oVar.z(2);
            this.f54728c = 2;
            return 0;
        }
        if (i10 == 2) {
            if (this.f54729d == 65505) {
                y yVar2 = new y(this.f54730e);
                oVar.readFully(yVar2.f2399a, 0, this.f54730e);
                if (this.f54732g == null && "http://ns.adobe.com/xap/1.0/".equals(yVar2.u()) && (u = yVar2.u()) != null) {
                    long length = oVar.getLength();
                    t3.b bVar = null;
                    if (length != -1 && (b7 = AbstractC4772c.b(u)) != null) {
                        bVar = b7.J(length);
                    }
                    this.f54732g = bVar;
                    if (bVar != null) {
                        this.f54731f = bVar.f55097d;
                    }
                }
            } else {
                oVar.z(this.f54730e);
            }
            this.f54728c = 0;
            return 0;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                if (i10 == 6) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            if (this.f54734i == null || oVar != this.f54733h) {
                this.f54733h = oVar;
                this.f54734i = new S0(oVar, this.f54731f);
            }
            s sVar = this.f54735j;
            sVar.getClass();
            int d7 = sVar.d(this.f54734i, c3304a);
            if (d7 == 1) {
                c3304a.f44676a += this.f54731f;
            }
            return d7;
        }
        long position = oVar.getPosition();
        long j10 = this.f54731f;
        if (position != j10) {
            c3304a.f44676a = j10;
            return 1;
        }
        if (!oVar.l(yVar.f2399a, 0, 1, true)) {
            f();
            return 0;
        }
        oVar.p();
        if (this.f54735j == null) {
            this.f54735j = new s(H3.k.f6149a0, 8);
        }
        S0 s02 = new S0(oVar, this.f54731f);
        this.f54734i = s02;
        if (!this.f54735j.c(s02)) {
            f();
            return 0;
        }
        s sVar2 = this.f54735j;
        long j11 = this.f54731f;
        p pVar = this.f54727b;
        pVar.getClass();
        sVar2.b(new S0(j11, pVar, 7));
        t3.b bVar2 = this.f54732g;
        bVar2.getClass();
        p pVar2 = this.f54727b;
        pVar2.getClass();
        F B10 = pVar2.B(1024, 4);
        C5387m c5387m = new C5387m();
        c5387m.f58926l = E.p("image/jpeg");
        c5387m.f58925k = new D(bVar2);
        B.A(c5387m, B10);
        this.f54728c = 5;
        return 0;
    }

    public final void f() {
        p pVar = this.f54727b;
        pVar.getClass();
        pVar.y();
        this.f54727b.q(new r(-9223372036854775807L));
        this.f54728c = 6;
    }

    @Override // k3.n
    public final void release() {
        s sVar = this.f54735j;
        if (sVar != null) {
            sVar.getClass();
        }
    }
}
