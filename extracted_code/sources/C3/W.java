package c3;

import C2.AbstractC0209b;
import C2.C0213f;
import F2.InterfaceC0375h;
import I2.v0;
import android.net.Uri;
import android.os.Handler;
import h3.ExecutorC3544a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import x3.C5182b;
import z2.C5387m;

/* loaded from: classes.dex */
public final class W implements InterfaceC1548A, k3.p, g3.i, g3.m, c0 {

    /* renamed from: R, reason: collision with root package name */
    public static final Map f23323R;

    /* renamed from: S, reason: collision with root package name */
    public static final androidx.media3.common.b f23324S;

    /* renamed from: A, reason: collision with root package name */
    public boolean f23325A;

    /* renamed from: B, reason: collision with root package name */
    public Em.X f23326B;

    /* renamed from: C, reason: collision with root package name */
    public k3.y f23327C;

    /* renamed from: D, reason: collision with root package name */
    public long f23328D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f23329E;

    /* renamed from: F, reason: collision with root package name */
    public int f23330F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f23331G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f23332H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f23333I;

    /* renamed from: J, reason: collision with root package name */
    public int f23334J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f23335K;

    /* renamed from: L, reason: collision with root package name */
    public long f23336L;

    /* renamed from: M, reason: collision with root package name */
    public long f23337M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f23338N;

    /* renamed from: O, reason: collision with root package name */
    public int f23339O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f23340P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f23341Q;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f23342a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0375h f23343b;

    /* renamed from: c, reason: collision with root package name */
    public final O2.i f23344c;

    /* renamed from: d, reason: collision with root package name */
    public final x5.f f23345d;

    /* renamed from: e, reason: collision with root package name */
    public final O2.e f23346e;

    /* renamed from: f, reason: collision with root package name */
    public final O2.e f23347f;

    /* renamed from: g, reason: collision with root package name */
    public final Z f23348g;

    /* renamed from: h, reason: collision with root package name */
    public final g3.b f23349h;

    /* renamed from: i, reason: collision with root package name */
    public final String f23350i;

    /* renamed from: j, reason: collision with root package name */
    public final long f23351j;

    /* renamed from: k, reason: collision with root package name */
    public final androidx.media3.common.b f23352k;

    /* renamed from: l, reason: collision with root package name */
    public final long f23353l;
    public final g3.p m;
    public final Bd.o n;

    /* renamed from: o, reason: collision with root package name */
    public final C0213f f23354o;

    /* renamed from: p, reason: collision with root package name */
    public final O f23355p;

    /* renamed from: q, reason: collision with root package name */
    public final O f23356q;

    /* renamed from: r, reason: collision with root package name */
    public final Handler f23357r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1581z f23358s;

    /* renamed from: t, reason: collision with root package name */
    public C5182b f23359t;
    public S[] u;

    /* renamed from: v, reason: collision with root package name */
    public d0[] f23360v;

