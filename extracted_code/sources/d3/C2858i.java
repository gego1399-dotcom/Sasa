package d3;

import C2.P;
import F2.D;
import Fi.N;
import I2.W;
import P4.y;
import V2.r;
import c3.C1575t;
import c3.d0;
import c3.e0;
import c3.f0;
import c3.g0;
import g3.p;
import h3.ExecutorC3544a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z2.E;

/* renamed from: d3.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2858i implements e0, g0, g3.i, g3.m {

    /* renamed from: a, reason: collision with root package name */
    public final int f41778a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f41779b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.b[] f41780c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f41781d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC2859j f41782e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f41783f;

    /* renamed from: g, reason: collision with root package name */
    public final O2.e f41784g;

    /* renamed from: h, reason: collision with root package name */
    public final x5.f f41785h;

    /* renamed from: i, reason: collision with root package name */
    public final p f41786i;

    /* renamed from: j, reason: collision with root package name */
    public final Dc.c f41787j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f41788k;

    /* renamed from: l, reason: collision with root package name */
    public final List f41789l;
    public final d0 m;
    public final d0[] n;

    /* renamed from: o, reason: collision with root package name */
    public final r f41790o;

    /* renamed from: p, reason: collision with root package name */
    public AbstractC2855f f41791p;

    /* renamed from: q, reason: collision with root package name */
    public androidx.media3.common.b f41792q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC2857h f41793r;

    /* renamed from: s, reason: collision with root package name */
    public long f41794s;

    /* renamed from: t, reason: collision with root package name */
    public long f41795t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public AbstractC2850a f41796v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f41797w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f41798x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f41799y;

    public C2858i(int i10, int[] iArr, androidx.media3.common.b[] bVarArr, InterfaceC2859j interfaceC2859j, f0 f0Var, g3.b bVar, long j10, O2.i iVar, O2.e eVar, x5.f fVar, O2.e eVar2, boolean z5, ExecutorC3544a executorC3544a) {
        this.f41778a = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f41779b = iArr;
        this.f41780c = bVarArr == null ? new androidx.media3.common.b[0] : bVarArr;
        this.f41782e = interfaceC2859j;
        this.f41783f = f0Var;
        this.f41784g = eVar2;
        this.f41785h = fVar;
        this.f41797w = z5;
        this.f41786i = executorC3544a != null ? new p(executorC3544a) : new p("ChunkSampleStream");
        this.f41787j = new Dc.c(12, false);
        ArrayList arrayList = new ArrayList();
        this.f41788k = arrayList;
        this.f41789l = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.n = new d0[length];
        this.f41781d = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        d0[] d0VarArr = new d0[i12];
        iVar.getClass();
        d0 d0Var = new d0(bVar, iVar, eVar);
        this.m = d0Var;
        iArr2[0] = i10;
        d0VarArr[0] = d0Var;
        while (i11 < length) {
            d0 d0Var2 = new d0(bVar, null, null);
            this.n[i11] = d0Var2;
            int i13 = i11 + 1;
            d0VarArr[i13] = d0Var2;
            iArr2[i13] = this.f41779b[i11];
            i11 = i13;
        }
        this.f41790o = new r(28, iArr2, d0VarArr);
        this.f41794s = j10;
        this.f41795t = j10;
    }

    public final int A(int i10, int i11) {
        ArrayList arrayList;
        do {
            i11++;
            arrayList = this.f41788k;
            if (i11 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((AbstractC2850a) arrayList.get(i11)).d(0) <= i10);
        return i11 - 1;
    }

    public final void B(L2.c cVar) {
        this.f41793r = cVar;
        d0 d0Var = this.m;
        d0Var.k();
        N n = d0Var.f23422h;
        if (n != null) {
            n.y(d0Var.f23419e);
            d0Var.f23422h = null;
            d0Var.f23421g = null;
        }
        for (d0 d0Var2 : this.n) {
            d0Var2.k();
            N n3 = d0Var2.f23422h;
            if (n3 != null) {
                n3.y(d0Var2.f23419e);
                d0Var2.f23422h = null;
                d0Var2.f23421g = null;
            }
        }
        this.f41786i.e(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0036, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(long r11) {
        /*
            r10 = this;
            r10.f41795t = r11
            r0 = 0
            r10.f41797w = r0
            boolean r1 = r10.y()
            if (r1 == 0) goto Le
            r10.f41794s = r11
            return
        Le:
            r1 = r0
        Lf:
            java.util.ArrayList r2 = r10.f41788k
            int r3 = r2.size()
            r4 = 0
            if (r1 >= r3) goto L36
            java.lang.Object r3 = r2.get(r1)
            d3.a r3 = (d3.AbstractC2850a) r3
            long r5 = r3.f41770g
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 != 0) goto L30
            long r6 = r3.f41740k
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L30
            goto L37
        L30:
            if (r5 <= 0) goto L33
            goto L36
        L33:
            int r1 = r1 + 1
            goto Lf
        L36:
            r3 = r4
        L37:
            c3.d0 r1 = r10.m
            r5 = 1
            if (r3 == 0) goto L45
            int r3 = r3.d(r0)
            boolean r3 = r1.F(r3)
            goto L5b
        L45:
            long r6 = r10.d()
            r8 = -9223372036854775808
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 == 0) goto L56
            int r3 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r3 >= 0) goto L54
            goto L56
        L54:
            r3 = r0
            goto L57
        L56:
            r3 = r5
        L57:
            boolean r3 = r1.G(r11, r3)
        L5b:
            c3.d0[] r6 = r10.n
            if (r3 == 0) goto L74
            int r1 = r1.t()
            int r1 = r10.A(r1, r0)
            r10.u = r1
            int r1 = r6.length
        L6a:
            if (r0 >= r1) goto La8
            r2 = r6[r0]
            r2.G(r11, r5)
            int r0 = r0 + 1
            goto L6a
        L74:
            r10.f41794s = r11
            r10.f41799y = r0
            r2.clear()
            r10.u = r0
            g3.p r11 = r10.f41786i
            boolean r12 = r11.d()
            if (r12 == 0) goto L97
            r1.k()
            int r12 = r6.length
        L89:
            if (r0 >= r12) goto L93
            r1 = r6[r0]
            r1.k()
            int r0 = r0 + 1
            goto L89
        L93:
            r11.b()
            return
        L97:
            r11.f45188c = r4
            r1.E(r0)
            int r11 = r6.length
            r12 = r0
        L9e:
            if (r12 >= r11) goto La8
            r1 = r6[r12]
            r1.E(r0)
            int r12 = r12 + 1
            goto L9e
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.C2858i.C(long):void");
    }

    @Override // c3.e0
    public final void a() {
        p pVar = this.f41786i;
        pVar.a();
        this.m.z();
        if (pVar.d()) {
            return;
        }
        this.f41782e.a();
    }

    @Override // c3.g0
    public final boolean c(W w6) {
        long j10;
        List list;
        if (!this.f41799y) {
            p pVar = this.f41786i;
            if (!pVar.d() && !pVar.c()) {
                boolean y6 = y();
                if (y6) {
                    list = Collections.EMPTY_LIST;
                    j10 = this.f41794s;
                } else {
                    j10 = w().f41771h;
                    list = this.f41789l;
                }
                this.f41782e.c(w6, j10, list, this.f41787j);
                Dc.c cVar = this.f41787j;
                boolean z5 = cVar.f3497b;
                AbstractC2855f abstractC2855f = (AbstractC2855f) cVar.f3498c;
                cVar.f3498c = null;
                cVar.f3497b = false;
                if (z5) {
                    this.f41794s = -9223372036854775807L;
                    this.f41799y = true;
                    return true;
                }
                if (abstractC2855f != null) {
                    this.f41791p = abstractC2855f;
                    boolean z6 = abstractC2855f instanceof AbstractC2850a;
                    r rVar = this.f41790o;
                    if (z6) {
                        AbstractC2850a abstractC2850a = (AbstractC2850a) abstractC2855f;
                        if (y6) {
                            long j11 = abstractC2850a.f41770g;
                            long j12 = this.f41794s;
                            if (j11 < j12) {
                                this.m.f23432t = j12;
                                for (d0 d0Var : this.n) {
                                    d0Var.f23432t = this.f41794s;
                                }
                                if (this.f41797w) {
                                    androidx.media3.common.b bVar = abstractC2850a.f41767d;
                                    this.f41798x = !E.a(bVar.n, bVar.f21807k);
                                }
                            }
                            this.f41797w = false;
                            this.f41794s = -9223372036854775807L;
                        }
                        abstractC2850a.m = rVar;
                        d0[] d0VarArr = (d0[]) rVar.f16521c;
                        int[] iArr = new int[d0VarArr.length];
                        for (int i10 = 0; i10 < d0VarArr.length; i10++) {
                            d0 d0Var2 = d0VarArr[i10];
                            iArr[i10] = d0Var2.f23429q + d0Var2.f23428p;
                        }
                        abstractC2850a.n = iArr;
                        this.f41788k.add(abstractC2850a);
                    } else if (abstractC2855f instanceof C2861l) {
                        ((C2861l) abstractC2855f).f41807k = rVar;
                    }
                    pVar.f(abstractC2855f, this, this.f41785h.h(abstractC2855f.f41766c));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // c3.g0
    public final long d() {
        if (y()) {
            return this.f41794s;
        }
        if (this.f41799y) {
            return Long.MIN_VALUE;
        }
        return w().f41771h;
    }

    @Override // g3.i
    public final void e(g3.l lVar, long j10, long j11, int i10) {
        C1575t c1575t;
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        if (i10 == 0) {
            long j12 = abstractC2855f.f41764a;
            c1575t = new C1575t(j10, abstractC2855f.f41765b);
        } else {
            long j13 = abstractC2855f.f41764a;
            F2.l lVar2 = abstractC2855f.f41765b;
            D d7 = abstractC2855f.f41772i;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f41784g.h(c1575t, abstractC2855f.f41766c, this.f41778a, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h, i10);
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f41786i.d();
    }

    @Override // c3.e0
    public final boolean isReady() {
        return !y() && this.m.x(this.f41799y);
    }

    @Override // g3.m
    public final void j() {
        this.m.D();
        for (d0 d0Var : this.n) {
            d0Var.D();
        }
        this.f41782e.release();
        InterfaceC2857h interfaceC2857h = this.f41793r;
        if (interfaceC2857h != null) {
            L2.c cVar = (L2.c) interfaceC2857h;
            synchronized (cVar) {
                L2.p pVar = (L2.p) cVar.n.remove(this);
                if (pVar != null) {
                    pVar.f9650a.D();
                }
            }
        }
    }

    @Override // c3.e0
    public final int m(long j10) {
        if (y()) {
            return 0;
        }
        boolean z5 = this.f41799y;
        d0 d0Var = this.m;
        int v10 = d0Var.v(j10, z5);
        AbstractC2850a abstractC2850a = this.f41796v;
        if (abstractC2850a != null) {
            v10 = Math.min(v10, abstractC2850a.d(0) - d0Var.t());
        }
        d0Var.H(v10);
        z();
        return v10;
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        if (y()) {
            return -3;
        }
        AbstractC2850a abstractC2850a = this.f41796v;
        d0 d0Var = this.m;
        if (abstractC2850a != null && abstractC2850a.d(0) <= d0Var.t()) {
            return -3;
        }
        z();
        return d0Var.C(bVar, fVar, i10, this.f41799y);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /* JADX WARN: Type inference failed for: r1v3, types: [c3.f0, java.lang.Object] */
    @Override // g3.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.j o(g3.l r30, long r31, long r33, java.io.IOException r35, int r36) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d3.C2858i.o(g3.l, long, long, java.io.IOException, int):g3.j");
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [c3.f0, java.lang.Object] */
    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        this.f41791p = null;
        this.f41796v = null;
        long j12 = abstractC2855f.f41764a;
        F2.l lVar2 = abstractC2855f.f41765b;
        D d7 = abstractC2855f.f41772i;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f41785h.getClass();
        this.f41784g.c(c1575t, abstractC2855f.f41766c, this.f41778a, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h);
        if (z5) {
            return;
        }
        if (y()) {
            this.m.E(false);
            for (d0 d0Var : this.n) {
                d0Var.E(false);
            }
        } else if (abstractC2855f instanceof AbstractC2850a) {
            ArrayList arrayList = this.f41788k;
            q(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.f41794s = this.f41795t;
            }
        }
        this.f41783f.j(this);
    }

    public final AbstractC2850a q(int i10) {
        ArrayList arrayList = this.f41788k;
        AbstractC2850a abstractC2850a = (AbstractC2850a) arrayList.get(i10);
        P.W(i10, arrayList.size(), arrayList);
        this.u = Math.max(this.u, arrayList.size());
        int i11 = 0;
        this.m.n(abstractC2850a.d(0));
        while (true) {
            d0[] d0VarArr = this.n;
            if (i11 >= d0VarArr.length) {
                return abstractC2850a;
            }
            d0 d0Var = d0VarArr[i11];
            i11++;
            d0Var.n(abstractC2850a.d(i11));
        }
    }

    @Override // c3.g0
    public final long s() {
        if (this.f41799y) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.f41794s;
        }
        long j10 = this.f41795t;
        AbstractC2850a w6 = w();
        if (!w6.c()) {
            ArrayList arrayList = this.f41788k;
            w6 = arrayList.size() > 1 ? (AbstractC2850a) j0.f.d(2, arrayList) : null;
        }
        if (w6 != null) {
            j10 = Math.max(j10, w6.f41771h);
        }
        return Math.max(j10, this.m.q());
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [c3.f0, java.lang.Object] */
    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        this.f41791p = null;
        this.f41782e.g(abstractC2855f);
        long j12 = abstractC2855f.f41764a;
        F2.l lVar2 = abstractC2855f.f41765b;
        D d7 = abstractC2855f.f41772i;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f41785h.getClass();
        this.f41784g.e(c1575t, abstractC2855f.f41766c, this.f41778a, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h);
        this.f41783f.j(this);
    }

    public final void u(long j10, boolean z5) {
        long j11;
        if (y()) {
            return;
        }
        d0 d0Var = this.m;
        int i10 = d0Var.f23429q;
        d0Var.j(j10, z5, true);
        d0 d0Var2 = this.m;
        int i11 = d0Var2.f23429q;
        if (i11 > i10) {
            synchronized (d0Var2) {
                j11 = d0Var2.f23428p == 0 ? Long.MIN_VALUE : d0Var2.n[d0Var2.f23430r];
            }
            int i12 = 0;
            while (true) {
                d0[] d0VarArr = this.n;
                if (i12 >= d0VarArr.length) {
                    break;
                }
                d0VarArr[i12].j(j11, z5, this.f41781d[i12]);
                i12++;
            }
        }
        int min = Math.min(A(i11, 0), this.u);
        if (min > 0) {
            P.W(0, min, this.f41788k);
            this.u -= min;
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
        p pVar = this.f41786i;
        if (pVar.c() || y()) {
            return;
        }
        boolean d7 = pVar.d();
        List list = this.f41789l;
        InterfaceC2859j interfaceC2859j = this.f41782e;
        ArrayList arrayList = this.f41788k;
        if (d7) {
            AbstractC2855f abstractC2855f = this.f41791p;
            abstractC2855f.getClass();
            boolean z5 = abstractC2855f instanceof AbstractC2850a;
            if (!(z5 && x(arrayList.size() - 1)) && interfaceC2859j.d(j10, abstractC2855f, list)) {
                pVar.b();
                if (z5) {
                    this.f41796v = (AbstractC2850a) abstractC2855f;
                    return;
                }
                return;
            }
            return;
        }
        int f6 = interfaceC2859j.f(j10, list);
        if (f6 < arrayList.size()) {
            y.x(!pVar.d());
            int size = arrayList.size();
            while (true) {
                if (f6 >= size) {
                    f6 = -1;
                    break;
                } else if (!x(f6)) {
                    break;
                } else {
                    f6++;
                }
            }
            if (f6 == -1) {
                return;
            }
            long j11 = w().f41771h;
            AbstractC2850a q5 = q(f6);
            if (arrayList.isEmpty()) {
                this.f41794s = this.f41795t;
            }
            this.f41799y = false;
            this.f41784g.i(this.f41778a, q5.f41770g, j11);
        }
    }

    public final AbstractC2850a w() {
        return (AbstractC2850a) j0.f.d(1, this.f41788k);
    }

    public final boolean x(int i10) {
        int t9;
        AbstractC2850a abstractC2850a = (AbstractC2850a) this.f41788k.get(i10);
        if (this.m.t() > abstractC2850a.d(0)) {
            return true;
        }
        int i11 = 0;
        do {
            d0[] d0VarArr = this.n;
            if (i11 >= d0VarArr.length) {
                return false;
            }
            t9 = d0VarArr[i11].t();
            i11++;
        } while (t9 <= abstractC2850a.d(i11));
        return true;
    }

    public final boolean y() {
        return this.f41794s != -9223372036854775807L;
    }

    public final void z() {
        int A9 = A(this.m.t(), this.u - 1);
        while (true) {
            int i10 = this.u;
            if (i10 > A9) {
                return;
            }
            this.u = i10 + 1;
            AbstractC2850a abstractC2850a = (AbstractC2850a) this.f41788k.get(i10);
            androidx.media3.common.b bVar = abstractC2850a.f41767d;
            if (!bVar.equals(this.f41792q)) {
                this.f41784g.b(this.f41778a, bVar, abstractC2850a.f41768e, abstractC2850a.f41769f, abstractC2850a.f41770g);
            }
            this.f41792q = bVar;
        }
    }
}
