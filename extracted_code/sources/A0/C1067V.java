package a0;

import P.D0;
import P.E0;
import P.h0;
import P.y0;
import S0.AbstractC0882q;
import T0.InterfaceC0922p0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.C2830a;
import d1.C2836g;
import d1.C2843n;
import e1.C3168q;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import r0.AbstractC4681f;
import z0.C5364b;

/* renamed from: a0.V, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1067V {

    /* renamed from: A, reason: collision with root package name */
    public boolean f19480A;

    /* renamed from: a, reason: collision with root package name */
    public final D0 f19481a;

    /* renamed from: d, reason: collision with root package name */
    public P.Z f19484d;

    /* renamed from: f, reason: collision with root package name */
    public Function0 f19486f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC0922p0 f19487g;

    /* renamed from: h, reason: collision with root package name */
    public dl.G f19488h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1084m f19489i;

    /* renamed from: j, reason: collision with root package name */
    public I0.a f19490j;

    /* renamed from: k, reason: collision with root package name */
    public y0.q f19491k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC3475b0 f19492l;
    public final InterfaceC3475b0 m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public d1.L f19493o;

    /* renamed from: p, reason: collision with root package name */
    public long f19494p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC3475b0 f19495q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC3475b0 f19496r;

    /* renamed from: s, reason: collision with root package name */
    public int f19497s;

    /* renamed from: t, reason: collision with root package name */
    public i1.w f19498t;
    public R6.p u;

    /* renamed from: v, reason: collision with root package name */
    public d1.L f19499v;

    /* renamed from: w, reason: collision with root package name */
    public final InterfaceC3475b0 f19500w;

    /* renamed from: x, reason: collision with root package name */
    public final P2.u f19501x;

    /* renamed from: y, reason: collision with root package name */
    public final C1063Q f19502y;

    /* renamed from: z, reason: collision with root package name */
    public final R6.p f19503z;

    /* renamed from: b, reason: collision with root package name */
    public i1.q f19482b = E0.f11624a;

    /* renamed from: c, reason: collision with root package name */
    public Function1 f19483c = new W4.p(11);

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f19485e = androidx.compose.runtime.d.j(new i1.w(7, 0, (String) null));

    public C1067V(D0 d02) {
        this.f19481a = d02;
        Boolean bool = Boolean.TRUE;
        this.f19492l = androidx.compose.runtime.d.j(bool);
        this.m = androidx.compose.runtime.d.j(bool);
        this.n = 0L;
        this.f19494p = 0L;
        this.f19495q = androidx.compose.runtime.d.j(null);
        this.f19496r = androidx.compose.runtime.d.j(null);
        this.f19497s = -1;
        this.f19498t = new i1.w(7, 0L, (String) null);
        this.f19500w = androidx.compose.runtime.d.j(null);
        this.f19501x = new P2.u(23, (char) 0);
        this.f19502y = new C1063Q(this);
        this.f19503z = new R6.p(this);
    }

    public static final void a(C1067V c1067v, d1.L l10) {
        C2836g n;
        String str;
        dl.G g8;
        if (l10 == null) {
            return;
        }
        long j10 = l10.f41647a;
        InterfaceC1084m interfaceC1084m = c1067v.f19489i;
        if (interfaceC1084m == null || (n = c1067v.n()) == null || (str = n.f41673b) == null) {
            return;
        }
        i1.q qVar = c1067v.f19482b;
        long b7 = d1.D.b(qVar.r((int) (j10 >> 32)), qVar.r((int) (j10 & 4294967295L)));
        if (str.length() <= 0 || d1.L.c(b7) || (g8 = c1067v.f19488h) == null) {
            return;
        }
        dl.J.x(g8, null, null, new C1064S(interfaceC1084m, str, b7, l10, c1067v, qVar, (Continuation) null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(a0.C1067V r10, Cj.c r11) {
        /*
            boolean r0 = r11 instanceof a0.C1065T
            if (r0 == 0) goto L13
            r0 = r11
            a0.T r0 = (a0.C1065T) r0
            int r1 = r0.f19476l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19476l = r1
            goto L18
        L13:
            a0.T r0 = new a0.T
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f19474j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f19476l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r11)
            goto L8e
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.a(r11)
            d1.g r11 = r10.n()
            if (r11 == 0) goto L8e
            java.lang.String r8 = r11.f41673b
            if (r8 == 0) goto L8e
            d1.L r11 = r10.f19499v
            if (r11 == 0) goto L8e
            long r4 = r11.f41647a
            a0.m r11 = r10.f19489i
            if (r11 == 0) goto L8e
            i1.q r2 = r10.f19482b
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            int r2 = r2.r(r6)
            i1.q r10 = r10.f19482b
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r4 = (int) r4
            int r10 = r10.r(r4)
            long r5 = d1.D.b(r2, r10)
            r0.f19476l = r3
            r7 = r11
            a0.q r7 = (a0.C1088q) r7
            int r10 = r8.length()
            if (r10 != 0) goto L70
            goto L76
        L70:
            boolean r10 = d1.L.c(r5)
            if (r10 == 0) goto L79
        L76:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            goto L8b
        L79:
            D.d r4 = new D.d
            r9 = 0
            r4.<init>(r5, r7, r8, r9)
            Aj.k r10 = r7.f19574a
            a0.o r11 = new a0.o
            r2 = 0
            r11.<init>(r7, r4, r2)
            java.lang.Object r10 = dl.J.C(r10, r11, r0)
        L8b:
            if (r10 != r1) goto L8e
            return r1
        L8e:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1067V.b(a0.V, Cj.c):java.lang.Object");
    }

    public static final void c(C1067V c1067v, C5364b c5364b) {
        ((H0) c1067v.f19496r).setValue(c5364b);
    }

    public static final void d(C1067V c1067v, P.N n) {
        ((H0) c1067v.f19495q).setValue(n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x012d, code lost:
    
        if (r5.f19587b == r8.f19587b) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0156, code lost:
    
        r6 = ((d1.J) r2.f749e).f41635a.f41625a.f41673b;
        r7 = (a0.C1093v) r9.f13781c;
        r9 = r9.f13780b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0166, code lost:
    
        if (r7 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x016c, code lost:
    
        if (r6.length() != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0170, code lost:
    
        r6 = ((d1.J) r2.f749e).f41635a.f41625a.f41673b;
        r10 = r2.f746b;
        r11 = r6.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0181, code lost:
    
        if (r10 != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0183, code lost:
    
        r6 = P.W.q(0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0188, code lost:
    
        if (r9 == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x018a, code lost:
    
        r2 = a0.C1093v.a(r4, Mj.a.r(r5, r2, r6), null, true, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0195, code lost:
    
        r2 = a0.C1093v.a(r4, null, Mj.a.r(r8, r2, r6), false, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01a2, code lost:
    
        if (r10 != r11) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01a4, code lost:
    
        r6 = P.W.t(r11, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01a8, code lost:
    
        if (r9 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01aa, code lost:
    
        r2 = a0.C1093v.a(r4, Mj.a.r(r5, r2, r6), null, false, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01b4, code lost:
    
        r2 = a0.C1093v.a(r4, null, Mj.a.r(r8, r2, r6), true, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01bf, code lost:
    
        if (r7.f19591c != true) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01c1, code lost:
    
        r14 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01c6, code lost:
    
        if ((r9 ^ r14) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01c8, code lost:
    
        r6 = P.W.t(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01d1, code lost:
    
        if (r9 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01d3, code lost:
    
        r2 = a0.C1093v.a(r4, Mj.a.r(r5, r2, r6), null, r14, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01dd, code lost:
    
        r2 = a0.C1093v.a(r4, null, Mj.a.r(r8, r2, r6), r14, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01cd, code lost:
    
        r6 = P.W.q(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01c3, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0152, code lost:
    
        if (((d1.J) r2.f749e).f41635a.f41625a.f41673b.length() != (r6 ? r8 : r5).f19587b) goto L108;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long e(a0.C1067V r22, i1.w r23, long r24, boolean r26, boolean r27, Sd.a r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1067V.e(a0.V, i1.w, long, boolean, boolean, Sd.a, boolean):long");
    }

    public static i1.w g(C2836g c2836g, long j10) {
        return new i1.w(c2836g, j10, (d1.L) null);
    }

    public final dl.E0 f(boolean z5) {
        dl.G g8 = this.f19488h;
        if (g8 != null) {
            return dl.J.x(g8, null, dl.H.f42935d, new C1060N(this, z5, (Continuation) null), 1);
        }
        return null;
    }

    public final void h() {
        dl.G g8 = this.f19488h;
        if (g8 != null) {
            dl.J.x(g8, null, dl.H.f42935d, new C1062P(this, null, 0), 1);
        }
    }

    public final void i(C5364b c5364b) {
        if (!d1.L.c(o().f46638b)) {
            P.Z z5 = this.f19484d;
            y0 d7 = z5 != null ? z5.d() : null;
            int e10 = (c5364b == null || d7 == null) ? d1.L.e(o().f46638b) : this.f19482b.o(d7.b(c5364b.f58658a, true));
            i1.w a2 = i1.w.a(o(), null, d1.D.b(e10, e10), 5);
            this.f19483c.invoke(a2);
            this.f19499v = new d1.L(a2.f46638b);
        }
        r((c5364b == null || o().f46637a.f41673b.length() <= 0) ? P.O.f11680a : P.O.f11682c);
        u(false);
    }

    public final void j(boolean z5) {
        y0.q qVar;
        P.Z z6 = this.f19484d;
        if (z6 != null && !z6.b() && (qVar = this.f19491k) != null) {
            y0.q.b(qVar);
        }
        this.f19498t = o();
        u(z5);
        r(P.O.f11681b);
    }

    public final C5364b k() {
        return (C5364b) ((H0) this.f19496r).getValue();
    }

    public final boolean l() {
        return ((Boolean) ((H0) this.m).getValue()).booleanValue();
    }

    public final long m(boolean z5) {
        y0 d7;
        long j10;
        P.Z z6 = this.f19484d;
        if (z6 == null || (d7 = z6.d()) == null) {
            return 9205357640488583168L;
        }
        d1.J j11 = d7.f11994a;
        C2843n c2843n = j11.f41636b;
        C2836g n = n();
        if (n == null) {
            return 9205357640488583168L;
        }
        if (!Intrinsics.areEqual(n.f41673b, j11.f41635a.f41625a.f41673b)) {
            return 9205357640488583168L;
        }
        i1.w o3 = o();
        if (z5) {
            long j12 = o3.f46638b;
            int i10 = d1.L.f41646c;
            j10 = j12 >> 32;
        } else {
            long j13 = o3.f46638b;
            int i11 = d1.L.f41646c;
            j10 = j13 & 4294967295L;
        }
        int r5 = this.f19482b.r((int) j10);
        boolean g8 = d1.L.g(o().f46638b);
        long j14 = j11.f41637c;
        if (c2843n.d(r5) >= c2843n.f41694f) {
            return 9205357640488583168L;
        }
        boolean z10 = j11.a(((!z5 || g8) && (z5 || !g8)) ? Math.max(r5 + (-1), 0) : r5) == j11.g(r5);
        ArrayList arrayList = c2843n.f41696h;
        c2843n.l(r5);
        d1.p pVar = (d1.p) arrayList.get(r5 == ((C2836g) c2843n.f41689a.f9360b).f41673b.length() ? CollectionsKt.O(arrayList) : d1.D.d(r5, arrayList));
        C2830a c2830a = pVar.f41699a;
        int d8 = pVar.d(r5);
        C3168q c3168q = c2830a.f41657d;
        return (Float.floatToRawIntBits(androidx.room.I.T(c2843n.b(r9), BitmapDescriptorFactory.HUE_RED, (int) (j14 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(androidx.room.I.T(z10 ? c3168q.h(d8, false) : c3168q.i(d8, false), BitmapDescriptorFactory.HUE_RED, (int) (j14 >> 32))) << 32);
    }

    public final C2836g n() {
        h0 h0Var;
        P.Z z5 = this.f19484d;
        if (z5 == null || (h0Var = z5.f11750a) == null) {
            return null;
        }
        return h0Var.f11828a;
    }

    public final i1.w o() {
        return (i1.w) ((H0) this.f19485e).getValue();
    }

    public final void p() {
        dl.E0 e02;
        V.f fVar = (V.f) this.f19501x.f12196b;
        if (fVar == null || (e02 = fVar.u) == null) {
            return;
        }
        e02.b(null);
        fVar.u = null;
    }

    public final void q() {
        dl.G g8 = this.f19488h;
        if (g8 != null) {
            dl.J.x(g8, null, dl.H.f42935d, new C1062P(this, null, 1), 1);
        }
    }

    public final void r(P.O o3) {
        P.Z z5 = this.f19484d;
        if (z5 != null) {
            if (z5.a() == o3) {
                z5 = null;
            }
            if (z5 != null) {
                ((H0) z5.f11760k).setValue(o3);
            }
        }
    }

    public final void s() {
        P.Z z5;
        W.f fVar;
        AbstractC4681f j10 = C4430a.j();
        Continuation continuation = null;
        Function1 e10 = j10 != null ? j10.e() : null;
        AbstractC4681f n = C4430a.n(j10);
        try {
            if (l() && ((z5 = this.f19484d) == null || ((Boolean) ((H0) z5.f11764q).getValue()).booleanValue())) {
                Unit unit = Unit.INSTANCE;
                C4430a.r(j10, n, e10);
                V.f fVar2 = (V.f) this.f19501x.f12196b;
                if (fVar2 == null) {
                    H.b.d("ToolbarRequester is not initialized.");
                    throw new KotlinNothingValueException();
                }
                if (fVar2.n) {
                    dl.E0 e02 = fVar2.u;
                    if ((e02 == null || !e02.i()) && (fVar = (W.f) AbstractC0882q.e(fVar2, W.g.f17212b)) != null) {
                        fVar2.u = dl.J.x(fVar2.y0(), null, dl.H.f42935d, new A.F(fVar2, fVar, continuation, 15), 1);
                    }
                }
            }
        } finally {
            C4430a.r(j10, n, e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(Cj.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof a0.C1066U
            if (r0 == 0) goto L13
            r0 = r5
            a0.U r0 = (a0.C1066U) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            a0.U r0 = new a0.U
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f19478k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            a0.V r0 = r0.f19477j
            kotlin.ResultKt.a(r5)
            goto L48
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.a(r5)
            T0.p0 r5 = r4.f19487g
            if (r5 == 0) goto L4b
            r0.f19477j = r4
            r0.m = r3
            T0.h r5 = (T0.C0905h) r5
            T0.o0 r5 = r5.a()
            if (r5 != r1) goto L47
            return r1
        L47:
            r0 = r4
        L48:
            T0.o0 r5 = (T0.C0920o0) r5
            goto L4d
        L4b:
            r5 = 0
            r0 = r4
        L4d:
            h0.b0 r0 = r0.f19500w
            h0.H0 r0 = (h0.H0) r0
            r0.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.C1067V.t(Cj.c):java.lang.Object");
    }

    public final void u(boolean z5) {
        P.Z z6 = this.f19484d;
        if (z6 != null) {
            ((H0) z6.f11761l).setValue(Boolean.valueOf(z5));
        }
        if (z5) {
            s();
        } else {
            p();
        }
    }
}
