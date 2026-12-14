package D3;

import C2.y;
import java.io.EOFException;
import k3.AbstractC4011b;
import k3.F;
import k3.m;
import k3.n;
import k3.o;
import k3.p;
import k3.u;
import z2.D;

/* loaded from: classes.dex */
public final class e implements n {

    /* renamed from: a, reason: collision with root package name */
    public final long f3248a;

    /* renamed from: b, reason: collision with root package name */
    public final y f3249b;

    /* renamed from: c, reason: collision with root package name */
    public final Lh.d f3250c;

    /* renamed from: d, reason: collision with root package name */
    public final u f3251d;

    /* renamed from: e, reason: collision with root package name */
    public final Zg.a f3252e;

    /* renamed from: f, reason: collision with root package name */
    public final m f3253f;

    /* renamed from: g, reason: collision with root package name */
    public p f3254g;

    /* renamed from: h, reason: collision with root package name */
    public F f3255h;

    /* renamed from: i, reason: collision with root package name */
    public F f3256i;

    /* renamed from: j, reason: collision with root package name */
    public int f3257j;

    /* renamed from: k, reason: collision with root package name */
    public D f3258k;

    /* renamed from: l, reason: collision with root package name */
    public D f3259l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f3260o;

    /* renamed from: p, reason: collision with root package name */
    public long f3261p;

    /* renamed from: q, reason: collision with root package name */
    public int f3262q;

    /* renamed from: r, reason: collision with root package name */
    public i f3263r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3264s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3265t;
    public long u;

    public e(int i10) {
        this(-9223372036854775807L);
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f3257j = 0;
        this.m = -9223372036854775807L;
        this.n = 0L;
        this.f3262q = 0;
        this.f3261p = -1L;
        this.u = j11;
        i iVar = this.f3263r;
        if (!(iVar instanceof b) || ((b) iVar).h(j11)) {
            return;
        }
        this.f3265t = true;
        this.f3256i = this.f3253f;
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f3254g = pVar;
        F B10 = pVar.B(0, 1);
        this.f3255h = B10;
        this.f3256i = B10;
        this.f3254g.y();
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return h(oVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d5, code lost:
    
        if (((y3.C5305o) r9).f58224a.equals("TLEN") != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (r7 != 1231971951) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a0, code lost:
    
        if (gd.n.f45293a.apply(r10) != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0180  */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r40, fe.C3304a r41) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D3.e.d(k3.o, fe.a):int");
    }

    public final void f() {
        i iVar = this.f3263r;
        if ((iVar instanceof a) && ((a) iVar).e()) {
            long j10 = this.f3261p;
            if (j10 == -1 || j10 == this.f3263r.d()) {
                return;
            }
            this.f3263r = ((a) this.f3263r).h(this.f3261p);
            p pVar = this.f3254g;
            pVar.getClass();
            pVar.q(this.f3263r);
            F f6 = this.f3255h;
            f6.getClass();
            f6.e(this.f3263r.g());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.u() > (r2 - 4)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(k3.o r9) {
        /*
            r8 = this;
            D3.i r0 = r8.f3263r
            r1 = 1
            if (r0 == 0) goto L1b
            long r2 = r0.d()
            r4 = -1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L1b
            long r4 = r9.u()
            r6 = 4
            long r2 = r2 - r6
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1b
            goto L27
        L1b:
            C2.y r0 = r8.f3249b     // Catch: java.io.EOFException -> L27
            byte[] r0 = r0.f2399a     // Catch: java.io.EOFException -> L27
            r2 = 0
            r3 = 4
            boolean r9 = r9.l(r0, r2, r3, r1)     // Catch: java.io.EOFException -> L27
            r9 = r9 ^ r1
            return r9
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: D3.e.g(k3.o):boolean");
    }

    public final boolean h(o oVar, boolean z5) {
        int i10;
        int i11;
        int k10;
        oVar.p();
        if (oVar.getPosition() == 0) {
            D r5 = this.f3252e.r(oVar, null, 131072);
            this.f3258k = r5;
            if (r5 != null) {
                this.f3251d.b(r5);
            }
            i10 = (int) oVar.u();
            if (!z5) {
                oVar.z(i10);
            }
            i11 = 0;
        } else {
            i10 = 0;
            i11 = 0;
        }
        int i12 = i11;
        int i13 = i12;
        while (true) {
            if (!g(oVar)) {
                y yVar = this.f3249b;
                yVar.M(0);
                int m = yVar.m();
                if ((i11 == 0 || ((-128000) & m) == (i11 & (-128000))) && (k10 = AbstractC4011b.k(m)) != -1) {
                    i12++;
                    if (i12 != 1) {
                        if (i12 == 4) {
                            break;
                        }
                    } else {
                        this.f3250c.a(m);
                        i11 = m;
                    }
                    oVar.w(k10 - 4);
                } else {
                    int i14 = i13 + 1;
                    if (i13 == 131072) {
                        if (z5) {
                            return false;
                        }
                        f();
                        throw new EOFException();
                    }
                    if (z5) {
                        oVar.p();
                        oVar.w(i10 + i14);
                    } else {
                        oVar.z(1);
                    }
                    i12 = 0;
                    i13 = i14;
                    i11 = 0;
                }
            } else if (i12 <= 0) {
                f();
                throw new EOFException();
            }
        }
        if (z5) {
            oVar.z(i10 + i13);
        } else {
            oVar.p();
        }
        this.f3257j = i11;
        return true;
    }

    @Override // k3.n
    public final void release() {
    }

    public e(long j10) {
        this.f3248a = j10;
        this.f3249b = new y(10);
        this.f3250c = new Lh.d();
        this.f3251d = new u();
        this.m = -9223372036854775807L;
        this.f3252e = new Zg.a(26);
        m mVar = new m();
        this.f3253f = mVar;
        this.f3256i = mVar;
        this.f3261p = -1L;
    }
}
