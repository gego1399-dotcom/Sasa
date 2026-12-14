package I2;

import C2.AbstractC0209b;
import C2.C0213f;
import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import c3.C1550C;
import c3.C1558b;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import com.adjust.sdk.network.ErrorCodes;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import z2.C5379e;
import z2.C5394u;
import z2.C5398y;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class Q implements Handler.Callback, InterfaceC1581z, f3.w, n0, i3.t {

    /* renamed from: W0, reason: collision with root package name */
    public static final long f7044W0 = C2.P.e0(10000);

    /* renamed from: A, reason: collision with root package name */
    public final A2.g f7045A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f7046B;

    /* renamed from: C, reason: collision with root package name */
    public v0 f7047C;

    /* renamed from: E, reason: collision with root package name */
    public boolean f7049E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f7050F;

    /* renamed from: G, reason: collision with root package name */
    public P f7051G;

    /* renamed from: H, reason: collision with root package name */
    public int f7052H;

    /* renamed from: I, reason: collision with root package name */
    public m0 f7053I;

    /* renamed from: J, reason: collision with root package name */
    public N f7054J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f7055K;

    /* renamed from: M, reason: collision with root package name */
    public boolean f7057M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f7058N;

    /* renamed from: O0, reason: collision with root package name */
    public int f7060O0;

    /* renamed from: P, reason: collision with root package name */
    public boolean f7061P;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f7062P0;

    /* renamed from: Q, reason: collision with root package name */
    public int f7063Q;

    /* renamed from: Q0, reason: collision with root package name */
    public C0493k f7064Q0;

    /* renamed from: R, reason: collision with root package name */
    public boolean f7065R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f7067S;

    /* renamed from: S0, reason: collision with root package name */
    public C0498p f7068S0;

    /* renamed from: T, reason: collision with root package name */
    public boolean f7069T;

    /* renamed from: U0, reason: collision with root package name */
    public boolean f7071U0;

    /* renamed from: V, reason: collision with root package name */
    public boolean f7072V;

    /* renamed from: W, reason: collision with root package name */
    public int f7073W;

    /* renamed from: X, reason: collision with root package name */
    public P f7074X;

    /* renamed from: Y, reason: collision with root package name */
    public long f7075Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f7076Z;

    /* renamed from: a, reason: collision with root package name */
    public final t0[] f7077a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0483a[] f7078b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f7079c;

    /* renamed from: d, reason: collision with root package name */
    public final f3.v f7080d;

    /* renamed from: e, reason: collision with root package name */
    public final f3.x f7081e;

    /* renamed from: f, reason: collision with root package name */
    public final U f7082f;

    /* renamed from: g, reason: collision with root package name */
    public final g3.d f7083g;

    /* renamed from: h, reason: collision with root package name */
    public final C2.K f7084h;

    /* renamed from: i, reason: collision with root package name */
    public final Eb.n f7085i;

    /* renamed from: j, reason: collision with root package name */
    public final Looper f7086j;

    /* renamed from: k, reason: collision with root package name */
    public final z2.P f7087k;

    /* renamed from: l, reason: collision with root package name */
    public final z2.O f7088l;
    public final long m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final C0491i f7089o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f7090p;

    /* renamed from: q, reason: collision with root package name */
    public final C2.I f7091q;

    /* renamed from: r, reason: collision with root package name */
    public final C0504w f7092r;

    /* renamed from: s, reason: collision with root package name */
    public final b0 f7093s;

    /* renamed from: t, reason: collision with root package name */
    public final l0 f7094t;
    public final C0488f u;

    /* renamed from: v, reason: collision with root package name */
    public final long f7095v;

    /* renamed from: w, reason: collision with root package name */
    public final J2.i f7096w;

    /* renamed from: x, reason: collision with root package name */
    public final J2.d f7097x;

    /* renamed from: y, reason: collision with root package name */
    public final C2.K f7098y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f7099z;

    /* renamed from: T0, reason: collision with root package name */
    public long f7070T0 = -9223372036854775807L;

    /* renamed from: L, reason: collision with root package name */
    public boolean f7056L = false;
    public float V0 = 1.0f;

    /* renamed from: D, reason: collision with root package name */
    public u0 f7048D = u0.f7363b;

    /* renamed from: R0, reason: collision with root package name */
    public long f7066R0 = -9223372036854775807L;

    /* renamed from: O, reason: collision with root package name */
    public long f7059O = -9223372036854775807L;

    public Q(Context context, AbstractC0483a[] abstractC0483aArr, AbstractC0483a[] abstractC0483aArr2, f3.v vVar, f3.x xVar, U u, g3.d dVar, int i10, boolean z5, J2.d dVar2, v0 v0Var, C0488f c0488f, long j10, Looper looper, C2.I i11, C0504w c0504w, J2.i iVar, C0498p c0498p, final i3.t tVar, boolean z6) {
        Looper looper2;
        this.f7092r = c0504w;
        this.f7080d = vVar;
        this.f7081e = xVar;
        this.f7082f = u;
        this.f7083g = dVar;
        this.f7063Q = i10;
        this.f7065R = z5;
        this.f7047C = v0Var;
        this.u = c0488f;
        this.f7095v = j10;
        boolean z10 = false;
        this.f7091q = i11;
        this.f7096w = iVar;
        this.f7068S0 = c0498p;
        this.f7097x = dVar2;
        this.f7046B = z6;
        C0490h c0490h = (C0490h) u;
        this.m = c0490h.n;
        this.n = c0490h.f7234o;
        z2.N n = z2.Q.f58806a;
        m0 k10 = m0.k(xVar);
        this.f7053I = k10;
        this.f7054J = new N(k10);
        this.f7078b = new AbstractC0483a[abstractC0483aArr.length];
        this.f7079c = new boolean[abstractC0483aArr.length];
        f3.q qVar = (f3.q) vVar;
        qVar.getClass();
        this.f7077a = new t0[abstractC0483aArr.length];
        boolean z11 = false;
        for (int i12 = 0; i12 < abstractC0483aArr.length; i12++) {
            AbstractC0483a abstractC0483a = abstractC0483aArr[i12];
            abstractC0483a.f7139e = i12;
            abstractC0483a.f7140f = iVar;
            abstractC0483a.f7141g = i11;
            this.f7078b[i12] = abstractC0483a;
            AbstractC0483a abstractC0483a2 = this.f7078b[i12];
            synchronized (abstractC0483a2.f7135a) {
                abstractC0483a2.f7150r = qVar;
            }
            AbstractC0483a abstractC0483a3 = abstractC0483aArr2[i12];
            if (abstractC0483a3 != null) {
                abstractC0483a3.f7139e = i12;
                abstractC0483a3.f7140f = iVar;
                abstractC0483a3.f7141g = i11;
                z11 = true;
            }
            this.f7077a[i12] = new t0(abstractC0483aArr[i12], abstractC0483a3, i12);
        }
        this.f7099z = z11;
        this.f7089o = new C0491i(this, i11);
        this.f7090p = new ArrayList();
        this.f7087k = new z2.P();
        this.f7088l = new z2.O();
        P4.y.x(vVar.f44533a == null);
        vVar.f44533a = this;
        vVar.f44534b = dVar;
        this.f7062P0 = true;
        C2.K a2 = i11.a(looper, null);
        this.f7098y = a2;
        this.f7093s = new b0(dVar2, a2, new B5.K(5, this), c0498p);
        this.f7094t = new l0(this, dVar2, a2, iVar);
        Eb.n nVar = new Eb.n();
        this.f7085i = nVar;
        synchronized (nVar.f4200b) {
            try {
                if (((Looper) nVar.f4201c) == null) {
                    if (nVar.f4199a == 0 && ((HandlerThread) nVar.f4202d) == null) {
                        z10 = true;
                    }
                    P4.y.x(z10);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    nVar.f4202d = handlerThread;
                    handlerThread.start();
                    nVar.f4201c = ((HandlerThread) nVar.f4202d).getLooper();
                }
                nVar.f4199a++;
                looper2 = (Looper) nVar.f4201c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f7086j = looper2;
        C2.K a10 = i11.a(looper2, this);
        this.f7084h = a10;
        this.f7045A = new A2.g(context, looper2, this);
        a10.a(35, new i3.t() { // from class: I2.K
            @Override // i3.t
            public final void d(long j11, long j12, androidx.media3.common.b bVar, MediaFormat mediaFormat) {
                Q q5 = Q.this;
                q5.getClass();
                tVar.d(j11, j12, bVar, mediaFormat);
                q5.d(j11, j12, bVar, mediaFormat);
            }
        }).b();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [c3.A, c3.g0, java.lang.Object] */
    public static boolean A(Y y6) {
        if (y6 != null) {
            try {
                ?? r12 = y6.f7111a;
                if (y6.f7115e) {
                    for (c3.e0 e0Var : y6.f7113c) {
                        if (e0Var != null) {
                            e0Var.a();
                        }
                    }
                } else {
                    r12.l();
                }
                if ((!y6.f7115e ? 0L : r12.d()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static Pair T(z2.Q q5, P p10, boolean z5, int i10, boolean z6, z2.P p11, z2.O o3) {
        int U10;
        z2.Q q10 = p10.f7041a;
        if (q5.p()) {
            return null;
        }
        z2.Q q11 = q10.p() ? q5 : q10;
        try {
            Pair i11 = q11.i(p11, o3, p10.f7042b, p10.f7043c);
            if (!q5.equals(q11)) {
                if (q5.b(i11.first) == -1) {
                    if (!z5 || (U10 = U(p11, o3, i10, z6, i11.first, q11, q5)) == -1) {
                        return null;
                    }
                    return q5.i(p11, o3, U10, -9223372036854775807L);
                }
                if (q11.g(i11.first, o3).f58788f && q11.m(o3.f58785c, p11, 0L).n == q11.b(i11.first)) {
                    return q5.i(p11, o3, q5.g(i11.first, o3).f58785c, p10.f7043c);
                }
            }
            return i11;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int U(z2.P p10, z2.O o3, int i10, boolean z5, Object obj, z2.Q q5, z2.Q q10) {
        z2.P p11 = p10;
        z2.Q q11 = q5;
        Object obj2 = q11.m(q11.g(obj, o3).f58785c, p10, 0L).f58792a;
        for (int i11 = 0; i11 < q10.o(); i11++) {
            if (q10.m(i11, p10, 0L).f58792a.equals(obj2)) {
                return i11;
            }
        }
        int b7 = q11.b(obj);
        int h6 = q11.h();
        int i12 = -1;
        int i13 = 0;
        while (i13 < h6 && i12 == -1) {
            z2.Q q12 = q11;
            int d7 = q12.d(b7, o3, p11, i10, z5);
            if (d7 == -1) {
                break;
            }
            i12 = q10.b(q12.l(d7));
            i13++;
            q11 = q12;
            b7 = d7;
            p11 = p10;
        }
        if (i12 == -1) {
            return -1;
        }
        return q10.f(i12, o3, false).f58785c;
    }

    public final void A0(int i10, int i11, int i12, boolean z5) {
        boolean z6 = z5 && i10 != -1;
        if (i10 == -1) {
            i12 = 2;
        } else if (i12 == 2) {
            i12 = 1;
        }
        boolean z10 = this.f7049E;
        if (i10 == 0) {
            i11 = 1;
        } else if (i11 == 1) {
            i11 = z10 ? 4 : 0;
        }
        m0 m0Var = this.f7053I;
        if (m0Var.f7292l == z6 && m0Var.n == i11 && m0Var.m == i12) {
            return;
        }
        this.f7053I = m0Var.e(i12, i11, z6);
        D0(false, false);
        b0 b0Var = this.f7093s;
        for (Y y6 = b0Var.f7164i; y6 != null; y6 = y6.m) {
            for (f3.t tVar : y6.f7123o.f44537c) {
                if (tVar != null) {
                    tVar.o(z6);
                }
            }
        }
        if (!r0()) {
            v0();
            B0();
            m0 m0Var2 = this.f7053I;
            if (m0Var2.f7294p) {
                this.f7053I = m0Var2.i(false);
            }
            b0Var.m(this.f7075Y);
            return;
        }
        int i13 = this.f7053I.f7285e;
        C2.K k10 = this.f7084h;
        if (i13 != 3) {
            if (i13 == 2) {
                k10.e(2);
            }
        } else {
            C0491i c0491i = this.f7089o;
            c0491i.f7245b = true;
            ((w0) c0491i.f7246c).f();
            t0();
            k10.e(2);
        }
    }

    public final boolean B(int i10, C1550C c1550c) {
        b0 b0Var = this.f7093s;
        Y y6 = b0Var.f7166k;
        if (y6 != null && y6.f7117g.f7125a.equals(c1550c)) {
            t0 t0Var = this.f7077a[i10];
            Y y10 = b0Var.f7166k;
            int i11 = t0Var.f7357d;
            boolean z5 = (i11 == 2 || i11 == 4) && t0Var.d(y10) == t0Var.f7354a;
            boolean z6 = t0Var.f7357d == 3 && t0Var.d(y10) == t0Var.f7356c;
            if (z5 || z6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v21, types: [c3.A, java.lang.Object] */
    public final void B0() {
        long j10;
        float f6;
        Y y6 = this.f7093s.f7164i;
        if (y6 == null) {
            return;
        }
        long h6 = y6.f7115e ? y6.f7111a.h() : -9223372036854775807L;
        if (h6 != -9223372036854775807L) {
            if (!y6.g()) {
                this.f7093s.n(y6);
                v(false);
                D();
            }
            R(h6, true);
            if (h6 != this.f7053I.f7297s) {
                m0 m0Var = this.f7053I;
                this.f7053I = z(m0Var.f7282b, h6, m0Var.f7283c, h6, true, 5);
            }
        } else {
            C0491i c0491i = this.f7089o;
            boolean z5 = y6 != this.f7093s.f7165j;
            w0 w0Var = (w0) c0491i.f7246c;
            AbstractC0483a abstractC0483a = (AbstractC0483a) c0491i.f7248e;
            if (abstractC0483a == null || abstractC0483a.m() || ((z5 && ((AbstractC0483a) c0491i.f7248e).f7142h != 2) || (!((AbstractC0483a) c0491i.f7248e).o() && (z5 || ((AbstractC0483a) c0491i.f7248e).l())))) {
                c0491i.f7244a = true;
                if (c0491i.f7245b) {
                    w0Var.f();
                }
            } else {
                X x10 = (X) c0491i.f7249f;
                x10.getClass();
                long d7 = x10.d();
                if (c0491i.f7244a) {
                    if (d7 >= w0Var.d()) {
                        c0491i.f7244a = false;
                        if (c0491i.f7245b) {
                            w0Var.f();
                        }
                    } else if (w0Var.f7373b) {
                        w0Var.b(w0Var.d());
                        w0Var.f7373b = false;
                    }
                }
                w0Var.b(d7);
                z2.H c2 = x10.c();
                if (!c2.equals((z2.H) w0Var.f7376e)) {
                    w0Var.e(c2);
                    ((Q) c0491i.f7247d).f7084h.a(16, c2).b();
                }
            }
            long d8 = c0491i.d();
            this.f7075Y = d8;
            long j11 = d8 - y6.f7124p;
            long j12 = this.f7053I.f7297s;
            if (!this.f7090p.isEmpty() && !this.f7053I.f7282b.b()) {
                if (this.f7062P0) {
                    this.f7062P0 = false;
                }
                m0 m0Var2 = this.f7053I;
                m0Var2.f7281a.b(m0Var2.f7282b.f23255a);
                int min = Math.min(this.f7060O0, this.f7090p.size());
                if (min > 0 && this.f7090p.get(min - 1) != null) {
                    throw new ClassCastException();
                }
                if (min < this.f7090p.size() && this.f7090p.get(min) != null) {
                    throw new ClassCastException();
                }
                this.f7060O0 = min;
            }
            if (this.f7089o.a()) {
                boolean z6 = !this.f7054J.f7033d;
                m0 m0Var3 = this.f7053I;
                this.f7053I = z(m0Var3.f7282b, j11, m0Var3.f7283c, j11, z6, 6);
            } else {
                m0 m0Var4 = this.f7053I;
                m0Var4.f7297s = j11;
                m0Var4.f7298t = SystemClock.elapsedRealtime();
            }
        }
        this.f7053I.f7295q = this.f7093s.f7167l.d();
        m0 m0Var5 = this.f7053I;
        m0Var5.f7296r = q(m0Var5.f7295q);
        m0 m0Var6 = this.f7053I;
        if (m0Var6.f7292l && m0Var6.f7285e == 3 && s0(m0Var6.f7281a, m0Var6.f7282b)) {
            m0 m0Var7 = this.f7053I;
            float f10 = 1.0f;
            if (m0Var7.f7293o.f58769a == 1.0f) {
                C0488f c0488f = this.u;
                long m = m(m0Var7.f7281a, m0Var7.f7282b.f23255a, m0Var7.f7297s);
                long j13 = this.f7053I.f7296r;
                if (c0488f.f7197c != -9223372036854775807L) {
                    long j14 = m - j13;
                    long j15 = c0488f.m;
                    if (j15 == -9223372036854775807L) {
                        c0488f.m = j14;
                        c0488f.n = 0L;
                    } else {
                        c0488f.m = Math.max(j14, (long) ((j14 * 9.999871E-4f) + (j15 * 0.999f)));
                        c0488f.n = (long) ((9.999871E-4f * Math.abs(j14 - r9)) + (c0488f.n * 0.999f));
                    }
                    if (c0488f.f7206l != -9223372036854775807L) {
                        j10 = 1000;
                        if (SystemClock.elapsedRealtime() - c0488f.f7206l < 1000) {
                            f10 = c0488f.f7205k;
                        }
                    } else {
                        j10 = 1000;
                    }
                    c0488f.f7206l = SystemClock.elapsedRealtime();
                    long j16 = (c0488f.n * 3) + c0488f.m;
                    if (c0488f.f7202h > j16) {
                        float Q7 = C2.P.Q(j10);
                        f6 = 1.0E-7f;
                        c0488f.f7202h = jc.g.I(j16, c0488f.f7199e, c0488f.f7202h - (((long) ((c0488f.f7205k - 1.0f) * Q7)) + ((long) ((c0488f.f7203i - 1.0f) * Q7))));
                    } else {
                        f6 = 1.0E-7f;
                        long k10 = C2.P.k(m - ((long) (Math.max(BitmapDescriptorFactory.HUE_RED, c0488f.f7205k - 1.0f) / 1.0E-7f)), c0488f.f7202h, j16);
                        c0488f.f7202h = k10;
                        long j17 = c0488f.f7201g;
                        if (j17 != -9223372036854775807L && k10 > j17) {
                            c0488f.f7202h = j17;
                        }
                    }
                    long j18 = m - c0488f.f7202h;
                    if (Math.abs(j18) < c0488f.f7195a) {
                        c0488f.f7205k = 1.0f;
                    } else {
                        c0488f.f7205k = C2.P.i((f6 * j18) + 1.0f, c0488f.f7204j, c0488f.f7203i);
                    }
                    f10 = c0488f.f7205k;
                }
                if (this.f7089o.c().f58769a != f10) {
                    z2.H h10 = new z2.H(f10, this.f7053I.f7293o.f58770b);
                    this.f7084h.d(16);
                    this.f7089o.e(h10);
                    y(this.f7053I.f7293o, this.f7089o.c().f58769a, false, false);
                }
            }
        }
    }

    public final boolean C() {
        Y y6 = this.f7093s.f7164i;
        long j10 = y6.f7117g.f7129e;
        if (y6.f7115e) {
            return j10 == -9223372036854775807L || this.f7053I.f7297s < j10 || !r0();
        }
        return false;
    }

    public final void C0(z2.Q q5, C1550C c1550c, z2.Q q10, C1550C c1550c2, long j10, boolean z5) {
        boolean s02 = s0(q5, c1550c);
        Object obj = c1550c.f23255a;
        if (!s02) {
            z2.H h6 = c1550c.b() ? z2.H.f58768d : this.f7053I.f7293o;
            C0491i c0491i = this.f7089o;
            if (c0491i.c().equals(h6)) {
                return;
            }
            this.f7084h.d(16);
            c0491i.e(h6);
            y(this.f7053I.f7293o, h6.f58769a, false, false);
            return;
        }
        z2.O o3 = this.f7088l;
        int i10 = q5.g(obj, o3).f58785c;
        z2.P p10 = this.f7087k;
        q5.n(i10, p10);
        C5394u c5394u = p10.f58801j;
        C0488f c0488f = this.u;
        c0488f.getClass();
        c0488f.f7197c = C2.P.Q(c5394u.f58959a);
        c0488f.f7200f = C2.P.Q(c5394u.f58960b);
        c0488f.f7201g = C2.P.Q(c5394u.f58961c);
        float f6 = c5394u.f58962d;
        if (f6 == -3.4028235E38f) {
            f6 = 0.97f;
        }
        c0488f.f7204j = f6;
        float f10 = c5394u.f58963e;
        if (f10 == -3.4028235E38f) {
            f10 = 1.03f;
        }
        c0488f.f7203i = f10;
        if (f6 == 1.0f && f10 == 1.0f) {
            c0488f.f7197c = -9223372036854775807L;
        }
        c0488f.a();
        if (j10 != -9223372036854775807L) {
            c0488f.f7198d = m(q5, obj, j10);
            c0488f.a();
            return;
        }
        if (!Objects.equals(!q10.p() ? q10.m(q10.g(c1550c2.f23255a, o3).f58785c, p10, 0L).f58792a : null, p10.f58792a) || z5) {
            c0488f.f7198d = -9223372036854775807L;
            c0488f.a();
        }
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21, types: [c3.g0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [c3.g0, java.lang.Object] */
    public final void D() {
        boolean b7;
        if (A(this.f7093s.f7167l)) {
            Y y6 = this.f7093s.f7167l;
            long q5 = q(!y6.f7115e ? 0L : y6.f7111a.d());
            Y y10 = this.f7093s.f7164i;
            long j10 = s0(this.f7053I.f7281a, y6.f7117g.f7125a) ? this.u.f7202h : -9223372036854775807L;
            J2.i iVar = this.f7096w;
            z2.Q q10 = this.f7053I.f7281a;
            C1550C c1550c = y6.f7117g.f7125a;
            float f6 = this.f7089o.c().f58769a;
            boolean z5 = this.f7053I.f7292l;
            T t9 = new T(iVar, q10, c1550c, q5, f6, this.f7058N, j10);
            b7 = ((C0490h) this.f7082f).b(t9);
            Y y11 = this.f7093s.f7164i;
            if (!b7 && y11.f7115e && q5 < 500000 && (this.m > 0 || this.n)) {
                y11.f7111a.u(this.f7053I.f7297s, false);
                b7 = ((C0490h) this.f7082f).b(t9);
            }
        } else {
            b7 = false;
        }
        this.f7061P = b7;
        if (b7) {
            Y y12 = this.f7093s.f7167l;
            y12.getClass();
            V v10 = new V();
            v10.f7105a = this.f7075Y - y12.f7124p;
            float f10 = this.f7089o.c().f58769a;
            P4.y.k(f10 > BitmapDescriptorFactory.HUE_RED || f10 == -3.4028235E38f);
            v10.f7106b = f10;
            long j11 = this.f7059O;
            P4.y.k(j11 >= 0 || j11 == -9223372036854775807L);
            v10.f7107c = j11;
            W w6 = new W(v10);
            P4.y.x(y12.m == null);
            y12.f7111a.c(w6);
        }
        w0();
    }

    public final void D0(boolean z5, boolean z6) {
        long j10;
        this.f7058N = z5;
        if (!z5 || z6) {
            j10 = -9223372036854775807L;
        } else {
            this.f7091q.getClass();
            j10 = SystemClock.elapsedRealtime();
        }
        this.f7059O = j10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [c3.A, c3.g0, java.lang.Object] */
    public final void E() {
        b0 b0Var = this.f7093s;
        b0Var.k();
        Y y6 = b0Var.m;
        if (y6 != null) {
            ?? r12 = y6.f7111a;
            if ((!y6.f7114d || y6.f7115e) && !r12.isLoading()) {
                z2.Q q5 = this.f7053I.f7281a;
                if (y6.f7115e) {
                    r12.s();
                }
                Iterator it = ((C0490h) this.f7082f).f7236q.values().iterator();
                while (it.hasNext()) {
                    if (((C0489g) it.next()).f7213b) {
                        return;
                    }
                }
                if (!y6.f7114d) {
                    long j10 = y6.f7117g.f7126b;
                    y6.f7114d = true;
                    r12.k(this, j10);
                    return;
                }
                V v10 = new V();
                v10.f7105a = this.f7075Y - y6.f7124p;
                float f6 = this.f7089o.c().f58769a;
                P4.y.k(f6 > BitmapDescriptorFactory.HUE_RED || f6 == -3.4028235E38f);
                v10.f7106b = f6;
                long j11 = this.f7059O;
                P4.y.k(j11 >= 0 || j11 == -9223372036854775807L);
                v10.f7107c = j11;
                W w6 = new W(v10);
                P4.y.x(y6.m == null);
                r12.c(w6);
            }
        }
    }

    public final void F() {
        N n = this.f7054J;
        m0 m0Var = this.f7053I;
        boolean z5 = n.f7030a | (n.f7031b != m0Var);
        n.f7030a = z5;
        n.f7031b = m0Var;
        if (z5) {
            I i10 = this.f7092r.f7371a;
            i10.f6995k.c(new Aa.c(10, i10, n));
            this.f7054J = new N(this.f7053I);
        }
    }

    public final void G(int i10) {
        t0 t0Var = this.f7077a[i10];
        try {
            Y y6 = this.f7093s.f7164i;
            y6.getClass();
            AbstractC0483a d7 = t0Var.d(y6);
            d7.getClass();
            c3.e0 e0Var = d7.f7143i;
            e0Var.getClass();
            e0Var.a();
        } catch (IOException | RuntimeException e10) {
            int i11 = t0Var.f7354a.f7136b;
            if (i11 != 3 && i11 != 5) {
                throw e10;
            }
            f3.x xVar = this.f7093s.f7164i.f7123o;
            AbstractC0209b.d("ExoPlayerImplInternal", "Disabling track due to error: " + androidx.media3.common.b.c(xVar.f44537c[i10].s()), e10);
            f3.x xVar2 = new f3.x((s0[]) xVar.f44536b.clone(), (f3.t[]) xVar.f44537c.clone(), xVar.f44538d, xVar.f44539e);
            xVar2.f44536b[i10] = null;
            xVar2.f44537c[i10] = null;
            h(i10);
            Y y10 = this.f7093s.f7164i;
            y10.a(xVar2, this.f7053I.f7297s, false, new boolean[y10.f7120j.length]);
        }
    }

    public final void H(final int i10, final boolean z5) {
        boolean[] zArr = this.f7079c;
        if (zArr[i10] != z5) {
            zArr[i10] = z5;
            this.f7098y.c(new Runnable() { // from class: I2.J
                @Override // java.lang.Runnable
                public final void run() {
                    Q q5 = Q.this;
                    J2.d dVar = q5.f7097x;
                    t0[] t0VarArr = q5.f7077a;
                    int i11 = i10;
                    int i12 = t0VarArr[i11].f7354a.f7136b;
                    J2.a k10 = dVar.k();
                    dVar.l(k10, 1033, new A0.x(k10, i11, i12, z5));
                }
            });
        }
    }

    public final void I() {
        w(this.f7094t.b(), true);
    }

    public final void J() {
        this.f7054J.a(1);
        throw null;
    }

    public final void K() {
        this.f7054J.a(1);
        P(false, false, false, true);
        C0490h c0490h = (C0490h) this.f7082f;
        ConcurrentHashMap concurrentHashMap = c0490h.f7236q;
        long id2 = Thread.currentThread().getId();
        long j10 = c0490h.f7237r;
        P4.y.w("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j10 == -1 || j10 == id2);
        c0490h.f7237r = id2;
        J2.i iVar = this.f7096w;
        C0489g c0489g = (C0489g) concurrentHashMap.get(iVar);
        if (c0489g == null) {
            C0489g c0489g2 = new C0489g();
            c0489g2.f7212a = 1;
            concurrentHashMap.put(iVar, c0489g2);
        } else {
            c0489g.f7212a++;
        }
        C0489g c0489g3 = (C0489g) concurrentHashMap.get(iVar);
        c0489g3.getClass();
        Integer num = (Integer) c0490h.f7235p.get(iVar.f8197a);
        int intValue = (num == null || num.intValue() == -1) ? c0490h.f7233l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        c0489g3.f7214c = intValue;
        c0489g3.f7213b = false;
        n0(this.f7053I.f7281a.p() ? 4 : 2);
        m0 m0Var = this.f7053I;
        boolean z5 = m0Var.f7292l;
        A0(this.f7045A.d(m0Var.f7285e, z5), m0Var.n, m0Var.m, z5);
        F2.F b7 = this.f7083g.b();
        l0 l0Var = this.f7094t;
        ArrayList arrayList = l0Var.f7269b;
        P4.y.x(!l0Var.f7278k);
        l0Var.f7279l = b7;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            k0 k0Var = (k0) arrayList.get(i10);
            l0Var.e(k0Var);
            l0Var.f7274g.add(k0Var);
        }
        l0Var.f7278k = true;
        this.f7084h.e(2);
    }

    public final void L(C0213f c0213f) {
        Eb.n nVar = this.f7085i;
        C2.K k10 = this.f7084h;
        try {
            P(true, false, true, false);
            M();
            U u = this.f7082f;
            J2.i iVar = this.f7096w;
            C0490h c0490h = (C0490h) u;
            ConcurrentHashMap concurrentHashMap = c0490h.f7236q;
            C0489g c0489g = (C0489g) concurrentHashMap.get(iVar);
            if (c0489g != null) {
                int i10 = c0489g.f7212a - 1;
                c0489g.f7212a = i10;
                if (i10 == 0) {
                    concurrentHashMap.remove(iVar);
                    c0490h.c();
                }
            }
            if (c0490h.f7236q.isEmpty()) {
                c0490h.f7237r = -1L;
            }
            A2.g gVar = this.f7045A;
            gVar.f536c = null;
            gVar.a();
            gVar.c(0);
            this.f7080d.a();
            n0(1);
        } finally {
            k10.f2281a.removeCallbacksAndMessages(null);
            nVar.a();
            c0213f.d();
        }
    }

    public final void M() {
        for (int i10 = 0; i10 < this.f7077a.length; i10++) {
            AbstractC0483a abstractC0483a = this.f7078b[i10];
            synchronized (abstractC0483a.f7135a) {
                abstractC0483a.f7150r = null;
            }
            t0 t0Var = this.f7077a[i10];
            AbstractC0483a abstractC0483a2 = t0Var.f7354a;
            P4.y.x(abstractC0483a2.f7142h == 0);
            abstractC0483a2.s();
            t0Var.f7358e = false;
            AbstractC0483a abstractC0483a3 = t0Var.f7356c;
            if (abstractC0483a3 != null) {
                P4.y.x(abstractC0483a3.f7142h == 0);
                abstractC0483a3.s();
                t0Var.f7359f = false;
            }
        }
    }

    public final void N(int i10, int i11, c3.h0 h0Var) {
        this.f7054J.a(1);
        l0 l0Var = this.f7094t;
        l0Var.getClass();
        P4.y.k(i10 >= 0 && i10 <= i11 && i11 <= l0Var.f7269b.size());
        l0Var.f7277j = h0Var;
        l0Var.g(i10, i11);
        w(l0Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.O():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void P(boolean r36, boolean r37, boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.P(boolean, boolean, boolean, boolean):void");
    }

    public final void Q() {
        Y y6 = this.f7093s.f7164i;
        this.f7057M = y6 != null && y6.f7117g.f7133i && this.f7056L;
    }

    public final void R(long j10, boolean z5) {
        Y y6 = this.f7093s.f7164i;
        long j11 = j10 + (y6 == null ? 1000000000000L : y6.f7124p);
        this.f7075Y = j11;
        ((w0) this.f7089o.f7246c).b(j11);
        for (t0 t0Var : this.f7077a) {
            long j12 = this.f7075Y;
            AbstractC0483a d7 = t0Var.d(y6);
            if (d7 != null) {
                d7.B(j12, false, z5);
            }
        }
        for (Y y10 = r0.f7164i; y10 != null; y10 = y10.m) {
            for (f3.t tVar : y10.f7123o.f44537c) {
                if (tVar != null) {
                    tVar.k();
                }
            }
        }
    }

    public final void S(z2.Q q5, z2.Q q10) {
        if (q5.p() && q10.p()) {
            return;
        }
        ArrayList arrayList = this.f7090p;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            A.B.u(arrayList.get(size));
            throw null;
        }
    }

    public final void V(long j10) {
        boolean z5 = this.f7049E;
        long j11 = f7044W0;
        if (z5) {
            this.f7048D.getClass();
            r2 = this.f7053I.f7285e != 3 ? j11 : 1000L;
            for (t0 t0Var : this.f7077a) {
                long j12 = this.f7075Y;
                long j13 = this.f7076Z;
                AbstractC0483a abstractC0483a = t0Var.f7356c;
                AbstractC0483a abstractC0483a2 = t0Var.f7354a;
                long i10 = t0.h(abstractC0483a2) ? abstractC0483a2.i(j12, j13) : Long.MAX_VALUE;
                if (abstractC0483a != null && abstractC0483a.f7142h != 0) {
                    i10 = Math.min(i10, abstractC0483a.i(j12, j13));
                }
                r2 = Math.min(r2, C2.P.e0(i10));
            }
            if (this.f7053I.m()) {
                Y y6 = this.f7093s.f7164i;
                if ((y6 != null ? y6.m : null) != null) {
                    if ((C2.P.Q(r2) * this.f7053I.f7293o.f58769a) + this.f7075Y >= r1.e()) {
                        r2 = Math.min(r2, j11);
                    }
                }
            }
        } else if (this.f7053I.f7285e != 3 || r0()) {
            r2 = j11;
        }
        this.f7084h.f2281a.sendEmptyMessageAtTime(2, j10 + r2);
    }

    public final void W(boolean z5) {
        C1550C c1550c = this.f7093s.f7164i.f7117g.f7125a;
        long Y10 = Y(c1550c, this.f7053I.f7297s, true, false);
        if (Y10 != this.f7053I.f7297s) {
            m0 m0Var = this.f7053I;
            this.f7053I = z(c1550c, Y10, m0Var.f7283c, m0Var.f7284d, z5, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:27|28|(20:(8:30|(1:114)(3:36|(1:40)|41)|42|(1:51)|49|50|19|20)(1:115)|59|60|(1:62)(1:91)|63|64|(1:66)(1:89)|67|68|69|70|71|72|73|74|75|76|18|19|20)|52|53|(4:97|98|(2:100|(1:108)(2:104|105))|110)|55|56|(1:58)(1:95)) */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Type inference failed for: r0v33, types: [c3.A, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(I2.P r19) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.X(I2.P):void");
    }

    /* JADX WARN: Type inference failed for: r10v14, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25, types: [c3.A, java.lang.Object] */
    public final long Y(C1550C c1550c, long j10, boolean z5, boolean z6) {
        b0 b0Var;
        v0();
        boolean z10 = true;
        D0(false, true);
        if (z6 || this.f7053I.f7285e == 3) {
            n0(2);
        }
        Y y6 = this.f7093s.f7164i;
        Y y10 = y6;
        while (y10 != null && !c1550c.equals(y10.f7117g.f7125a)) {
            y10 = y10.m;
        }
        if (z5 || y6 != y10 || (y10 != null && y10.f7124p + j10 < 0)) {
            for (int i10 = 0; i10 < this.f7077a.length; i10++) {
                h(i10);
            }
            this.f7070T0 = -9223372036854775807L;
            if (y10 != null) {
                while (true) {
                    b0Var = this.f7093s;
                    if (b0Var.f7164i == y10) {
                        break;
                    }
                    b0Var.a();
                }
                b0Var.n(y10);
                y10.f7124p = 1000000000000L;
                l(new boolean[this.f7077a.length], this.f7093s.f7165j.e());
                y10.f7118h = true;
            }
        }
        g();
        if (y10 != null) {
            this.f7093s.n(y10);
            if (!y10.f7115e) {
                y10.f7117g = y10.f7117g.b(j10);
            } else if (y10.f7116f) {
                if (this.f7049E) {
                    this.f7048D.getClass();
                    if (!this.f7053I.f7281a.p() && y10.f7117g.f7125a.equals(this.f7053I.f7282b)) {
                        long j11 = y10.f7124p + j10;
                        boolean z11 = true;
                        for (t0 t0Var : this.f7077a) {
                            if (t0Var.g()) {
                                AbstractC0483a d7 = t0Var.d(y10);
                                z11 &= d7 != null && d7.F(j11);
                            }
                        }
                        if (z11) {
                            ?? r10 = y10.f7111a;
                            long j12 = this.f7053I.f7297s;
                            v0 v0Var = v0.f7367c;
                            if (r10.b(j12, v0Var) == y10.f7111a.b(j10, v0Var)) {
                                z10 = false;
                            }
                        }
                    }
                }
                j10 = y10.f7111a.f(j10);
                y10.f7111a.u(j10 - this.m, this.n);
            }
            R(j10, z10);
            D();
        } else {
            this.f7093s.b();
            R(j10, true);
        }
        v(false);
        this.f7084h.e(2);
        return j10;
    }

    public final void Z(p0 p0Var) {
        p0Var.getClass();
        C2.K k10 = this.f7084h;
        if (p0Var.f7331e != this.f7086j) {
            k10.a(15, p0Var).b();
            return;
        }
        synchronized (p0Var) {
        }
        try {
            p0Var.f7327a.b(p0Var.f7329c, p0Var.f7330d);
            p0Var.a(true);
            int i10 = this.f7053I.f7285e;
            if (i10 == 3 || i10 == 2) {
                k10.e(2);
            }
        } catch (Throwable th2) {
            p0Var.a(true);
            throw th2;
        }
    }

    @Override // f3.w
    public final void a() {
        this.f7084h.e(10);
    }

    public final void a0(p0 p0Var) {
        Looper looper = p0Var.f7331e;
        if (looper.getThread().isAlive()) {
            this.f7091q.a(looper, null).c(new A2.b(this, p0Var));
        } else {
            AbstractC0209b.g("TAG", "Trying to send message on a dead thread.");
            p0Var.a(false);
        }
    }

    public final void b(M m, int i10) {
        this.f7054J.a(1);
        l0 l0Var = this.f7094t;
        if (i10 == -1) {
            i10 = l0Var.f7269b.size();
        }
        w(l0Var.a(i10, m.f7026a, m.f7027b), false);
    }

    public final void b0(C5379e c5379e, boolean z5) {
        f3.q qVar = (f3.q) this.f7080d;
        if (!qVar.f44523i.equals(c5379e)) {
            qVar.f44523i = c5379e;
            qVar.h();
        }
        if (!z5) {
            c5379e = null;
        }
        A2.g gVar = this.f7045A;
        if (!Objects.equals(gVar.f537d, c5379e)) {
            gVar.f537d = c5379e;
            int i10 = c5379e == null ? 0 : 1;
            gVar.f539f = i10;
            P4.y.j("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i10 == 1 || i10 == 0);
        }
        m0 m0Var = this.f7053I;
        boolean z6 = m0Var.f7292l;
        A0(gVar.d(m0Var.f7285e, z6), m0Var.n, m0Var.m, z6);
    }

    public final void c() {
        for (t0 t0Var : this.f7077a) {
            u0 u0Var = this.f7049E ? this.f7048D : null;
            t0Var.f7354a.b(18, u0Var);
            AbstractC0483a abstractC0483a = t0Var.f7356c;
            if (abstractC0483a != null) {
                abstractC0483a.b(18, u0Var);
            }
        }
    }

    public final void c0(boolean z5, C0213f c0213f) {
        if (this.f7067S != z5) {
            this.f7067S = z5;
            if (!z5) {
                for (t0 t0Var : this.f7077a) {
                    t0Var.k();
                }
            }
        }
        if (c0213f != null) {
            c0213f.d();
        }
    }

    @Override // i3.t
    public final void d(long j10, long j11, androidx.media3.common.b bVar, MediaFormat mediaFormat) {
        if (this.f7050F) {
            C2.K k10 = this.f7084h;
            k10.getClass();
            C2.J b7 = C2.K.b();
            b7.f2279a = k10.f2281a.obtainMessage(37);
            b7.b();
        }
    }

    public final void d0(M m) {
        this.f7054J.a(1);
        int i10 = m.f7028c;
        c3.h0 h0Var = m.f7027b;
        ArrayList arrayList = m.f7026a;
        if (i10 != -1) {
            this.f7074X = new P(new r0(arrayList, h0Var), m.f7028c, m.f7029d);
        }
        l0 l0Var = this.f7094t;
        ArrayList arrayList2 = l0Var.f7269b;
        l0Var.g(0, arrayList2.size());
        w(l0Var.a(arrayList2.size(), arrayList, h0Var), false);
    }

    public final boolean e() {
        if (!this.f7099z) {
            return false;
        }
        for (t0 t0Var : this.f7077a) {
            if (t0Var.f()) {
                return true;
            }
        }
        return false;
    }

    public final void e0(boolean z5) {
        this.f7056L = z5;
        Q();
        if (this.f7057M) {
            b0 b0Var = this.f7093s;
            if (b0Var.f7165j != b0Var.f7164i) {
                W(true);
                v(false);
            }
        }
    }

    public final void f() {
        O();
        W(true);
    }

    public final void f0(z2.H h6) {
        this.f7084h.d(16);
        C0491i c0491i = this.f7089o;
        c0491i.e(h6);
        z2.H c2 = c0491i.c();
        y(c2, c2.f58769a, true, true);
    }

    public final void g() {
        AbstractC0483a abstractC0483a;
        if (this.f7099z && e()) {
            for (t0 t0Var : this.f7077a) {
                int c2 = t0Var.c();
                if (t0Var.f()) {
                    int i10 = t0Var.f7357d;
                    boolean z5 = i10 == 4 || i10 == 2;
                    int i11 = i10 != 4 ? 0 : 1;
                    if (z5) {
                        abstractC0483a = t0Var.f7354a;
                    } else {
                        abstractC0483a = t0Var.f7356c;
                        abstractC0483a.getClass();
                    }
                    t0Var.a(abstractC0483a, this.f7089o);
                    t0Var.i(z5);
                    t0Var.f7357d = i11;
                }
                this.f7073W -= c2 - t0Var.c();
            }
            this.f7070T0 = -9223372036854775807L;
        }
    }

    public final void g0(C0498p c0498p) {
        this.f7068S0 = c0498p;
        z2.Q q5 = this.f7053I.f7281a;
        b0 b0Var = this.f7093s;
        b0Var.getClass();
        c0498p.getClass();
        if (b0Var.f7170q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b0Var.f7170q.size(); i10++) {
            ((Y) b0Var.f7170q.get(i10)).i();
        }
        b0Var.f7170q = arrayList;
        b0Var.m = null;
        b0Var.k();
    }

    public final void h(int i10) {
        t0[] t0VarArr = this.f7077a;
        int c2 = t0VarArr[i10].c();
        t0 t0Var = t0VarArr[i10];
        AbstractC0483a abstractC0483a = t0Var.f7354a;
        C0491i c0491i = this.f7089o;
        t0Var.a(abstractC0483a, c0491i);
        AbstractC0483a abstractC0483a2 = t0Var.f7356c;
        if (abstractC0483a2 != null) {
            boolean z5 = (abstractC0483a2.f7142h == 0 || t0Var.f7357d == 3) ? false : true;
            t0Var.a(abstractC0483a2, c0491i);
            t0Var.i(false);
            if (z5) {
                AbstractC0483a abstractC0483a3 = t0Var.f7354a;
                abstractC0483a2.getClass();
                abstractC0483a2.b(17, abstractC0483a3);
            }
        }
        t0Var.f7357d = 0;
        H(i10, false);
        this.f7073W -= c2;
    }

    public final void h0(int i10) {
        this.f7063Q = i10;
        z2.Q q5 = this.f7053I.f7281a;
        b0 b0Var = this.f7093s;
        b0Var.f7162g = i10;
        int r5 = b0Var.r(q5);
        if ((r5 & 1) != 0) {
            W(true);
        } else if ((r5 & 2) != 0) {
            g();
        }
        v(false);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10;
        Y y6;
        C1550C c1550c;
        Y y10;
        try {
            switch (message.what) {
                case 1:
                    boolean z5 = message.arg1 != 0;
                    int i11 = message.arg2;
                    this.f7054J.a(1);
                    A0(this.f7045A.d(this.f7053I.f7285e, z5), i11 >> 4, i11 & 15, z5);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    X((P) message.obj);
                    break;
                case 4:
                    f0((z2.H) message.obj);
                    break;
                case 5:
                    k0((v0) message.obj);
                    break;
                case 6:
                    u0(false, true);
                    break;
                case 7:
                    L((C0213f) message.obj);
                    return true;
                case 8:
                    x((InterfaceC1548A) message.obj);
                    break;
                case 9:
                    t((InterfaceC1548A) message.obj);
                    break;
                case 10:
                    O();
                    break;
                case 11:
                    h0(message.arg1);
                    break;
                case 12:
                    l0(message.arg1 != 0);
                    break;
                case 13:
                    c0(message.arg1 != 0, (C0213f) message.obj);
                    break;
                case 14:
                    Z((p0) message.obj);
                    break;
                case 15:
                    a0((p0) message.obj);
                    break;
                case 16:
                    z2.H h6 = (z2.H) message.obj;
                    y(h6, h6.f58769a, true, false);
                    break;
                case 17:
                    d0((M) message.obj);
                    break;
                case 18:
                    b((M) message.obj, message.arg1);
                    break;
                case 19:
                    A.B.u(message.obj);
                    J();
                    throw null;
                case 20:
                    N(message.arg1, message.arg2, (c3.h0) message.obj);
                    break;
                case 21:
                    m0((c3.h0) message.obj);
                    break;
                case 22:
                    I();
                    break;
                case 23:
                    e0(message.arg1 != 0);
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                default:
                    return false;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    f();
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    O();
                    W(true);
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    y0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    g0((C0498p) message.obj);
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    K();
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    Pair pair = (Pair) message.obj;
                    p0(pair.first, (C0213f) pair.second);
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    b0((C5379e) message.obj, message.arg1 != 0);
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    q0(((Float) message.obj).floatValue());
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    r(message.arg1);
                    break;
                case 34:
                    s();
                    break;
                case 35:
                    o0((i3.t) message.obj);
                    break;
                case 36:
                    i0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.f7050F = false;
                    P p10 = this.f7051G;
                    if (p10 != null) {
                        X(p10);
                        this.f7051G = null;
                        break;
                    }
                    break;
                case 38:
                    j0((u0) message.obj);
                    break;
            }
        } catch (F2.i e10) {
            u(e10, e10.f4826a);
        } catch (C0493k e11) {
            e = e11;
            int i12 = e.f7255c;
            b0 b0Var = this.f7093s;
            if (i12 == 1 && (y10 = b0Var.f7165j) != null && e.f7260h == null) {
                e = e.a(y10.f7117g.f7125a);
            }
            int i13 = e.f7255c;
            C2.K k10 = this.f7084h;
            if (i13 == 1 && (c1550c = e.f7260h) != null && B(e.f7257e, c1550c)) {
                this.f7071U0 = true;
                g();
                Y g8 = b0Var.g();
                Y y11 = b0Var.f7164i;
                if (y11 != g8) {
                    while (y11 != null) {
                        Y y12 = y11.m;
                        if (y12 == g8) {
                            break;
                        }
                        y11 = y12;
                    }
                }
                b0Var.n(y11);
                if (this.f7053I.f7285e != 4) {
                    D();
                    k10.e(2);
                }
            } else {
                C0493k c0493k = this.f7064Q0;
                if (c0493k != null) {
                    c0493k.addSuppressed(e);
                    e = this.f7064Q0;
                }
                if (e.f7255c == 1 && b0Var.f7164i != b0Var.f7165j) {
                    while (true) {
                        y6 = b0Var.f7164i;
                        if (y6 == b0Var.f7165j) {
                            break;
                        }
                        b0Var.a();
                    }
                    P4.y.p(y6);
                    F();
                    Z z6 = y6.f7117g;
                    C1550C c1550c2 = z6.f7125a;
                    long j10 = z6.f7126b;
                    this.f7053I = z(c1550c2, j10, z6.f7127c, j10, true, 0);
                }
                if (e.f7261i && (this.f7064Q0 == null || (i10 = e.f58766a) == 5004 || i10 == 5003)) {
                    AbstractC0209b.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.f7064Q0 == null) {
                        this.f7064Q0 = e;
                    }
                    C2.J a2 = k10.a(25, e);
                    Handler handler = k10.f2281a;
                    Message message2 = a2.f2279a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    a2.a();
                } else {
                    AbstractC0209b.d("ExoPlayerImplInternal", "Playback error", e);
                    u0(true, false);
                    this.f7053I = this.f7053I.f(e);
                }
            }
        } catch (O2.c e12) {
            u(e12, e12.f11044a);
        } catch (C1558b e13) {
            u(e13, 1002);
        } catch (z2.F e14) {
            boolean z10 = e14.f58764a;
            int i14 = e14.f58765b;
            if (i14 == 1) {
                r2 = z10 ? 3001 : 3003;
            } else if (i14 == 4) {
                r2 = z10 ? 3002 : 3004;
            }
            u(e14, r2);
        } catch (IOException e15) {
            u(e15, 2000);
        } catch (RuntimeException e16) {
            C0493k d7 = C0493k.d(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? ErrorCodes.PROTOCOL_EXCEPTION : 1000);
            AbstractC0209b.d("ExoPlayerImplInternal", "Playback error", d7);
            u0(true, false);
            this.f7053I = this.f7053I.f(d7);
        }
        F();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x023e, code lost:
    
        if (r6 >= r4.f7214c) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d6  */
    /* JADX WARN: Type inference failed for: r4v1, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19, types: [c3.A, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.i():void");
    }

    public final void i0(boolean z5) {
        if (!z5) {
            P p10 = this.f7051G;
            C2.K k10 = this.f7084h;
            if (p10 != null && this.f7050F && !k10.f2281a.hasMessages(37)) {
                this.f7052H++;
            }
            int i10 = this.f7052H;
            if (i10 > 0) {
                this.f7098y.c(new A2.b(this, i10));
            }
            this.f7052H = 0;
            this.f7050F = false;
            k10.d(37);
            P p11 = this.f7051G;
            if (p11 != null) {
                X(p11);
                this.f7051G = null;
                this.f7050F = false;
            }
        }
        this.f7049E = z5;
        c();
    }

    @Override // c3.f0
    public final void j(c3.g0 g0Var) {
        this.f7084h.a(9, (InterfaceC1548A) g0Var).b();
    }

    public final void j0(u0 u0Var) {
        this.f7048D = u0Var;
        c();
    }

    public final void k(Y y6, int i10, boolean z5, long j10) {
        t0 t0Var = this.f7077a[i10];
        boolean g8 = t0Var.g();
        AbstractC0483a abstractC0483a = t0Var.f7354a;
        if (g8) {
            return;
        }
        boolean z6 = y6 == this.f7093s.f7164i;
        f3.x xVar = y6.f7123o;
        s0 s0Var = xVar.f44536b[i10];
        f3.t tVar = xVar.f44537c[i10];
        boolean z10 = r0() && this.f7053I.f7285e == 3;
        boolean z11 = !z5 && z10;
        this.f7073W++;
        c3.e0 e0Var = y6.f7113c[i10];
        long j11 = y6.f7124p;
        C1550C c1550c = y6.f7117g.f7125a;
        AbstractC0483a abstractC0483a2 = t0Var.f7356c;
        int length = tVar != null ? tVar.length() : 0;
        androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[length];
        for (int i11 = 0; i11 < length; i11++) {
            tVar.getClass();
            bVarArr[i11] = tVar.e(i11);
        }
        int i12 = t0Var.f7357d;
        C0491i c0491i = this.f7089o;
        if (i12 == 0 || i12 == 2 || i12 == 4) {
            t0Var.f7358e = true;
            P4.y.x(abstractC0483a.f7142h == 0);
            abstractC0483a.f7138d = s0Var;
            abstractC0483a.f7149q = c1550c;
            abstractC0483a.f7142h = 1;
            abstractC0483a.q(z11, z6);
            abstractC0483a.A(bVarArr, e0Var, j10, j11, c1550c);
            abstractC0483a.B(j10, z11, true);
            c0491i.b(abstractC0483a);
        } else {
            t0Var.f7359f = true;
            abstractC0483a2.getClass();
            P4.y.x(abstractC0483a2.f7142h == 0);
            abstractC0483a2.f7138d = s0Var;
            abstractC0483a2.f7149q = c1550c;
            abstractC0483a2.f7142h = 1;
            abstractC0483a2.q(z11, z6);
            abstractC0483a2.A(bVarArr, e0Var, j10, j11, c1550c);
            abstractC0483a2.B(j10, z11, true);
            c0491i.b(abstractC0483a2);
        }
        L l10 = new L(this);
        AbstractC0483a d7 = t0Var.d(y6);
        d7.getClass();
        d7.b(11, l10);
        if (z10 && z6) {
            t0Var.m();
        }
    }

    public final void k0(v0 v0Var) {
        this.f7047C = v0Var;
    }

    public final void l(boolean[] zArr, long j10) {
        t0[] t0VarArr;
        long j11;
        Y y6 = this.f7093s.f7165j;
        f3.x xVar = y6.f7123o;
        int i10 = 0;
        while (true) {
            t0VarArr = this.f7077a;
            if (i10 >= t0VarArr.length) {
                break;
            }
            if (!xVar.b(i10)) {
                t0VarArr[i10].k();
            }
            i10++;
        }
        int i11 = 0;
        while (i11 < t0VarArr.length) {
            if (xVar.b(i11) && t0VarArr[i11].d(y6) == null) {
                j11 = j10;
                k(y6, i11, zArr[i11], j11);
            } else {
                j11 = j10;
            }
            i11++;
            j10 = j11;
        }
    }

    public final void l0(boolean z5) {
        this.f7065R = z5;
        z2.Q q5 = this.f7053I.f7281a;
        b0 b0Var = this.f7093s;
        b0Var.f7163h = z5;
        int r5 = b0Var.r(q5);
        if ((r5 & 1) != 0) {
            W(true);
        } else if ((r5 & 2) != 0) {
            g();
        }
        v(false);
    }

    public final long m(z2.Q q5, Object obj, long j10) {
        z2.O o3 = this.f7088l;
        int i10 = q5.g(obj, o3).f58785c;
        z2.P p10 = this.f7087k;
        q5.n(i10, p10);
        if (p10.f58797f != -9223372036854775807L && p10.a() && p10.f58800i) {
            return C2.P.Q(C2.P.D(p10.f58798g) - p10.f58797f) - (j10 + o3.f58787e);
        }
        return -9223372036854775807L;
    }

    public final void m0(c3.h0 h0Var) {
        this.f7054J.a(1);
        l0 l0Var = this.f7094t;
        int size = l0Var.f7269b.size();
        if (h0Var.f23453b.length != size) {
            h0Var = new c3.h0(new Random(h0Var.f23452a.nextLong())).a(size);
        }
        l0Var.f7277j = h0Var;
        w(l0Var.b(), false);
    }

    public final long n(Y y6) {
        if (y6 == null) {
            return 0L;
        }
        long j10 = y6.f7124p;
        if (!y6.f7115e) {
            return j10;
        }
        int i10 = 0;
        while (true) {
            t0[] t0VarArr = this.f7077a;
            if (i10 >= t0VarArr.length) {
                return j10;
            }
            if (t0VarArr[i10].d(y6) != null) {
                AbstractC0483a d7 = t0VarArr[i10].d(y6);
                Objects.requireNonNull(d7);
                long j11 = d7.m;
                if (j11 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j10 = Math.max(j11, j10);
            }
            i10++;
        }
    }

    public final void n0(int i10) {
        m0 m0Var = this.f7053I;
        if (m0Var.f7285e != i10) {
            if (i10 != 2) {
                this.f7066R0 = -9223372036854775807L;
            }
            if (i10 != 3 && m0Var.f7294p) {
                this.f7053I = m0Var.i(false);
            }
            this.f7053I = this.f7053I.h(i10);
        }
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        this.f7084h.a(8, interfaceC1548A).b();
    }

    public final void o0(i3.t tVar) {
        for (t0 t0Var : this.f7077a) {
            AbstractC0483a abstractC0483a = t0Var.f7354a;
            int i10 = abstractC0483a.f7136b;
            if (i10 == 2 || i10 == 4) {
                abstractC0483a.b(7, tVar);
                AbstractC0483a abstractC0483a2 = t0Var.f7356c;
                if (abstractC0483a2 != null) {
                    abstractC0483a2.b(7, tVar);
                }
            }
        }
    }

    public final Pair p(z2.Q q5) {
        long j10 = 0;
        if (q5.p()) {
            return Pair.create(m0.u, 0L);
        }
        int a2 = q5.a(this.f7065R);
        Pair i10 = q5.i(this.f7087k, this.f7088l, a2, -9223372036854775807L);
        C1550C p10 = this.f7093s.p(q5, i10.first, 0L);
        long longValue = ((Long) i10.second).longValue();
        if (p10.b()) {
            Object obj = p10.f23255a;
            z2.O o3 = this.f7088l;
            q5.g(obj, o3);
            if (p10.f23257c == o3.e(p10.f23256b)) {
                o3.f58789g.getClass();
            }
        } else {
            j10 = longValue;
        }
        return Pair.create(p10, Long.valueOf(j10));
    }

    public final void p0(Object obj, C0213f c0213f) {
        for (t0 t0Var : this.f7077a) {
            AbstractC0483a abstractC0483a = t0Var.f7354a;
            if (abstractC0483a.f7136b == 2) {
                int i10 = t0Var.f7357d;
                if (i10 == 4 || i10 == 1) {
                    AbstractC0483a abstractC0483a2 = t0Var.f7356c;
                    abstractC0483a2.getClass();
                    abstractC0483a2.b(1, obj);
                } else {
                    abstractC0483a.b(1, obj);
                }
            }
        }
        int i11 = this.f7053I.f7285e;
        if (i11 == 3 || i11 == 2) {
            this.f7084h.e(2);
        }
        if (c0213f != null) {
            c0213f.d();
        }
    }

    public final long q(long j10) {
        Y y6 = this.f7093s.f7167l;
        if (y6 == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.f7075Y - y6.f7124p));
    }

    public final void q0(float f6) {
        this.V0 = f6;
        float f10 = f6 * this.f7045A.f540g;
        for (t0 t0Var : this.f7077a) {
            AbstractC0483a abstractC0483a = t0Var.f7354a;
            if (abstractC0483a.f7136b == 1) {
                abstractC0483a.b(2, Float.valueOf(f10));
                AbstractC0483a abstractC0483a2 = t0Var.f7356c;
                if (abstractC0483a2 != null) {
                    abstractC0483a2.b(2, Float.valueOf(f10));
                }
            }
        }
    }

    public final void r(int i10) {
        m0 m0Var = this.f7053I;
        A0(i10, m0Var.n, m0Var.m, m0Var.f7292l);
    }

    public final boolean r0() {
        m0 m0Var = this.f7053I;
        return m0Var.f7292l && m0Var.n == 0;
    }

    public final void s() {
        q0(this.V0);
    }

    public final boolean s0(z2.Q q5, C1550C c1550c) {
        if (c1550c.b() || q5.p()) {
            return false;
        }
        int i10 = q5.g(c1550c.f23255a, this.f7088l).f58785c;
        z2.P p10 = this.f7087k;
        q5.n(i10, p10);
        return p10.a() && p10.f58800i && p10.f58797f != -9223372036854775807L;
    }

    public final void t(InterfaceC1548A interfaceC1548A) {
        b0 b0Var = this.f7093s;
        Y y6 = b0Var.f7167l;
        if (y6 != null && y6.f7111a == interfaceC1548A) {
            b0Var.m(this.f7075Y);
            D();
            return;
        }
        Y y10 = b0Var.m;
        if (y10 == null || y10.f7111a != interfaceC1548A) {
            return;
        }
        E();
    }

    public final void t0() {
        Y y6 = this.f7093s.f7164i;
        if (y6 == null) {
            return;
        }
        f3.x xVar = y6.f7123o;
        int i10 = 0;
        while (true) {
            t0[] t0VarArr = this.f7077a;
            if (i10 >= t0VarArr.length) {
                return;
            }
            if (xVar.b(i10)) {
                t0VarArr[i10].m();
            }
            i10++;
        }
    }

    public final void u(IOException iOException, int i10) {
        C0493k c2 = C0493k.c(iOException, i10);
        Y y6 = this.f7093s.f7164i;
        if (y6 != null) {
            c2 = c2.a(y6.f7117g.f7125a);
        }
        AbstractC0209b.d("ExoPlayerImplInternal", "Playback error", c2);
        u0(false, false);
        this.f7053I = this.f7053I.f(c2);
    }

    public final void u0(boolean z5, boolean z6) {
        P(z5 || !this.f7067S, false, true, false);
        this.f7054J.a(z6 ? 1 : 0);
        C0490h c0490h = (C0490h) this.f7082f;
        ConcurrentHashMap concurrentHashMap = c0490h.f7236q;
        J2.i iVar = this.f7096w;
        C0489g c0489g = (C0489g) concurrentHashMap.get(iVar);
        if (c0489g != null) {
            int i10 = c0489g.f7212a - 1;
            c0489g.f7212a = i10;
            if (i10 == 0) {
                concurrentHashMap.remove(iVar);
                c0490h.c();
            }
        }
        this.f7045A.d(1, this.f7053I.f7292l);
        n0(1);
    }

    public final void v(boolean z5) {
        Y y6 = this.f7093s.f7167l;
        C1550C c1550c = y6 == null ? this.f7053I.f7282b : y6.f7117g.f7125a;
        boolean equals = this.f7053I.f7291k.equals(c1550c);
        if (!equals) {
            this.f7053I = this.f7053I.c(c1550c);
        }
        m0 m0Var = this.f7053I;
        m0Var.f7295q = y6 == null ? m0Var.f7297s : y6.d();
        m0 m0Var2 = this.f7053I;
        m0Var2.f7296r = q(m0Var2.f7295q);
        if ((!equals || z5) && y6 != null && y6.f7115e) {
            x0(y6.f7117g.f7125a, y6.f7123o);
        }
    }

    public final void v0() {
        C0491i c0491i = this.f7089o;
        c0491i.f7245b = false;
        w0 w0Var = (w0) c0491i.f7246c;
        if (w0Var.f7373b) {
            w0Var.b(w0Var.d());
            w0Var.f7373b = false;
        }
        for (t0 t0Var : this.f7077a) {
            AbstractC0483a abstractC0483a = t0Var.f7356c;
            AbstractC0483a abstractC0483a2 = t0Var.f7354a;
            if (t0.h(abstractC0483a2)) {
                t0.b(abstractC0483a2);
            }
            if (abstractC0483a != null && abstractC0483a.f7142h != 0) {
                t0.b(abstractC0483a);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:123|124|(1:126)(1:163)|127|(5:(12:132|133|134|135|136|137|138|139|140|141|142|(2:144|145)(2:146|(1:148)))|140|141|142|(0)(0))|161|134|135|136|137|138|139) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(4:123|124|(1:126)(1:163)|127)|(5:(12:132|133|134|135|136|137|138|139|140|141|142|(2:144|145)(2:146|(1:148)))|140|141|142|(0)(0))|161|134|135|136|137|138|139) */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0360, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0361, code lost:
    
        r8 = r44;
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0365, code lost:
    
        r22 = r12;
        r12 = 0;
        r20 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x036b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x036c, code lost:
    
        r8 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x036e, code lost:
    
        r24 = r5;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0457, code lost:
    
        r6 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x04c3, code lost:
    
        r43.f7074X = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0488, code lost:
    
        r9 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x048e, code lost:
    
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x049c, code lost:
    
        r10 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x04a2, code lost:
    
        r10 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0490, code lost:
    
        r7 = r43.f7053I.f7284d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0459, code lost:
    
        r6 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0351 A[Catch: all -> 0x034c, TryCatch #9 {all -> 0x034c, blocks: (B:145:0x0348, B:146:0x0351, B:148:0x0357, B:66:0x0374, B:100:0x0382, B:102:0x0388, B:104:0x0392, B:106:0x039f), top: B:64:0x030b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0476 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03c7  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v7, types: [long] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v10 */
    /* JADX WARN: Type inference failed for: r20v16 */
    /* JADX WARN: Type inference failed for: r20v20 */
    /* JADX WARN: Type inference failed for: r20v23 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v9 */
    /* JADX WARN: Type inference failed for: r2v33, types: [I2.b0] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v21, types: [z2.Q] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(z2.Q r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.w(z2.Q, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [c3.g0, java.lang.Object] */
    public final void w0() {
        Y y6 = this.f7093s.f7167l;
        boolean z5 = this.f7061P || (y6 != null && y6.f7111a.isLoading());
        m0 m0Var = this.f7053I;
        if (z5 != m0Var.f7287g) {
            this.f7053I = m0Var.b(z5);
        }
    }

    public final void x(InterfaceC1548A interfaceC1548A) {
        Y y6;
        b0 b0Var = this.f7093s;
        Y y10 = b0Var.f7167l;
        C0491i c0491i = this.f7089o;
        if (y10 != null && y10.f7111a == interfaceC1548A) {
            y10.getClass();
            if (!y10.f7115e) {
                float f6 = c0491i.c().f58769a;
                m0 m0Var = this.f7053I;
                y10.f(f6, m0Var.f7281a, m0Var.f7292l);
            }
            x0(y10.f7117g.f7125a, y10.f7123o);
            if (y10 == b0Var.f7164i) {
                R(y10.f7117g.f7126b, true);
                l(new boolean[this.f7077a.length], b0Var.f7165j.e());
                y10.f7118h = true;
                m0 m0Var2 = this.f7053I;
                C1550C c1550c = m0Var2.f7282b;
                long j10 = y10.f7117g.f7126b;
                this.f7053I = z(c1550c, j10, m0Var2.f7283c, j10, false, 5);
            }
            D();
            return;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= b0Var.f7170q.size()) {
                y6 = null;
                break;
            }
            y6 = (Y) b0Var.f7170q.get(i10);
            if (y6.f7111a == interfaceC1548A) {
                break;
            } else {
                i10++;
            }
        }
        if (y6 != null) {
            P4.y.x(true ^ y6.f7115e);
            float f10 = c0491i.c().f58769a;
            m0 m0Var3 = this.f7053I;
            y6.f(f10, m0Var3.f7281a, m0Var3.f7292l);
            Y y11 = b0Var.m;
            if (y11 == null || y11.f7111a != interfaceC1548A) {
                return;
            }
            E();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0(c3.C1550C r10, f3.x r11) {
        /*
            r9 = this;
            I2.b0 r0 = r9.f7093s
            I2.Y r0 = r0.f7167l
            r0.getClass()
            long r1 = r0.d()
            r9.q(r1)
            I2.m0 r1 = r9.f7053I
            z2.Q r1 = r1.f7281a
            I2.Z r0 = r0.f7117g
            c3.C r0 = r0.f7125a
            boolean r0 = r9.s0(r1, r0)
            if (r0 == 0) goto L20
            I2.f r0 = r9.u
            long r0 = r0.f7202h
        L20:
            I2.m0 r0 = r9.f7053I
            z2.Q r0 = r0.f7281a
            I2.i r1 = r9.f7089o
            z2.H r1 = r1.c()
            float r1 = r1.f58769a
            I2.m0 r1 = r9.f7053I
            boolean r1 = r1.f7292l
            f3.t[] r11 = r11.f44537c
            I2.U r1 = r9.f7082f
            I2.h r1 = (I2.C0490h) r1
            r1.getClass()
            hd.N r2 = r1.f7235p
            J2.i r3 = r9.f7096w
            java.lang.String r4 = r3.f8197a
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            r4 = -1
            if (r2 == 0) goto L53
            int r5 = r2.intValue()
            if (r5 == r4) goto L53
            int r2 = r2.intValue()
            goto L55
        L53:
            int r2 = r1.f7233l
        L55:
            java.util.concurrent.ConcurrentHashMap r5 = r1.f7236q
            java.lang.Object r3 = r5.get(r3)
            I2.g r3 = (I2.C0489g) r3
            r3.getClass()
            if (r2 != r4) goto Lc9
            java.lang.Object r10 = r10.f23255a
            z2.O r2 = r1.f7223b
            z2.O r10 = r0.g(r10, r2)
            int r10 = r10.f58785c
            z2.P r2 = r1.f7222a
            r4 = 0
            z2.P r10 = r0.m(r10, r2, r4)
            z2.y r10 = r10.f58794c
            z2.v r10 = r10.f58972b
            r0 = 0
            if (r10 != 0) goto L7d
        L7b:
            r10 = r0
            goto L92
        L7d:
            android.net.Uri r10 = r10.f58964a
            java.lang.String r10 = r10.getScheme()
            boolean r2 = android.text.TextUtils.isEmpty(r10)
            if (r2 != 0) goto L91
            hd.l0 r2 = I2.C0490h.f7221s
            boolean r10 = r2.contains(r10)
            if (r10 == 0) goto L7b
        L91:
            r10 = 1
        L92:
            int r2 = r11.length
            r4 = r0
            r5 = r4
        L95:
            r6 = 13107200(0xc80000, float:1.8367099E-38)
            if (r4 >= r2) goto Lc3
            r7 = r11[r4]
            if (r7 == 0) goto Lc0
            z2.S r7 = r7.n()
            int r7 = r7.f58809c
            r8 = 131072(0x20000, float:1.83671E-40)
            switch(r7) {
                case -2: goto Lbe;
                case -1: goto Lbf;
                case 0: goto Lbb;
                case 1: goto Lbf;
                case 2: goto Lb3;
                case 3: goto Lae;
                case 4: goto Lb0;
                case 5: goto Lae;
                case 6: goto Lae;
                default: goto La8;
            }
        La8:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            r10.<init>()
            throw r10
        Lae:
            r6 = r8
            goto Lbf
        Lb0:
            r6 = 26214400(0x1900000, float:5.2897246E-38)
            goto Lbf
        Lb3:
            if (r10 == 0) goto Lb8
            r6 = 19660800(0x12c0000, float:3.159141E-38)
            goto Lbf
        Lb8:
            r6 = 131072000(0x7d00000, float:3.1296362E-34)
            goto Lbf
        Lbb:
            r6 = 144310272(0x89a0000, float:9.268538E-34)
            goto Lbf
        Lbe:
            r6 = r0
        Lbf:
            int r5 = r5 + r6
        Lc0:
            int r4 = r4 + 1
            goto L95
        Lc3:
            r10 = 210239488(0xc880000, float:2.0954118E-31)
            int r2 = C2.P.j(r5, r6, r10)
        Lc9:
            r3.f7214c = r2
            r1.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.x0(c3.C, f3.x):void");
    }

    public final void y(z2.H h6, float f6, boolean z5, boolean z6) {
        int i10;
        if (z5) {
            if (z6) {
                this.f7054J.a(1);
            }
            this.f7053I = this.f7053I.g(h6);
        }
        float f10 = h6.f58769a;
        Y y6 = this.f7093s.f7164i;
        while (true) {
            i10 = 0;
            if (y6 == null) {
                break;
            }
            f3.t[] tVarArr = y6.f7123o.f44537c;
            int length = tVarArr.length;
            while (i10 < length) {
                f3.t tVar = tVarArr[i10];
                if (tVar != null) {
                    tVar.i(f10);
                }
                i10++;
            }
            y6 = y6.m;
        }
        t0[] t0VarArr = this.f7077a;
        int length2 = t0VarArr.length;
        while (i10 < length2) {
            t0 t0Var = t0VarArr[i10];
            float f11 = h6.f58769a;
            t0Var.f7354a.C(f6, f11);
            AbstractC0483a abstractC0483a = t0Var.f7356c;
            if (abstractC0483a != null) {
                abstractC0483a.C(f6, f11);
            }
            i10++;
        }
    }

    public final void y0(int i10, int i11, List list) {
        this.f7054J.a(1);
        l0 l0Var = this.f7094t;
        l0Var.getClass();
        ArrayList arrayList = l0Var.f7269b;
        P4.y.k(i10 >= 0 && i10 <= i11 && i11 <= arrayList.size());
        P4.y.k(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            ((k0) arrayList.get(i12)).f7262a.w((C5398y) list.get(i12 - i10));
        }
        w(l0Var.b(), false);
    }

    public final m0 z(C1550C c1550c, long j10, long j11, long j12, boolean z5, int i10) {
        hd.l0 l0Var;
        boolean z6;
        this.f7062P0 = (!this.f7062P0 && j10 == this.f7053I.f7297s && c1550c.equals(this.f7053I.f7282b)) ? false : true;
        Q();
        m0 m0Var = this.f7053I;
        c3.n0 n0Var = m0Var.f7288h;
        f3.x xVar = m0Var.f7289i;
        List list = m0Var.f7290j;
        if (this.f7094t.f7278k) {
            Y y6 = this.f7093s.f7164i;
            n0Var = y6 == null ? c3.n0.f23488d : y6.n;
            xVar = y6 == null ? this.f7081e : y6.f7123o;
            f3.t[] tVarArr = xVar.f44537c;
            hd.E e10 = new hd.E(4);
            boolean z10 = false;
            for (f3.t tVar : tVarArr) {
                if (tVar != null) {
                    z2.D d7 = tVar.e(0).f21808l;
                    if (d7 == null) {
                        e10.b(new z2.D(new InterfaceC5374C[0]));
                    } else {
                        e10.b(d7);
                        z10 = true;
                    }
                }
            }
            if (z10) {
                l0Var = e10.g();
            } else {
                hd.F f6 = hd.J.f46228b;
                l0Var = hd.l0.f46302e;
            }
            list = l0Var;
            if (y6 != null) {
                Z z11 = y6.f7117g;
                if (z11.f7127c != j11) {
                    y6.f7117g = z11.a(j11);
                }
            }
            t0[] t0VarArr = this.f7077a;
            b0 b0Var = this.f7093s;
            Y y10 = b0Var.f7164i;
            if (y10 == b0Var.f7165j && y10 != null) {
                f3.x xVar2 = y10.f7123o;
                int i11 = 0;
                boolean z12 = false;
                while (true) {
                    if (i11 >= t0VarArr.length) {
                        z6 = true;
                        break;
                    }
                    if (xVar2.b(i11)) {
                        if (t0VarArr[i11].f7354a.f7136b != 1) {
                            z6 = false;
                            break;
                        }
                        if (xVar2.f44536b[i11].f7350a != 0) {
                            z12 = true;
                        }
                    }
                    i11++;
                }
                boolean z13 = z12 && z6;
                if (z13 != this.f7072V) {
                    this.f7072V = z13;
                    if (!z13 && this.f7053I.f7294p) {
                        this.f7084h.e(2);
                    }
                }
            }
        } else if (!c1550c.equals(m0Var.f7282b)) {
            n0Var = c3.n0.f23488d;
            xVar = this.f7081e;
            list = hd.l0.f46302e;
        }
        c3.n0 n0Var2 = n0Var;
        f3.x xVar3 = xVar;
        List list2 = list;
        if (z5) {
            N n = this.f7054J;
            if (!n.f7033d || n.f7034e == 5) {
                n.f7030a = true;
                n.f7033d = true;
                n.f7034e = i10;
            } else {
                P4.y.k(i10 == 5);
            }
        }
        m0 m0Var2 = this.f7053I;
        return m0Var2.d(c1550c, j10, j11, j12, q(m0Var2.f7295q), n0Var2, xVar3, list2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0298, code lost:
    
        if (((long) ((r3.e() - r23.f7075Y) / r23.f7089o.c().f58769a)) > 10000000) goto L255;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0232  */
    /* JADX WARN: Type inference failed for: r1v49, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v58, types: [c3.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [c3.A, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0() {
        /*
            Method dump skipped, instructions count: 1504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.Q.z0():void");
    }
}