    /* renamed from: w, reason: collision with root package name */
    public V[] f23361w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f23362x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f23363y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f23364z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        f23323R = Collections.unmodifiableMap(hashMap);
        C5387m c5387m = new C5387m();
        c5387m.f58915a = "icy";
        c5387m.m = z2.E.p("application/x-icy");
        f23324S = new androidx.media3.common.b(c5387m);
    }

    public W(Uri uri, InterfaceC0375h interfaceC0375h, Bd.o oVar, O2.i iVar, O2.e eVar, x5.f fVar, O2.e eVar2, Z z5, g3.b bVar, String str, int i10, androidx.media3.common.b bVar2, long j10, ExecutorC3544a executorC3544a) {
        this.f23342a = uri;
        this.f23343b = interfaceC0375h;
        this.f23344c = iVar;
        this.f23347f = eVar;
        this.f23345d = fVar;
        this.f23346e = eVar2;
        this.f23348g = z5;
        this.f23349h = bVar;
        this.f23350i = str;
        this.f23351j = i10;
        this.f23352k = bVar2;
        this.m = executorC3544a != null ? new g3.p(executorC3544a) : new g3.p("ProgressiveMediaPeriod");
        this.n = oVar;
        this.f23353l = j10;
        this.f23354o = new C0213f();
        this.f23355p = new O(this, 1);
        this.f23356q = new O(this, 2);
        this.f23357r = C2.P.q(null);
        this.f23361w = new V[0];
        this.f23360v = new d0[0];
        this.u = new S[0];
        this.f23337M = -9223372036854775807L;
        this.f23330F = 1;
    }

    public final void A(int i10) {
        m();
        Em.X x10 = this.f23326B;
        boolean[] zArr = (boolean[]) x10.f4421e;
        if (zArr[i10]) {
            return;
        }
        androidx.media3.common.b bVar = ((n0) x10.f4418b).a(i10).f58810d[0];
        this.f23346e.b(z2.E.i(bVar.n), bVar, 0, null, this.f23336L);
        zArr[i10] = true;
    }

    @Override // k3.p
    public final k3.F B(int i10, int i11) {
        return D(new V(i10, false));
    }

    public final void C(int i10) {
        m();
        if (this.f23338N) {
            if ((!this.f23364z || ((boolean[]) this.f23326B.f4419c)[i10]) && !this.f23360v[i10].x(false)) {
                this.f23337M = 0L;
                this.f23338N = false;
                this.f23332H = true;
                this.f23336L = 0L;
                this.f23339O = 0;
                for (d0 d0Var : this.f23360v) {
                    d0Var.E(false);
                }
                InterfaceC1581z interfaceC1581z = this.f23358s;
                interfaceC1581z.getClass();
                interfaceC1581z.j(this);
            }
        }
    }

    public final k3.F D(V v10) {
        int length = this.f23360v.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (v10.equals(this.f23361w[i10])) {
                return this.f23360v[i10];
            }
        }
        if (this.f23362x) {
            AbstractC0209b.g("ProgressiveMediaPeriod", "Extractor added new track (id=" + v10.f23321a + ") after finishing tracks.");
            return new k3.m();
        }
        O2.i iVar = this.f23344c;
        iVar.getClass();
        d0 d0Var = new d0(this.f23349h, iVar, this.f23347f);
        S s6 = new S(d0Var);
        d0Var.f23420f = this;
        int i11 = length + 1;
        V[] vArr = (V[]) Arrays.copyOf(this.f23361w, i11);
        vArr[length] = v10;
        this.f23361w = vArr;
        d0[] d0VarArr = (d0[]) Arrays.copyOf(this.f23360v, i11);
        d0VarArr[length] = d0Var;
        this.f23360v = d0VarArr;
        S[] sArr = (S[]) Arrays.copyOf(this.u, i11);
        sArr[length] = s6;
        this.u = sArr;
        return s6;
    }

    public final void E(k3.y yVar) {
        this.f23327C = this.f23359t == null ? yVar : new k3.r(-9223372036854775807L);
        this.f23328D = yVar.g();
        boolean z5 = !this.f23335K && yVar.g() == -9223372036854775807L;
        this.f23329E = z5;
        this.f23330F = z5 ? 7 : 1;
        if (this.f23363y) {
            this.f23348g.y(this.f23328D, yVar, z5);
        } else {
            z();
        }
    }

    public final void F() {
        T t9 = new T(this, this.f23342a, this.f23343b, this.n, this, this.f23354o);
        if (this.f23363y) {
            P4.y.x(x());
            long j10 = this.f23328D;
            if (j10 != -9223372036854775807L && this.f23337M > j10) {
                this.f23340P = true;
                this.f23337M = -9223372036854775807L;
                return;
            }
            k3.y yVar = this.f23327C;
            yVar.getClass();
            long j11 = yVar.c(this.f23337M).f50522a.f50526b;
            long j12 = this.f23337M;
            t9.f23312f.f44676a = j11;
            t9.f23315i = j12;
            t9.f23314h = true;
            t9.f23318l = false;
            for (d0 d0Var : this.f23360v) {
                d0Var.f23432t = this.f23337M;
            }
            this.f23337M = -9223372036854775807L;
        }
        this.f23339O = n();
        this.m.f(t9, this, this.f23345d.h(this.f23330F));
    }

    public final boolean G() {
        return this.f23332H || x();
    }

    @Override // c3.c0
    public final void a() {
        this.f23357r.post(this.f23355p);
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        m();
        if (!this.f23327C.e()) {
            return 0L;
        }
        k3.x c2 = this.f23327C.c(j10);
        return v0Var.a(j10, c2.f50522a.f50525a, c2.f50523b.f50525a);
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        if (this.f23340P) {
            return false;
        }
        g3.p pVar = this.m;
        if (pVar.c() || this.f23338N) {
            return false;
        }
        if ((this.f23363y || this.f23352k != null) && this.f23334J == 0) {
            return false;
        }
        boolean d7 = this.f23354o.d();
        if (pVar.d()) {
            return d7;
        }
        F();
        return true;
    }

    @Override // c3.g0
    public final long d() {
        return s();
    }

    @Override // g3.i
    public final void e(g3.l lVar, long j10, long j11, int i10) {
        T t9 = (T) lVar;
        F2.D d7 = t9.f23308b;
        this.f23346e.h(i10 == 0 ? new C1575t(j10, t9.f23316j) : new C1575t(t9.f23316j, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b), 1, -1, null, 0, null, t9.f23315i, this.f23328D, i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        if (r3 != false) goto L51;
     */
    @Override // c3.InterfaceC1548A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long f(long r11) {
        /*
            r10 = this;
            r10.m()
            Em.X r0 = r10.f23326B
            java.lang.Object r0 = r0.f4419c
            boolean[] r0 = (boolean[]) r0
            k3.y r1 = r10.f23327C
            boolean r1 = r1.e()
            if (r1 == 0) goto L12
            goto L14
        L12:
            r11 = 0
        L14:
            r1 = 0
            r10.f23332H = r1
            long r2 = r10.f23336L
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            r3 = 1
            if (r2 != 0) goto L20
            r2 = r3
            goto L21
        L20:
            r2 = r1
        L21:
            r10.f23336L = r11
            boolean r4 = r10.x()
            if (r4 == 0) goto L2c
            r10.f23337M = r11
            return r11
        L2c:
            int r4 = r10.f23330F
            r5 = 7
            g3.p r6 = r10.m
            if (r4 == r5) goto L81
            boolean r4 = r10.f23340P
            if (r4 != 0) goto L3d
            boolean r4 = r6.d()
            if (r4 == 0) goto L81
        L3d:
            c3.d0[] r4 = r10.f23360v
            int r4 = r4.length
            r5 = r1
        L41:
            if (r5 >= r4) goto L7e
            c3.d0[] r7 = r10.f23360v
            r7 = r7[r5]
            c3.S[] r8 = r10.u
            r8 = r8[r5]
            java.util.concurrent.atomic.AtomicReference r8 = r8.f23306d
            java.lang.Object r8 = r8.get()
            c3.Q r9 = c3.Q.f23299a
            if (r8 != r9) goto L7b
            int r8 = r7.t()
            if (r8 != 0) goto L5e
            if (r2 == 0) goto L5e
            goto L7b
        L5e:
            boolean r8 = r10.f23325A
            if (r8 == 0) goto L69
            int r8 = r7.f23429q
            boolean r7 = r7.F(r8)
            goto L6f
        L69:
            boolean r8 = r10.f23340P
            boolean r7 = r7.G(r11, r8)
        L6f:
            if (r7 != 0) goto L7b
            boolean r7 = r0[r5]
            if (r7 != 0) goto L79
            boolean r7 = r10.f23364z
            if (r7 != 0) goto L7b
        L79:
            r3 = r1
            goto L7e
        L7b:
            int r5 = r5 + 1
            goto L41
        L7e:
            if (r3 == 0) goto L81
            goto Lb1
        L81:
            r10.f23338N = r1
            r10.f23337M = r11
            r10.f23340P = r1
            r10.f23333I = r1
            boolean r0 = r6.d()
            if (r0 == 0) goto La0
            c3.d0[] r0 = r10.f23360v
            int r2 = r0.length
        L92:
            if (r1 >= r2) goto L9c
            r3 = r0[r1]
            r3.k()
            int r1 = r1 + 1
            goto L92
        L9c:
            r6.b()
            return r11
        La0:
            r0 = 0
            r6.f45188c = r0
            c3.d0[] r0 = r10.f23360v
            int r2 = r0.length
            r3 = r1
        La7:
            if (r3 >= r2) goto Lb1
            r4 = r0[r3]
            r4.E(r1)
            int r3 = r3 + 1
            goto La7
        Lb1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.W.f(long):long");
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        if (this.f23333I) {
            this.f23333I = false;
            return this.f23336L;
        }
        if (!this.f23332H) {
            return -9223372036854775807L;
        }
        if (!this.f23340P && n() <= this.f23339O) {
            return -9223372036854775807L;
        }
        this.f23332H = false;
        return this.f23336L;
    }

    @Override // c3.InterfaceC1548A
    public final long i(f3.t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        f3.t tVar;
        int i10;
        m();
        Em.X x10 = this.f23326B;
        n0 n0Var = (n0) x10.f4418b;
        boolean[] zArr3 = (boolean[]) x10.f4420d;
        int i11 = this.f23334J;
        int i12 = 0;
        for (int i13 = 0; i13 < tVarArr.length; i13++) {
            e0 e0Var = e0VarArr[i13];
            if (e0Var != null && (tVarArr[i13] == null || !zArr[i13])) {
                i10 = ((U) e0Var).f23319a;
                P4.y.x(zArr3[i10]);
                this.f23334J--;
                zArr3[i10] = false;
                e0VarArr[i13] = null;
            }
        }
        boolean z5 = !this.f23331G ? j10 == 0 || this.f23325A : i11 != 0;
        for (int i14 = 0; i14 < tVarArr.length; i14++) {
            if (e0VarArr[i14] == null && (tVar = tVarArr[i14]) != null) {
                P4.y.x(tVar.length() == 1);
                P4.y.x(tVar.f(0) == 0);
                int b7 = n0Var.b(tVar.n());
                P4.y.x(!zArr3[b7]);
                this.f23334J++;
                zArr3[b7] = true;
                this.f23333I = tVar.s().f21814t | this.f23333I;
                e0VarArr[i14] = new U(this, b7);
                zArr2[i14] = true;
                if (!z5) {
                    d0 d0Var = this.f23360v[b7];
                    z5 = (d0Var.t() == 0 || d0Var.G(j10, true)) ? false : true;
                }
            }
        }
        if (this.f23334J == 0) {
            this.f23338N = false;
            this.f23332H = false;
            this.f23333I = false;
            g3.p pVar = this.m;
            if (pVar.d()) {
                d0[] d0VarArr = this.f23360v;
                int length = d0VarArr.length;
                while (i12 < length) {
                    d0VarArr[i12].k();
                    i12++;
                }
                pVar.b();
            } else {
                this.f23340P = false;
                for (d0 d0Var2 : this.f23360v) {
                    d0Var2.E(false);
                }
            }
        } else if (z5) {
            j10 = f(j10);
            while (i12 < e0VarArr.length) {
                if (e0VarArr[i12] != null) {
                    zArr2[i12] = true;
                }
                i12++;
            }
        }
        this.f23331G = true;
        return j10;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        boolean z5;
        if (!this.m.d()) {
            return false;
        }
        C0213f c0213f = this.f23354o;
        synchronized (c0213f) {
            z5 = c0213f.f2336b;
        }
        return z5;
    }

    @Override // g3.m
    public final void j() {
        for (d0 d0Var : this.f23360v) {
            d0Var.D();
        }
        Bd.o oVar = this.n;
        k3.n nVar = (k3.n) oVar.f1974c;
        if (nVar != null) {
            nVar.release();
            oVar.f1974c = null;
        }
        oVar.f1975d = null;
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f23358s = interfaceC1581z;
        androidx.media3.common.b bVar = this.f23352k;
        if (bVar == null) {
            this.f23354o.d();
            F();
        } else {
            B(0, 3).b(bVar);
            E(new k3.w(-9223372036854775807L, new long[]{0}, new long[]{0}));
            y();
            this.f23337M = j10;
        }
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        int h6 = this.f23345d.h(this.f23330F);
        g3.p pVar = this.m;
        IOException iOException = pVar.f45188c;
        if (iOException != null) {
            throw iOException;
        }
        g3.k kVar = pVar.f45187b;
        if (kVar != null) {
            if (h6 == Integer.MIN_VALUE) {
                h6 = kVar.f45171a;
            }
            IOException iOException2 = kVar.f45175e;
            if (iOException2 != null && kVar.f45176f > h6) {
                throw iOException2;
            }
        }
        if (this.f23340P && !this.f23363y) {
            throw z2.F.a(null, "Loading finished before preparation is complete.");
        }
    }

    public final void m() {
        P4.y.x(this.f23363y);
        this.f23326B.getClass();
        this.f23327C.getClass();
    }

    public final int n() {
        int i10 = 0;
        for (d0 d0Var : this.f23360v) {
            i10 += d0Var.f23429q + d0Var.f23428p;
        }
        return i10;
    }

    @Override // g3.i
    public final g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        long min;
        g3.j jVar;
        k3.y yVar;
        T t9 = (T) lVar;
        F2.D d7 = t9.f23308b;
        C1575t c1575t = new C1575t(t9.f23316j, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        String str = C2.P.f2293a;
        this.f23345d.getClass();
        for (Throwable th2 = iOException; th2 != null; th2 = th2.getCause()) {
            if ((th2 instanceof z2.F) || (th2 instanceof FileNotFoundException) || (th2 instanceof F2.v) || (th2 instanceof g3.o) || ((th2 instanceof F2.i) && ((F2.i) th2).f4826a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i10 - 1) * 1000, 5000);
        if (min == -9223372036854775807L) {
            jVar = g3.p.f45185f;
        } else {
            int n = n();
            int i11 = n > this.f23339O ? 1 : 0;
            if (this.f23335K || !((yVar = this.f23327C) == null || yVar.g() == -9223372036854775807L)) {
                this.f23339O = n;
            } else if (!this.f23363y || G()) {
                this.f23332H = this.f23363y;
                this.f23336L = 0L;
                this.f23339O = 0;
                for (d0 d0Var : this.f23360v) {
                    d0Var.E(false);
                }
                t9.f23312f.f44676a = 0L;
                t9.f23315i = 0L;
                t9.f23314h = true;
                t9.f23318l = false;
            } else {
                this.f23338N = true;
                jVar = g3.p.f45184e;
            }
            jVar = new g3.j(i11, min);
        }
        this.f23346e.f(c1575t, 1, -1, null, 0, null, t9.f23315i, this.f23328D, iOException, !jVar.a());
        return jVar;
    }

    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        T t9 = (T) lVar;
        F2.D d7 = t9.f23308b;
        C1575t c1575t = new C1575t(t9.f23316j, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f23345d.getClass();
        this.f23346e.c(c1575t, 1, -1, null, 0, null, t9.f23315i, this.f23328D);
        if (z5) {
            return;
        }
        for (d0 d0Var : this.f23360v) {
            d0Var.E(false);
        }
        if (this.f23334J > 0) {
            InterfaceC1581z interfaceC1581z = this.f23358s;
            interfaceC1581z.getClass();
            interfaceC1581z.j(this);
        }
    }

    @Override // k3.p
    public final void q(k3.y yVar) {
        this.f23357r.post(new A2.j(21, this, yVar));
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        m();
        return (n0) this.f23326B.f4418b;
    }

    @Override // c3.g0
    public final long s() {
        long j10;
        boolean z5;
        m();
        if (this.f23340P || this.f23334J == 0) {
            return Long.MIN_VALUE;
        }
        if (x()) {
            return this.f23337M;
        }
        if (this.f23364z) {
            int length = this.f23360v.length;
            j10 = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                Em.X x10 = this.f23326B;
                if (((boolean[]) x10.f4419c)[i10] && ((boolean[]) x10.f4420d)[i10]) {
                    d0 d0Var = this.f23360v[i10];
                    synchronized (d0Var) {
                        z5 = d0Var.f23434w;
                    }
                    if (!z5) {
                        j10 = Math.min(j10, this.f23360v[i10].q());
                    }
                }
            }
        } else {
            j10 = Long.MAX_VALUE;
        }
        if (j10 == Long.MAX_VALUE) {
            j10 = w(false);
        }
        return j10 == Long.MIN_VALUE ? this.f23336L : j10;
    }

    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        T t9 = (T) lVar;
        if (this.f23328D == -9223372036854775807L && this.f23327C != null) {
            long w6 = w(true);
            long j12 = w6 == Long.MIN_VALUE ? 0L : w6 + 10000;
            this.f23328D = j12;
            this.f23348g.y(j12, this.f23327C, this.f23329E);
        }
        F2.D d7 = t9.f23308b;
        C1575t c1575t = new C1575t(t9.f23316j, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f23345d.getClass();
        this.f23346e.e(c1575t, 1, -1, null, 0, null, t9.f23315i, this.f23328D);
        this.f23340P = true;
        InterfaceC1581z interfaceC1581z = this.f23358s;
        interfaceC1581z.getClass();
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        if (this.f23325A) {
            return;
        }
        m();
        if (x()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.f23326B.f4420d;
        int length = this.f23360v.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f23360v[i10].j(j10, z5, zArr[i10]);
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
    }

    public final long w(boolean z5) {
        int i10;
        long j10 = Long.MIN_VALUE;
        while (i10 < this.f23360v.length) {
            if (!z5) {
                Em.X x10 = this.f23326B;
                x10.getClass();
                i10 = ((boolean[]) x10.f4420d)[i10] ? 0 : i10 + 1;
            }
            j10 = Math.max(j10, this.f23360v[i10].q());
        }
        return j10;
    }

    public final boolean x() {
        return this.f23337M != -9223372036854775807L;
    }

    @Override // k3.p
    public final void y() {
        this.f23362x = true;
        this.f23357r.post(this.f23355p);
    }

    public final void z() {
        long j10 = this.f23353l;
        if (this.f23341Q || this.f23363y || !this.f23362x || this.f23327C == null) {
            return;
        }
        for (d0 d0Var : this.f23360v) {
            if (d0Var.w() == null) {
                return;
            }
        }
        C0213f c0213f = this.f23354o;
        synchronized (c0213f) {
            c0213f.f2336b = false;
        }
        int length = this.f23360v.length;
        z2.S[] sArr = new z2.S[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            androidx.media3.common.b w6 = this.f23360v[i10].w();
            w6.getClass();
            String str = w6.n;
            boolean k10 = z2.E.k(str);
            boolean z5 = k10 || z2.E.o(str);
            zArr[i10] = z5;
            this.f23364z = z5 | this.f23364z;
            this.f23325A = j10 != -9223372036854775807L && length == 1 && z2.E.m(str);
            C5182b c5182b = this.f23359t;
            if (c5182b != null) {
                int i11 = c5182b.f57384a;
                if (k10 || this.f23361w[i10].f23322b) {
                    z2.D d7 = w6.f21808l;
                    z2.D d8 = d7 == null ? new z2.D(c5182b) : d7.a(c5182b);
                    C5387m a2 = w6.a();
                    a2.f58925k = d8;
                    w6 = new androidx.media3.common.b(a2);
                }
                if (k10 && w6.f21804h == -1 && w6.f21805i == -1 && i11 != -1) {
                    C5387m a10 = w6.a();
                    a10.f58922h = i11;
                    w6 = new androidx.media3.common.b(a10);
                }
            }
            int d10 = this.f23344c.d(w6);
            C5387m a11 = w6.a();
            a11.f58914N = d10;
            androidx.media3.common.b bVar = new androidx.media3.common.b(a11);
            sArr[i10] = new z2.S(Integer.toString(i10), bVar);
            this.f23333I = bVar.f21814t | this.f23333I;
        }
        this.f23326B = new Em.X(new n0(sArr), zArr);
        if (this.f23325A && this.f23328D == -9223372036854775807L) {
            this.f23328D = j10;
            this.f23327C = new P(this, this.f23327C);
        }
        this.f23348g.y(this.f23328D, this.f23327C, this.f23329E);
        this.f23363y = true;
        InterfaceC1581z interfaceC1581z = this.f23358s;
        interfaceC1581z.getClass();
        interfaceC1581z.o(this);
    }
}
