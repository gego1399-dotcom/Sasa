package F3;

import C2.P;
import C2.y;
import E6.v;
import fe.C3304a;
import java.util.Arrays;
import k3.F;
import k3.o;
import k3.p;

/* loaded from: classes3.dex */
public abstract class j {

    /* renamed from: b, reason: collision with root package name */
    public F f4926b;

    /* renamed from: c, reason: collision with root package name */
    public p f4927c;

    /* renamed from: d, reason: collision with root package name */
    public h f4928d;

    /* renamed from: e, reason: collision with root package name */
    public long f4929e;

    /* renamed from: f, reason: collision with root package name */
    public long f4930f;

    /* renamed from: g, reason: collision with root package name */
    public long f4931g;

    /* renamed from: h, reason: collision with root package name */
    public int f4932h;

    /* renamed from: i, reason: collision with root package name */
    public int f4933i;

    /* renamed from: k, reason: collision with root package name */
    public long f4935k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4936l;
    public boolean m;

    /* renamed from: a, reason: collision with root package name */
    public final f f4925a = new f();

    /* renamed from: j, reason: collision with root package name */
    public Y.i f4934j = new Y.i();

    public final void a(p pVar, F f6) {
        this.f4927c = pVar;
        this.f4926b = f6;
        f(true);
    }

    public void b(long j10) {
        this.f4931g = j10;
    }

    public abstract long c(y yVar);

    public final int d(o oVar, C3304a c3304a) {
        this.f4926b.getClass();
        String str = P.f2293a;
        int i10 = this.f4932h;
        f fVar = this.f4925a;
        if (i10 != 0) {
            if (i10 == 1) {
                oVar.z((int) this.f4930f);
                this.f4932h = 2;
                return 0;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return -1;
                }
                throw new IllegalStateException();
            }
            long f6 = this.f4928d.f(oVar);
            if (f6 >= 0) {
                c3304a.f44676a = f6;
                return 1;
            }
            if (f6 < -1) {
                b(-(f6 + 2));
            }
            if (!this.f4936l) {
                k3.y m = this.f4928d.m();
                m.getClass();
                this.f4927c.q(m);
                this.f4926b.e(m.g());
                this.f4936l = true;
            }
            if (this.f4935k <= 0 && !fVar.b(oVar)) {
                this.f4932h = 3;
                return -1;
            }
            this.f4935k = 0L;
            y yVar = fVar.f4912b;
            long c2 = c(yVar);
            if (c2 >= 0) {
                long j10 = this.f4931g;
                if (j10 + c2 >= this.f4929e) {
                    this.f4926b.c(yVar.f2401c, yVar);
                    this.f4926b.d((j10 * 1000000) / this.f4933i, 1, yVar.f2401c, 0, null);
                    this.f4929e = -1L;
                }
            }
            this.f4931g += c2;
            return 0;
        }
        while (true) {
            boolean b7 = fVar.b(oVar);
            y yVar2 = fVar.f4912b;
            if (!b7) {
                this.f4932h = 3;
                return -1;
            }
            long position = oVar.getPosition();
            long j11 = this.f4930f;
            this.f4935k = position - j11;
            if (!e(yVar2, j11, this.f4934j)) {
                androidx.media3.common.b bVar = (androidx.media3.common.b) this.f4934j.f18534a;
                this.f4933i = bVar.f21787G;
                if (!this.m) {
                    this.f4926b.b(bVar);
                    this.m = true;
                }
                c cVar = (c) this.f4934j.f18535b;
                if (cVar != null) {
                    this.f4928d = cVar;
                } else if (oVar.getLength() == -1) {
                    this.f4928d = new v(4);
                } else {
                    g gVar = fVar.f4911a;
                    this.f4928d = new b(this, this.f4930f, oVar.getLength(), gVar.f4919d + gVar.f4920e, gVar.f4917b, (4 & gVar.f4916a) != 0);
                }
                this.f4932h = 2;
                byte[] bArr = yVar2.f2399a;
                if (bArr.length == 65025) {
                    return 0;
                }
                yVar2.K(yVar2.f2401c, Arrays.copyOf(bArr, Math.max(65025, yVar2.f2401c)));
                return 0;
            }
            this.f4930f = oVar.getPosition();
        }
    }

    public abstract boolean e(y yVar, long j10, Y.i iVar);

    public void f(boolean z5) {
        if (z5) {
            this.f4934j = new Y.i();
            this.f4930f = 0L;
            this.f4932h = 0;
        } else {
            this.f4932h = 1;
        }
        this.f4929e = -1L;
        this.f4931g = 0L;
    }

    public final void g(long j10, long j11) {
        f fVar = this.f4925a;
        g gVar = fVar.f4911a;
        gVar.f4916a = 0;
        gVar.f4917b = 0L;
        gVar.f4918c = 0;
        gVar.f4919d = 0;
        gVar.f4920e = 0;
        fVar.f4912b.J(0);
        fVar.f4913c = -1;
        fVar.f4915e = false;
        if (j10 == 0) {
            f(!this.f4936l);
            return;
        }
        if (this.f4932h != 0) {
            long j12 = (this.f4933i * j11) / 1000000;
            this.f4929e = j12;
            h hVar = this.f4928d;
            String str = P.f2293a;
            hVar.p(j12);
            this.f4932h = 2;
        }
    }
}
