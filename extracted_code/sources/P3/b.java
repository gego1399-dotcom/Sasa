package p3;

import A.B;
import C2.P;
import C2.y;
import R3.x;
import dc.C2912h0;
import fe.C3304a;
import k3.AbstractC4011b;
import k3.F;
import k3.k;
import k3.n;
import k3.o;
import k3.p;
import k3.r;
import k3.s;
import z2.C5387m;
import z2.D;
import z2.E;

/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: e, reason: collision with root package name */
    public p f53816e;

    /* renamed from: f, reason: collision with root package name */
    public F f53817f;

    /* renamed from: h, reason: collision with root package name */
    public D f53819h;

    /* renamed from: i, reason: collision with root package name */
    public s f53820i;

    /* renamed from: j, reason: collision with root package name */
    public int f53821j;

    /* renamed from: k, reason: collision with root package name */
    public int f53822k;

    /* renamed from: l, reason: collision with root package name */
    public x f53823l;
    public int m;
    public long n;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f53812a = new byte[42];

    /* renamed from: b, reason: collision with root package name */
    public final y f53813b = new y(0, new byte[32768]);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f53814c = false;

    /* renamed from: d, reason: collision with root package name */
    public final C3304a f53815d = new C3304a();

    /* renamed from: g, reason: collision with root package name */
    public int f53818g = 0;

    @Override // k3.n
    public final void a(long j10, long j11) {
        if (j10 == 0) {
            this.f53818g = 0;
        } else {
            x xVar = this.f53823l;
            if (xVar != null) {
                xVar.f(j11);
            }
        }
        this.n = j11 != 0 ? -1L : 0L;
        this.m = 0;
        this.f53813b.J(0);
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f53816e = pVar;
        this.f53817f = pVar.B(0, 1);
        pVar.y();
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        AbstractC4011b.N(oVar, false);
        return AbstractC4011b.b((k) oVar);
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        k3.y rVar;
        boolean z5;
        long j10;
        boolean z6;
        int i10 = this.f53818g;
        if (i10 == 0) {
            this.f53819h = AbstractC4011b.P(oVar, !this.f53814c);
            this.f53818g = 1;
            return 0;
        }
        byte[] bArr = this.f53812a;
        if (i10 == 1) {
            oVar.b(0, bArr.length, bArr);
            oVar.p();
            this.f53818g = 2;
            return 0;
        }
        if (i10 == 2) {
            AbstractC4011b.S(oVar);
            this.f53818g = 3;
            return 0;
        }
        if (i10 == 3) {
            io.flutter.plugin.platform.y yVar = new io.flutter.plugin.platform.y(16, this.f53820i);
            boolean z10 = false;
            while (!z10) {
                z10 = AbstractC4011b.Q(oVar, yVar);
                s sVar = (s) yVar.f47495b;
                String str = P.f2293a;
                this.f53820i = sVar;
            }
            this.f53820i.getClass();
            this.f53821j = Math.max(this.f53820i.f50492c, 6);
            androidx.media3.common.b c2 = this.f53820i.c(bArr, this.f53819h);
            F f6 = this.f53817f;
            C5387m a2 = c2.a();
            a2.f58926l = E.p("audio/flac");
            B.A(a2, f6);
            this.f53817f.e(this.f53820i.b());
            this.f53818g = 4;
            return 0;
        }
        if (i10 == 4) {
            this.f53822k = AbstractC4011b.l(oVar);
            p pVar = this.f53816e;
            String str2 = P.f2293a;
            long position = oVar.getPosition();
            long length = oVar.getLength();
            this.f53820i.getClass();
            s sVar2 = this.f53820i;
            C2912h0 c2912h0 = sVar2.f50500k;
            if (c2912h0 != null && ((long[]) c2912h0.f42119b).length > 0) {
                rVar = new r(sVar2, position, 0);
            } else if (length == -1 || sVar2.f50499j <= 0) {
                rVar = new r(sVar2.b());
            } else {
                x xVar = new x(sVar2, this.f53822k, position, length);
                this.f53823l = xVar;
                rVar = xVar.b();
            }
            pVar.q(rVar);
            this.f53818g = 5;
            return 0;
        }
        if (i10 != 5) {
            throw new IllegalStateException();
        }
        this.f53817f.getClass();
        this.f53820i.getClass();
        x xVar2 = this.f53823l;
        if (xVar2 != null && xVar2.d()) {
            return this.f53823l.c(oVar, c3304a);
        }
        if (this.n == -1) {
            this.n = AbstractC4011b.j(oVar, this.f53820i);
            return 0;
        }
        y yVar2 = this.f53813b;
        int i11 = yVar2.f2401c;
        if (i11 < 32768) {
            int read = oVar.read(yVar2.f2399a, i11, 32768 - i11);
            z5 = read == -1;
            if (!z5) {
                yVar2.L(i11 + read);
            } else if (yVar2.a() == 0) {
                long j11 = this.n * 1000000;
                s sVar3 = this.f53820i;
                String str3 = P.f2293a;
                this.f53817f.d(j11 / sVar3.f50494e, 1, this.m, 0, null);
                return -1;
            }
        } else {
            z5 = false;
        }
        int i12 = yVar2.f2400b;
        int i13 = this.m;
        int i14 = this.f53821j;
        if (i13 < i14) {
            yVar2.N(Math.min(i14 - i13, yVar2.a()));
        }
        this.f53820i.getClass();
        int i15 = yVar2.f2400b;
        while (true) {
            int i16 = yVar2.f2401c - 16;
            C3304a c3304a2 = this.f53815d;
            if (i15 <= i16) {
                yVar2.M(i15);
                if (AbstractC4011b.c(yVar2, this.f53820i, this.f53822k, c3304a2)) {
                    yVar2.M(i15);
                    j10 = c3304a2.f44676a;
                    break;
                }
                i15++;
            } else {
                if (z5) {
                    while (true) {
                        int i17 = yVar2.f2401c;
                        if (i15 > i17 - this.f53821j) {
                            yVar2.M(i17);
                            break;
                        }
                        yVar2.M(i15);
                        try {
                            z6 = AbstractC4011b.c(yVar2, this.f53820i, this.f53822k, c3304a2);
                        } catch (IndexOutOfBoundsException unused) {
                            z6 = false;
                        }
                        if (yVar2.f2400b > yVar2.f2401c) {
                            z6 = false;
                        }
                        if (z6) {
                            yVar2.M(i15);
                            j10 = c3304a2.f44676a;
                            break;
                        }
                        i15++;
                    }
                } else {
                    yVar2.M(i15);
                }
                j10 = -1;
            }
        }
        int i18 = yVar2.f2400b - i12;
        yVar2.M(i12);
        this.f53817f.c(i18, yVar2);
        int i19 = this.m + i18;
        this.m = i19;
        if (j10 != -1) {
            long j12 = this.n * 1000000;
            s sVar4 = this.f53820i;
            String str4 = P.f2293a;
            this.f53817f.d(j12 / sVar4.f50494e, 1, i19, 0, null);
            this.m = 0;
            this.n = j10;
        }
        int length2 = yVar2.f2399a.length - yVar2.f2401c;
        if (yVar2.a() < 16 && length2 < 16) {
            int a10 = yVar2.a();
            byte[] bArr2 = yVar2.f2399a;
            System.arraycopy(bArr2, yVar2.f2400b, bArr2, 0, a10);
            yVar2.M(0);
            yVar2.L(a10);
        }
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
