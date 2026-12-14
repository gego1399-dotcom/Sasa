package h0;

import S0.C0889y;
import android.os.Trace;
import com.google.android.gms.internal.identity.C2111q;
import i0.C3624A;
import i0.C3626a;
import i0.C3627b;
import i0.C3628c;
import i0.C3630e;
import i0.C3637l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import s0.AbstractC4762e;
import s0.AbstractC4764g;
import s0.C4761d;
import s0.C4767j;
import y.C5247E;
import y.C5248F;
import y.C5252J;
import y.C5253K;
import y.C5255M;

/* renamed from: h0.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3507s implements InterfaceC3500o {

    /* renamed from: A, reason: collision with root package name */
    public int f45907A;

    /* renamed from: B, reason: collision with root package name */
    public int f45908B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f45909C;

    /* renamed from: D, reason: collision with root package name */
    public final r f45910D;

    /* renamed from: E, reason: collision with root package name */
    public final ArrayList f45911E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f45912F;

    /* renamed from: G, reason: collision with root package name */
    public w0 f45913G;

    /* renamed from: H, reason: collision with root package name */
    public x0 f45914H;

    /* renamed from: I, reason: collision with root package name */
    public A0 f45915I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f45916J;

    /* renamed from: K, reason: collision with root package name */
    public InterfaceC3489i0 f45917K;

    /* renamed from: L, reason: collision with root package name */
    public C3626a f45918L;

    /* renamed from: M, reason: collision with root package name */
    public final C3627b f45919M;

    /* renamed from: N, reason: collision with root package name */
    public C3472a f45920N;

    /* renamed from: O, reason: collision with root package name */
    public C3628c f45921O;

    /* renamed from: P, reason: collision with root package name */
    public K2.D f45922P;

    /* renamed from: Q, reason: collision with root package name */
    public final C4761d f45923Q;

    /* renamed from: R, reason: collision with root package name */
    public final Aj.k f45924R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f45925S;

    /* renamed from: T, reason: collision with root package name */
    public long f45926T;

    /* renamed from: U, reason: collision with root package name */
    public C3512x f45927U;

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f45928a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3510v f45929b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f45930c;

    /* renamed from: d, reason: collision with root package name */
    public final C5255M f45931d;

    /* renamed from: e, reason: collision with root package name */
    public final C3626a f45932e;

    /* renamed from: f, reason: collision with root package name */
    public final C3626a f45933f;

    /* renamed from: g, reason: collision with root package name */
    public final C2111q f45934g;

    /* renamed from: h, reason: collision with root package name */
    public final C3513y f45935h;

    /* renamed from: j, reason: collision with root package name */
    public C3487h0 f45937j;

    /* renamed from: k, reason: collision with root package name */
    public int f45938k;

    /* renamed from: l, reason: collision with root package name */
    public int f45939l;
    public int m;

    /* renamed from: o, reason: collision with root package name */
    public int[] f45940o;

    /* renamed from: p, reason: collision with root package name */
    public y.x f45941p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f45942q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f45943r;

    /* renamed from: v, reason: collision with root package name */
    public y.z f45946v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f45947w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f45949y;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f45936i = new ArrayList();
    public final C0889y n = new C0889y();

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f45944s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final C0889y f45945t = new C0889y();
    public InterfaceC3489i0 u = p0.f.f53791d;

    /* renamed from: x, reason: collision with root package name */
    public final C0889y f45948x = new C0889y();

    /* renamed from: z, reason: collision with root package name */
    public int f45950z = -1;

    public C3507s(com.google.android.gms.auth.api.signin.internal.i iVar, AbstractC3510v abstractC3510v, x0 x0Var, C5255M c5255m, C3626a c3626a, C3626a c3626a2, C2111q c2111q, C3513y c3513y) {
        this.f45928a = iVar;
        this.f45929b = abstractC3510v;
        this.f45930c = x0Var;
        this.f45931d = c5255m;
        this.f45932e = c3626a;
        this.f45933f = c3626a2;
        this.f45934g = c2111q;
        this.f45935h = c3513y;
        this.f45909C = abstractC3510v.f() || abstractC3510v.d();
        this.f45910D = new r(0, this);
        this.f45911E = new ArrayList();
        w0 r5 = x0Var.r();
        r5.c();
        this.f45913G = r5;
        x0 x0Var2 = new x0();
        if (abstractC3510v.f()) {
            x0Var2.n();
        }
        if (abstractC3510v.d()) {
            x0Var2.f45989k = new y.z();
        }
        this.f45914H = x0Var2;
        A0 s6 = x0Var2.s();
        s6.e(true);
        this.f45915I = s6;
        this.f45919M = new C3627b(this, c3626a);
        w0 r6 = this.f45914H.r();
        try {
            C3472a a2 = r6.a(0);
            r6.c();
            this.f45920N = a2;
            this.f45921O = new C3628c();
            this.f45923Q = new C4761d(this);
            Aj.k j10 = abstractC3510v.j();
            Aj.k y6 = y();
            this.f45924R = j10.plus(y6 == null ? Aj.l.f841a : y6);
        } catch (Throwable th2) {
            r6.c();
            throw th2;
        }
    }

    public static final int M(C3507s c3507s, int i10, boolean z5, int i11) {
        w0 w0Var = c3507s.f45913G;
        if (w0Var.j(i10)) {
            int i12 = w0Var.i(i10);
            Object p10 = w0Var.p(i10, w0Var.f45967b);
            if (i12 == 206 && Intrinsics.areEqual(p10, AbstractC3508t.f45955e)) {
                Object h6 = w0Var.h(i10, 0);
                C3504q c3504q = h6 instanceof C3504q ? (C3504q) h6 : null;
                if (c3504q != null) {
                    for (C3507s c3507s2 : c3504q.f45878a.f20863e) {
                        x0 x0Var = c3507s2.f45930c;
                        if (x0Var.f45980b > 0 && (x0Var.f45979a[1] & 67108864) != 0) {
                            C3513y c3513y = c3507s2.f45935h;
                            synchronized (c3513y.f45993d) {
                                c3513y.p();
                                C5252J c5252j = c3513y.n;
                                c3513y.n = Ol.l.q();
                                try {
                                    c3513y.f46008v.c0(c5252j);
                                    Unit unit = Unit.INSTANCE;
                                } finally {
                                }
                            }
                            C3626a c3626a = new C3626a();
                            c3507s2.f45918L = c3626a;
                            w0 r5 = c3507s2.f45930c.r();
                            try {
                                c3507s2.f45913G = r5;
                                C3627b c3627b = c3507s2.f45919M;
                                C3626a c3626a2 = c3627b.f46530b;
                                try {
                                    c3627b.f46530b = c3626a;
                                    c3507s2.L(0);
                                    C3627b c3627b2 = c3507s2.f45919M;
                                    c3627b2.b();
                                    if (c3627b2.f46531c) {
                                        c3627b2.f46530b.f46528a.V(i0.C.f46512d);
                                        if (c3627b2.f46531c) {
                                            c3627b2.d(false);
                                            c3627b2.d(false);
                                            c3627b2.f46530b.f46528a.V(i0.m.f46552d);
                                            c3627b2.f46531c = false;
                                        }
                                    }
                                } finally {
                                }
                            } finally {
                                r5.c();
                            }
                        }
                        c3507s.f45929b.q(c3507s2.f45935h);
                    }
                }
                return w0Var.o(i10);
            }
            if (!w0Var.l(i10)) {
                return w0Var.o(i10);
            }
        } else if (w0Var.d(i10)) {
            int i13 = w0Var.f45967b[(i10 * 5) + 3] + i10;
            int i14 = 0;
            for (int i15 = i10 + 1; i15 < i13; i15 += w0Var.f45967b[(i15 * 5) + 3]) {
                boolean l10 = w0Var.l(i15);
                if (l10) {
                    c3507s.f45919M.c();
                    C3627b c3627b3 = c3507s.f45919M;
                    Object n = w0Var.n(i15);
                    c3627b3.c();
                    c3627b3.f46536h.add(n);
                }
                i14 += M(c3507s, i15, l10 || z5, l10 ? 0 : i11 + i14);
                if (l10) {
                    c3507s.f45919M.c();
                    c3507s.f45919M.a();
                }
            }
            if (!w0Var.l(i10)) {
                return i14;
            }
        } else if (!w0Var.l(i10)) {
            return w0Var.o(i10);
        }
        return 1;
    }

    public final void A(ArrayList arrayList) {
        C3626a c3626a = this.f45933f;
        C3627b c3627b = this.f45919M;
        C3626a c3626a2 = c3627b.f46530b;
        try {
            c3627b.f46530b = c3626a;
            c3626a.f46528a.V(C3624A.f46510d);
            if (arrayList.size() <= 0) {
                c3627b.f46530b.f46528a.V(i0.n.f46553d);
                c3627b.f46534f = 0;
            } else {
                Pair pair = (Pair) arrayList.get(0);
                AbstractC3473a0 abstractC3473a0 = (AbstractC3473a0) pair.f50799a;
                abstractC3473a0.getClass();
                throw null;
            }
        } finally {
            c3627b.f46530b = c3626a2;
        }
    }

    public final void B(InterfaceC3489i0 interfaceC3489i0, Object obj) {
        U(126665345, null);
        C();
        h0(obj);
        long j10 = this.f45926T;
        try {
            this.f45926T = 126665345;
            if (this.f45925S) {
                A0.y(this.f45915I);
            }
            boolean z5 = (this.f45925S || Intrinsics.areEqual(this.f45913G.f(), interfaceC3489i0)) ? false : true;
            if (z5) {
                I(interfaceC3489i0);
            }
            R(AbstractC3508t.f45953c, 202, interfaceC3489i0, 0);
            this.f45917K = null;
            boolean z6 = this.f45947w;
            this.f45947w = z5;
            p0.h.c(this, new C4557b(true, 316014703, new I.F(4, obj)));
            this.f45947w = z6;
        } finally {
        }
    }

    public final Object C() {
        boolean z5 = this.f45925S;
        W w6 = C3498n.f45850a;
        if (!z5) {
            Object m = this.f45913G.m();
            if (!this.f45949y || (m instanceof C3504q)) {
                return m;
            }
        } else if (this.f45943r) {
            AbstractC3508t.c("A call to createNode(), emitNode() or useNode() expected");
            return w6;
        }
        return w6;
    }

    public final List D() {
        AbstractC3510v abstractC3510v = this.f45929b;
        InterfaceC3509u h6 = abstractC3510v.h();
        C3513y c3513y = h6 != null ? (C3513y) h6 : null;
        if (c3513y == null) {
            return CollectionsKt.emptyList();
        }
        x0 x0Var = c3513y.f45995f;
        w0 r5 = x0Var.r();
        try {
            Integer e10 = q1.o.e(r5, abstractC3510v, 0, r5.f45968c);
            if (e10 == null) {
                return CollectionsKt.emptyList();
            }
            try {
                return q1.o.h(x0Var.r(), e10.intValue(), 0);
            } finally {
            }
        } finally {
        }
    }

    public final int E(int i10) {
        int q5 = this.f45913G.q(i10) + 1;
        int i11 = 0;
        while (q5 < i10) {
            if (!this.f45913G.k(q5)) {
                i11++;
            }
            q5 += z0.a(q5, this.f45913G.f45967b);
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r10 == null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(h0.C3513y r9, h0.C3513y r10, java.lang.Integer r11, java.util.List r12, kotlin.jvm.functions.Function0 r13) {
        /*
            r8 = this;
            boolean r0 = r8.f45912F
            int r1 = r8.f45938k
            r2 = 1
            r8.f45912F = r2     // Catch: java.lang.Throwable -> L27
            r2 = 0
            r8.f45938k = r2     // Catch: java.lang.Throwable -> L27
            r3 = r12
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L27
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L27
            r4 = r2
        L12:
            r5 = 0
            if (r4 >= r3) goto L2f
            java.lang.Object r6 = r12.get(r4)     // Catch: java.lang.Throwable -> L27
            kotlin.Pair r6 = (kotlin.Pair) r6     // Catch: java.lang.Throwable -> L27
            java.lang.Object r7 = r6.f50799a     // Catch: java.lang.Throwable -> L27
            h0.m0 r7 = (h0.C3497m0) r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r6 = r6.f50800b     // Catch: java.lang.Throwable -> L27
            if (r6 == 0) goto L29
            r8.b0(r7, r6)     // Catch: java.lang.Throwable -> L27
            goto L2c
        L27:
            r9 = move-exception
            goto L65
        L29:
            r8.b0(r7, r5)     // Catch: java.lang.Throwable -> L27
        L2c:
            int r4 = r4 + 1
            goto L12
        L2f:
            if (r9 == 0) goto L5c
            if (r11 == 0) goto L38
            int r11 = r11.intValue()     // Catch: java.lang.Throwable -> L27
            goto L39
        L38:
            r11 = -1
        L39:
            if (r10 == 0) goto L56
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r9)     // Catch: java.lang.Throwable -> L27
            if (r12 != 0) goto L56
            if (r11 < 0) goto L56
            r9.f46005r = r10     // Catch: java.lang.Throwable -> L27
            r9.f46006s = r11     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L50
            r9.f46005r = r5     // Catch: java.lang.Throwable -> L27
            r9.f46006s = r2     // Catch: java.lang.Throwable -> L27
            goto L5a
        L50:
            r10 = move-exception
            r9.f46005r = r5     // Catch: java.lang.Throwable -> L27
            r9.f46006s = r2     // Catch: java.lang.Throwable -> L27
            throw r10     // Catch: java.lang.Throwable -> L27
        L56:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L5a:
            if (r10 != 0) goto L60
        L5c:
            java.lang.Object r10 = r13.invoke()     // Catch: java.lang.Throwable -> L27
        L60:
            r8.f45912F = r0
            r8.f45938k = r1
            return r10
        L65:
            r8.f45912F = r0
            r8.f45938k = r1
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.F(h0.y, h0.y, java.lang.Integer, java.util.List, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r3.f45753b < r5) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G() {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.G():void");
    }

    public final void H() {
        int i10;
        L(this.f45913G.f45972g);
        C3627b c3627b = this.f45919M;
        c3627b.d(false);
        C0889y c0889y = c3627b.f46532d;
        C3507s c3507s = c3627b.f46529a;
        w0 w0Var = c3507s.f45913G;
        if (w0Var.f45968c > 0 && c0889y.a(-2) != (i10 = w0Var.f45974i)) {
            if (!c3627b.f46531c && c3627b.f46533e) {
                c3627b.d(false);
                c3627b.f46530b.f46528a.V(i0.q.f46556d);
                c3627b.f46531c = true;
            }
            if (i10 > 0) {
                C3472a a2 = w0Var.a(i10);
                c0889y.c(i10);
                c3627b.d(false);
                i0.L l10 = c3627b.f46530b.f46528a;
                l10.V(i0.p.f46555d);
                Rj.J.M(l10, 0, a2);
                c3627b.f46531c = true;
            }
        }
        c3627b.f46530b.f46528a.V(i0.y.f46568d);
        int i11 = c3627b.f46534f;
        w0 w0Var2 = c3507s.f45913G;
        c3627b.f46534f = w0Var2.f45967b[(w0Var2.f45972g * 5) + 3] + i11;
    }

    public final void I(InterfaceC3489i0 interfaceC3489i0) {
        y.z zVar = this.f45946v;
        if (zVar == null) {
            zVar = new y.z();
            this.f45946v = zVar;
        }
        zVar.h(this.f45913G.f45972g, interfaceC3489i0);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(int r7, int r8, int r9) {
        /*
            r6 = this;
            h0.w0 r0 = r6.f45913G
            if (r7 != r8) goto L5
            goto L1a
        L5:
            if (r7 == r9) goto L6b
            if (r8 != r9) goto Lb
            goto L6b
        Lb:
            int r1 = r0.q(r7)
            if (r1 != r8) goto L14
            r9 = r8
            goto L6b
        L14:
            int r1 = r0.q(r8)
            if (r1 != r7) goto L1c
        L1a:
            r9 = r7
            goto L6b
        L1c:
            int r1 = r0.q(r7)
            int r2 = r0.q(r8)
            if (r1 != r2) goto L2b
            int r9 = r0.q(r7)
            goto L6b
        L2b:
            r1 = 0
            r2 = r7
            r3 = r1
        L2e:
            if (r2 <= 0) goto L39
            if (r2 == r9) goto L39
            int r2 = r0.q(r2)
            int r3 = r3 + 1
            goto L2e
        L39:
            r2 = r8
            r4 = r1
        L3b:
            if (r2 <= 0) goto L46
            if (r2 == r9) goto L46
            int r2 = r0.q(r2)
            int r4 = r4 + 1
            goto L3b
        L46:
            int r9 = r3 - r4
            r5 = r7
            r2 = r1
        L4a:
            if (r2 >= r9) goto L53
            int r5 = r0.q(r5)
            int r2 = r2 + 1
            goto L4a
        L53:
            int r4 = r4 - r3
            r9 = r8
        L55:
            if (r1 >= r4) goto L5e
            int r9 = r0.q(r9)
            int r1 = r1 + 1
            goto L55
        L5e:
            r1 = r9
            r9 = r5
        L60:
            if (r9 == r1) goto L6b
            int r9 = r0.q(r9)
            int r1 = r0.q(r1)
            goto L60
        L6b:
            if (r7 <= 0) goto L7f
            if (r7 == r9) goto L7f
            boolean r1 = r0.l(r7)
            if (r1 == 0) goto L7a
            i0.b r1 = r6.f45919M
            r1.a()
        L7a:
            int r7 = r0.q(r7)
            goto L6b
        L7f:
            r6.o(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.J(int, int, int):void");
    }

    public final Object K() {
        boolean z5 = this.f45925S;
        W w6 = C3498n.f45850a;
        if (!z5) {
            Object m = this.f45913G.m();
            if (!this.f45949y || (m instanceof C3504q)) {
                return m instanceof t0 ? ((t0) m).f45957a : m;
            }
        } else if (this.f45943r) {
            AbstractC3508t.c("A call to createNode(), emitNode() or useNode() expected");
            return w6;
        }
        return w6;
    }

    public final void L(int i10) {
        boolean l10 = this.f45913G.l(i10);
        C3627b c3627b = this.f45919M;
        if (l10) {
            c3627b.c();
            Object n = this.f45913G.n(i10);
            c3627b.c();
            c3627b.f46536h.add(n);
        }
        M(this, i10, l10, 0);
        c3627b.c();
        if (l10) {
            c3627b.a();
        }
    }

    public final boolean N(int i10, boolean z5) {
        if ((i10 & 1) == 0 && (this.f45925S || this.f45949y)) {
            K2.D d7 = this.f45922P;
            if (d7 != null && w() != null) {
                d7.getClass();
            }
        } else if (!z5 && z()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.O():void");
    }

    public final void P() {
        w0 w0Var = this.f45913G;
        int i10 = w0Var.f45974i;
        this.f45939l = i10 >= 0 ? w0Var.f45967b[(i10 * 5) + 1] & 67108863 : 0;
        w0Var.t();
    }

    public final void Q() {
        if (this.f45939l != 0) {
            AbstractC3508t.c("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.f45925S) {
            return;
        }
        C3497m0 w6 = w();
        if (w6 != null) {
            int i10 = w6.f45844b;
            if ((i10 & 128) == 0) {
                w6.f45844b = i10 | 16;
            }
        }
        if (this.f45944s.isEmpty()) {
            P();
        } else {
            G();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R(java.lang.Object r29, int r30, java.lang.Object r31, int r32) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.R(java.lang.Object, int, java.lang.Object, int):void");
    }

    public final void S() {
        R(null, -127, null, 0);
    }

    public final void T(int i10, C3479d0 c3479d0) {
        R(c3479d0, i10, null, 0);
    }

    public final void U(int i10, Object obj) {
        R(obj, i10, null, 0);
    }

    public final void V(Object obj, boolean z5) {
        if (z5) {
            w0 w0Var = this.f45913G;
            if (w0Var.f45976k <= 0) {
                if ((w0Var.f45967b[(w0Var.f45972g * 5) + 1] & 1073741824) == 0) {
                    AbstractC3491j0.a("Expected a node group");
                }
                w0Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.f45913G.f() != obj) {
            C3627b c3627b = this.f45919M;
            c3627b.getClass();
            c3627b.d(false);
            i0.L l10 = c3627b.f46530b.f46528a;
            l10.V(i0.F.f46515d);
            Rj.J.M(l10, 0, obj);
        }
        this.f45913G.u();
    }

    public final void W(int i10) {
        int i11;
        int i12;
        if (this.f45937j != null) {
            R(null, i10, null, 0);
            return;
        }
        if (this.f45943r) {
            AbstractC3508t.c("A call to createNode(), emitNode() or useNode() expected");
        }
        this.f45926T = Long.rotateLeft(Long.rotateLeft(this.f45926T, 3) ^ i10, 3) ^ this.m;
        this.m++;
        w0 w0Var = this.f45913G;
        boolean z5 = this.f45925S;
        W w6 = C3498n.f45850a;
        if (z5) {
            w0Var.f45976k++;
            this.f45915I.P(i10, w6, w6, false);
            u(false, null);
            return;
        }
        if (w0Var.g() == i10 && ((i12 = w0Var.f45972g) >= w0Var.f45973h || (w0Var.f45967b[(i12 * 5) + 1] & 536870912) == 0)) {
            w0Var.u();
            u(false, null);
            return;
        }
        if (w0Var.f45976k <= 0 && (i11 = w0Var.f45972g) != w0Var.f45973h) {
            int i13 = this.f45938k;
            H();
            this.f45919M.e(i13, w0Var.s());
            AbstractC3508t.a(i11, w0Var.f45972g, this.f45944s);
        }
        w0Var.f45976k++;
        this.f45925S = true;
        this.f45917K = null;
        if (this.f45915I.f45703w) {
            A0 s6 = this.f45914H.s();
            this.f45915I = s6;
            s6.L();
            this.f45916J = false;
            this.f45917K = null;
        }
        A0 a02 = this.f45915I;
        a02.d();
        int i14 = a02.f45701t;
        a02.P(i10, w6, w6, false);
        this.f45920N = a02.b(i14);
        u(false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final h0.C3507s X(int r7) {
        /*
            r6 = this;
            r6.W(r7)
            boolean r7 = r6.f45925S
            com.google.android.gms.internal.location.q r0 = r6.f45934g
            java.util.ArrayList r1 = r6.f45911E
            h0.y r2 = r6.f45935h
            if (r7 == 0) goto L26
            h0.m0 r7 = new h0.m0
            r7.<init>(r2)
            r1.add(r7)
            r6.h0(r7)
            int r1 = r6.f45908B
            r7.f45847e = r1
            int r1 = r7.f45844b
            r1 = r1 & (-17)
            r7.f45844b = r1
            r0.g()
            return r6
        L26:
            h0.w0 r7 = r6.f45913G
            int r7 = r7.f45974i
            java.util.ArrayList r3 = r6.f45944s
            int r7 = h0.AbstractC3508t.e(r7, r3)
            if (r7 < 0) goto L39
            java.lang.Object r7 = r3.remove(r7)
            h0.O r7 = (h0.O) r7
            goto L3a
        L39:
            r7 = 0
        L3a:
            h0.w0 r3 = r6.f45913G
            java.lang.Object r3 = r3.m()
            h0.W r4 = h0.C3498n.f45850a
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r4 == 0) goto L51
            h0.m0 r3 = new h0.m0
            r3.<init>(r2)
            r6.h0(r3)
            goto L58
        L51:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.Intrinsics.b(r3, r2)
            h0.m0 r3 = (h0.C3497m0) r3
        L58:
            r2 = 0
            r4 = 1
            if (r7 != 0) goto L70
            int r7 = r3.f45844b
            r5 = r7 & 64
            if (r5 == 0) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r2
        L65:
            if (r5 == 0) goto L6b
            r7 = r7 & (-65)
            r3.f45844b = r7
        L6b:
            if (r5 == 0) goto L6e
            goto L70
        L6e:
            r7 = r2
            goto L71
        L70:
            r7 = r4
        L71:
            int r5 = r3.f45844b
            if (r7 == 0) goto L78
            r7 = r5 | 8
            goto L7a
        L78:
            r7 = r5 & (-9)
        L7a:
            r3.f45844b = r7
            r1.add(r3)
            int r7 = r6.f45908B
            r3.f45847e = r7
            int r7 = r3.f45844b
            r7 = r7 & (-17)
            r3.f45844b = r7
            r0.g()
            int r7 = r3.f45844b
            r0 = r7 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto Lb6
            r7 = r7 & (-257(0xfffffffffffffeff, float:NaN))
            r7 = r7 | 512(0x200, float:7.175E-43)
            r3.f45844b = r7
            i0.b r7 = r6.f45919M
            i0.a r7 = r7.f46530b
            i0.L r7 = r7.f46528a
            i0.D r0 = i0.D.f46513d
            r7.V(r0)
            Rj.J.M(r7, r2, r3)
            boolean r7 = r6.f45949y
            if (r7 != 0) goto Lb6
            int r7 = r3.f45844b
            r0 = r7 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto Lb6
            r6.f45949y = r4
            r7 = r7 | 1024(0x400, float:1.435E-42)
            r3.f45844b = r7
        Lb6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.X(int):h0.s");
    }

    public final void Y(Object obj) {
        if (!this.f45925S && this.f45913G.g() == 207 && !Intrinsics.areEqual(this.f45913G.f(), obj) && this.f45950z < 0) {
            this.f45950z = this.f45913G.f45972g;
            this.f45949y = true;
        }
        R(null, 207, obj, 0);
    }

    public final void Z() {
        R(null, 125, null, 2);
        this.f45943r = true;
    }

    public final void a() {
        i();
        this.f45936i.clear();
        this.n.f14897a = 0;
        this.f45945t.f14897a = 0;
        this.f45948x.f14897a = 0;
        this.f45946v = null;
        C3628c c3628c = this.f45921O;
        c3628c.f46542b.R();
        c3628c.f46541a.R();
        this.f45926T = 0;
        this.f45907A = 0;
        this.f45943r = false;
        this.f45925S = false;
        this.f45949y = false;
        this.f45912F = false;
        this.f45950z = -1;
        w0 w0Var = this.f45913G;
        if (!w0Var.f45971f) {
            w0Var.c();
        }
        if (this.f45915I.f45703w) {
            return;
        }
        v();
    }

    public final void a0() {
        this.m = 0;
        this.f45913G = this.f45930c.r();
        R(null, 100, null, 0);
        AbstractC3510v abstractC3510v = this.f45929b;
        abstractC3510v.r();
        InterfaceC3489i0 i10 = abstractC3510v.i();
        this.f45948x.c(this.f45947w ? 1 : 0);
        this.f45947w = f(i10);
        this.f45917K = null;
        if (!this.f45942q) {
            this.f45942q = abstractC3510v.e();
        }
        if (!this.f45909C) {
            this.f45909C = abstractC3510v.f();
        }
        if (this.f45909C) {
            P0 p02 = AbstractC4762e.f54720a;
            Intrinsics.b(p02, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            i10 = ((p0.f) i10).b(p02, new Q0(y()));
        }
        this.u = i10;
        Set set = (Set) C3474b.o(i10, AbstractC4764g.f54722a);
        if (set != null) {
            C3512x c3512x = this.f45927U;
            if (c3512x == null) {
                c3512x = new C3512x(this.f45935h);
                this.f45927U = c3512x;
            }
            set.add(c3512x);
            abstractC3510v.n(set);
        }
        R(null, Long.hashCode(abstractC3510v.g()), null, 0);
    }

    public final void b(Object obj, Function2 function2) {
        if (this.f45925S) {
            i0.L l10 = this.f45921O.f46541a;
            l10.V(i0.G.f46516d);
            Rj.J.M(l10, 0, obj);
            Intrinsics.b(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            kotlin.jvm.internal.A.e(2, function2);
            Rj.J.M(l10, 1, function2);
            return;
        }
        C3627b c3627b = this.f45919M;
        c3627b.b();
        i0.L l11 = c3627b.f46530b.f46528a;
        l11.V(i0.G.f46516d);
        Intrinsics.b(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        kotlin.jvm.internal.A.e(2, function2);
        Rj.J.N(l11, 0, obj, 1, function2);
    }

    public final boolean b0(C3497m0 c3497m0, Object obj) {
        C3472a c3472a = c3497m0.f45845c;
        if (c3472a == null) {
            return false;
        }
        int f6 = this.f45913G.f45966a.f(c3472a);
        if (!this.f45912F || f6 < this.f45913G.f45972g) {
            return false;
        }
        ArrayList arrayList = this.f45944s;
        int e10 = AbstractC3508t.e(f6, arrayList);
        if (e10 < 0) {
            int i10 = -(e10 + 1);
            if (!(obj instanceof F)) {
                obj = null;
            }
            arrayList.add(i10, new O(c3497m0, f6, obj));
            return true;
        }
        O o3 = (O) arrayList.get(e10);
        if (!(obj instanceof F)) {
            o3.f45754c = null;
            return true;
        }
        Object obj2 = o3.f45754c;
        if (obj2 == null) {
            o3.f45754c = obj;
            return true;
        }
        if (obj2 instanceof C5253K) {
            ((C5253K) obj2).a(obj);
            return true;
        }
        C5253K c5253k = y.T.f57899a;
        C5253K c5253k2 = new C5253K(2);
        c5253k2.j(obj2);
        c5253k2.j(obj);
        o3.f45754c = c5253k2;
        return true;
    }

    public final boolean c(float f6) {
        Object C9 = C();
        if ((C9 instanceof Float) && f6 == ((Number) C9).floatValue()) {
            return false;
        }
        h0(Float.valueOf(f6));
        return true;
    }

    public final void c0(C5252J c5252j) {
        ArrayList arrayList = this.f45944s;
        for (int O6 = CollectionsKt.O(arrayList); -1 < O6; O6--) {
            O o3 = (O) arrayList.get(O6);
            C3472a c3472a = o3.f45752a.f45845c;
            if (c3472a == null || !c3472a.a()) {
                arrayList.remove(O6);
            } else {
                int i10 = o3.f45753b;
                int i11 = c3472a.f45780a;
                if (i10 != i11) {
                    o3.f45753b = i11;
                }
            }
        }
        Object[] objArr = c5252j.f57871b;
        Object[] objArr2 = c5252j.f57872c;
        long[] jArr = c5252j.f57870a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j10) < 128) {
                            int i15 = (i12 << 3) + i14;
                            Object obj = objArr[i15];
                            Object obj2 = objArr2[i15];
                            Intrinsics.b(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            C3497m0 c3497m0 = (C3497m0) obj;
                            C3472a c3472a2 = c3497m0.f45845c;
                            if (c3472a2 != null) {
                                int i16 = c3472a2.f45780a;
                                if (obj2 == W.f45775e) {
                                    obj2 = null;
                                }
                                arrayList.add(new O(c3497m0, i16, obj2));
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                }
                if (i12 == length) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        kotlin.collections.p.n(AbstractC3508t.f45956f, arrayList);
    }

    public final boolean d(int i10) {
        Object C9 = C();
        if ((C9 instanceof Integer) && i10 == ((Number) C9).intValue()) {
            return false;
        }
        h0(Integer.valueOf(i10));
        return true;
    }

    public final void d0(int i10, int i11) {
        if (i0(i10) != i11) {
            if (i10 < 0) {
                y.x xVar = this.f45941p;
                if (xVar == null) {
                    xVar = new y.x();
                    this.f45941p = xVar;
                }
                xVar.f(i10, i11);
                return;
            }
            int[] iArr = this.f45940o;
            if (iArr == null) {
                int i12 = this.f45913G.f45968c;
                int[] iArr2 = new int[i12];
                Arrays.fill(iArr2, 0, i12, -1);
                this.f45940o = iArr2;
                iArr = iArr2;
            }
            iArr[i10] = i11;
        }
    }

    public final boolean e(long j10) {
        Object C9 = C();
        if ((C9 instanceof Long) && j10 == ((Number) C9).longValue()) {
            return false;
        }
        h0(Long.valueOf(j10));
        return true;
    }

    public final void e0(int i10, int i11) {
        int i02 = i0(i10);
        if (i02 != i11) {
            int i12 = i11 - i02;
            ArrayList arrayList = this.f45936i;
            int size = arrayList.size() - 1;
            while (i10 != -1) {
                int i03 = i0(i10) + i12;
                d0(i10, i03);
                int i13 = size;
                while (true) {
                    if (-1 < i13) {
                        C3487h0 c3487h0 = (C3487h0) arrayList.get(i13);
                        if (c3487h0 != null && c3487h0.a(i10, i03)) {
                            size = i13 - 1;
                            break;
                        }
                        i13--;
                    } else {
                        break;
                    }
                }
                if (i10 < 0) {
                    i10 = this.f45913G.f45974i;
                } else if (this.f45913G.l(i10)) {
                    return;
                } else {
                    i10 = this.f45913G.q(i10);
                }
            }
        }
    }

    public final boolean f(Object obj) {
        if (Intrinsics.areEqual(C(), obj)) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final p0.f f0(InterfaceC3489i0 interfaceC3489i0, p0.f fVar) {
        p0.f fVar2 = (p0.f) interfaceC3489i0;
        fVar2.getClass();
        p0.e eVar = new p0.e(fVar2);
        eVar.putAll(fVar);
        p0.f e10 = eVar.e();
        T(204, AbstractC3508t.f45954d);
        C();
        h0(e10);
        C();
        h0(fVar);
        p(false);
        return e10;
    }

    public final boolean g(boolean z5) {
        Object C9 = C();
        if ((C9 instanceof Boolean) && z5 == ((Boolean) C9).booleanValue()) {
            return false;
        }
        h0(Boolean.valueOf(z5));
        return true;
    }

    public final void g0(Object obj) {
        int i10;
        w0 w0Var;
        int i11;
        A0 a02;
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            C3472a c3472a = null;
            if (this.f45925S) {
                A0 a03 = this.f45915I;
                int i12 = a03.f45701t;
                if (i12 > a03.f45702v + 1) {
                    int i13 = i12 - 1;
                    int D10 = a03.D(i13, a03.f45685b);
                    while (true) {
                        i11 = i13;
                        i13 = D10;
                        a02 = this.f45915I;
                        if (i13 == a02.f45702v || i13 < 0) {
                            break;
                        } else {
                            D10 = a02.D(i13, a02.f45685b);
                        }
                    }
                    c3472a = a02.b(i11);
                }
            } else {
                w0 w0Var2 = this.f45913G;
                int i14 = w0Var2.f45972g;
                if (i14 > w0Var2.f45974i + 1) {
                    int i15 = i14 - 1;
                    int q5 = w0Var2.q(i15);
                    while (true) {
                        i10 = i15;
                        i15 = q5;
                        w0Var = this.f45913G;
                        if (i15 == w0Var.f45974i || i15 < 0) {
                            break;
                        } else {
                            q5 = w0Var.q(i15);
                        }
                    }
                    c3472a = w0Var.a(i10);
                }
            }
            t0 t0Var = new t0(s0Var, c3472a);
            if (this.f45925S) {
                i0.L l10 = this.f45919M.f46530b.f46528a;
                l10.V(i0.w.f46566d);
                Rj.J.M(l10, 0, t0Var);
            }
            this.f45931d.add(obj);
            obj = t0Var;
        }
        h0(obj);
    }

    public final boolean h(Object obj) {
        if (C() == obj) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final void h0(Object obj) {
        if (this.f45925S) {
            A0 a02 = this.f45915I;
            if (a02.n <= 0 || a02.f45692i == a02.f45694k) {
                a02.E(obj);
                return;
            }
            y.z zVar = a02.f45700s;
            if (zVar == null) {
                zVar = new y.z();
            }
            a02.f45700s = zVar;
            int i10 = a02.f45702v;
            Object b7 = zVar.b(i10);
            if (b7 == null) {
                b7 = new C5248F();
                zVar.h(i10, b7);
            }
            ((C5248F) b7).g(obj);
            return;
        }
        w0 w0Var = this.f45913G;
        boolean z5 = w0Var.n;
        C3627b c3627b = this.f45919M;
        if (!z5) {
            C3472a a2 = w0Var.a(w0Var.f45974i);
            i0.L l10 = c3627b.f46530b.f46528a;
            l10.V(C3630e.f46544d);
            Rj.J.N(l10, 0, a2, 1, obj);
            return;
        }
        int c2 = (w0Var.f45977l - z0.c(w0Var.f45974i, w0Var.f45967b)) - 1;
        if (c3627b.f46529a.f45913G.f45974i - c3627b.f46534f >= 0) {
            c3627b.d(true);
            i0.L l11 = c3627b.f46530b.f46528a;
            l11.V(i0.r.f46560h);
            Rj.J.M(l11, 0, obj);
            l11.f46524c[l11.f46525d - l11.f46522a[l11.f46523b - 1].f46520b] = c2;
            return;
        }
        w0 w0Var2 = this.f45913G;
        C3472a a10 = w0Var2.a(w0Var2.f45974i);
        i0.L l12 = c3627b.f46530b.f46528a;
        l12.V(i0.r.f46559g);
        Rj.J.N(l12, 0, obj, 1, a10);
        l12.f46524c[l12.f46525d - l12.f46522a[l12.f46523b - 1].f46520b] = c2;
    }

    public final void i() {
        this.f45937j = null;
        this.f45938k = 0;
        this.f45939l = 0;
        this.f45926T = 0L;
        this.f45943r = false;
        C3627b c3627b = this.f45919M;
        c3627b.f46531c = false;
        c3627b.f46532d.f14897a = 0;
        c3627b.f46534f = 0;
        c3627b.f46533e = true;
        c3627b.f46535g = 0;
        c3627b.f46536h.clear();
        c3627b.f46537i = -1;
        c3627b.f46538j = -1;
        c3627b.f46539k = -1;
        c3627b.f46540l = 0;
        this.f45911E.clear();
        this.f45940o = null;
        this.f45941p = null;
    }

    public final int i0(int i10) {
        int i11;
        if (i10 >= 0) {
            int[] iArr = this.f45940o;
            return (iArr == null || (i11 = iArr[i10]) < 0) ? this.f45913G.o(i10) : i11;
        }
        y.x xVar = this.f45941p;
        if (xVar == null || xVar.c(i10) < 0) {
            return 0;
        }
        int c2 = xVar.c(i10);
        if (c2 >= 0) {
            return xVar.f57964c[c2];
        }
        pj.c.i("Cannot find value for key " + i10);
        throw null;
    }

    public final Object j(androidx.compose.runtime.e eVar) {
        return C3474b.o(l(), eVar);
    }

    public final void j0() {
        if (!this.f45943r) {
            AbstractC3508t.c("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f45943r = false;
        if (this.f45925S) {
            AbstractC3508t.c("useNode() called while inserting");
        }
        w0 w0Var = this.f45913G;
        Object n = w0Var.n(w0Var.f45974i);
        C3627b c3627b = this.f45919M;
        c3627b.c();
        c3627b.f46536h.add(n);
        if (this.f45949y && (n instanceof InterfaceC3490j)) {
            c3627b.b();
            c3627b.f46530b.f46528a.V(i0.I.f46518d);
        }
    }

    public final void k(Function0 function0) {
        if (!this.f45943r) {
            AbstractC3508t.c("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f45943r = false;
        if (!this.f45925S) {
            AbstractC3508t.c("createNode() can only be called when inserting");
        }
        C0889y c0889y = this.n;
        int i10 = c0889y.f14898b[c0889y.f14897a - 1];
        A0 a02 = this.f45915I;
        C3472a b7 = a02.b(a02.f45702v);
        this.f45939l++;
        C3628c c3628c = this.f45921O;
        i0.L l10 = c3628c.f46541a;
        l10.V(i0.r.f46557e);
        Rj.J.M(l10, 0, function0);
        l10.f46524c[l10.f46525d - l10.f46522a[l10.f46523b - 1].f46520b] = i10;
        Rj.J.M(l10, 1, b7);
        i0.L l11 = c3628c.f46542b;
        l11.V(i0.r.f46558f);
        l11.f46524c[l11.f46525d - l11.f46522a[l11.f46523b - 1].f46520b] = i10;
        Rj.J.M(l11, 0, b7);
    }

    public final InterfaceC3489i0 l() {
        InterfaceC3489i0 interfaceC3489i0;
        InterfaceC3489i0 interfaceC3489i02 = this.f45917K;
        if (interfaceC3489i02 != null) {
            return interfaceC3489i02;
        }
        int i10 = this.f45913G.f45974i;
        boolean z5 = this.f45925S;
        C3479d0 c3479d0 = AbstractC3508t.f45953c;
        if (z5 && this.f45916J) {
            int i11 = this.f45915I.f45702v;
            while (i11 > 0) {
                A0 a02 = this.f45915I;
                if (a02.f45685b[a02.r(i11) * 5] == 202 && Intrinsics.areEqual(this.f45915I.s(i11), c3479d0)) {
                    Object q5 = this.f45915I.q(i11);
                    Intrinsics.b(q5, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    InterfaceC3489i0 interfaceC3489i03 = (InterfaceC3489i0) q5;
                    this.f45917K = interfaceC3489i03;
                    return interfaceC3489i03;
                }
                A0 a03 = this.f45915I;
                i11 = a03.D(i11, a03.f45685b);
            }
        }
        if (this.f45913G.f45968c > 0) {
            while (i10 > 0) {
                if (this.f45913G.i(i10) == 202) {
                    w0 w0Var = this.f45913G;
                    if (Intrinsics.areEqual(w0Var.p(i10, w0Var.f45967b), c3479d0)) {
                        y.z zVar = this.f45946v;
                        if (zVar == null || (interfaceC3489i0 = (InterfaceC3489i0) zVar.b(i10)) == null) {
                            w0 w0Var2 = this.f45913G;
                            Object b7 = w0Var2.b(i10, w0Var2.f45967b);
                            Intrinsics.b(b7, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                            interfaceC3489i0 = (InterfaceC3489i0) b7;
                        }
                        this.f45917K = interfaceC3489i0;
                        return interfaceC3489i0;
                    }
                }
                i10 = this.f45913G.q(i10);
            }
        }
        InterfaceC3489i0 interfaceC3489i04 = this.u;
        this.f45917K = interfaceC3489i04;
        return interfaceC3489i04;
    }

    public final List m() {
        Collection emptyList;
        if (!this.f45909C) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        A0 a02 = this.f45915I;
        arrayList.addAll(q1.o.d(a02, null, a02.f45701t, null));
        w0 w0Var = this.f45913G;
        if (w0Var.f45971f || w0Var.f45968c == 0) {
            emptyList = CollectionsKt.emptyList();
        } else {
            C4767j c4767j = new C4767j(w0Var);
            int i10 = w0Var.f45974i;
            Object valueOf = Integer.valueOf(w0Var.f45977l - z0.c(i10, w0Var.f45967b));
            while (i10 >= 0) {
                c4767j.c(w0Var.f45966a.w(i10), valueOf);
                valueOf = w0Var.a(i10);
                i10 = w0Var.q(i10);
            }
            emptyList = c4767j.f54716a;
        }
        arrayList.addAll(emptyList);
        arrayList.addAll(D());
        return arrayList;
    }

    public final void n(C5252J c5252j, Function2 function2) {
        ArrayList arrayList = this.f45944s;
        if (this.f45912F) {
            AbstractC3508t.c("Reentrant composition is not supported");
        }
        this.f45934g.g();
        Trace.beginSection("Compose:recompose");
        try {
            this.f45908B = Long.hashCode(r0.n.k().g());
            this.f45946v = null;
            c0(c5252j);
            this.f45938k = 0;
            this.f45912F = true;
            try {
                a0();
                Object C9 = C();
                if (C9 != function2 && function2 != null) {
                    Function2 function22 = function2;
                    h0(function2);
                }
                r rVar = this.f45910D;
                j0.e c2 = androidx.compose.runtime.d.c();
                try {
                    c2.b(rVar);
                    C3479d0 c3479d0 = AbstractC3508t.f45951a;
                    if (function2 != null) {
                        T(200, c3479d0);
                        p0.h.c(this, function2);
                        p(false);
                    } else if (!this.f45947w || C9 == null || Intrinsics.areEqual(C9, C3498n.f45850a)) {
                        O();
                    } else {
                        T(200, c3479d0);
                        kotlin.jvm.internal.A.e(2, C9);
                        p0.h.c(this, (Function2) C9);
                        p(false);
                    }
                    c2.n(c2.f49737c - 1);
                    t();
                    this.f45912F = false;
                    arrayList.clear();
                    if (!this.f45915I.f45703w) {
                        AbstractC3508t.c("Check failed");
                    }
                    v();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    c2.n(c2.f49737c - 1);
                    throw th2;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void o(int i10, int i11) {
        if (i10 <= 0 || i10 == i11) {
            return;
        }
        o(this.f45913G.q(i10), i11);
        if (this.f45913G.l(i10)) {
            Object n = this.f45913G.n(i10);
            C3627b c3627b = this.f45919M;
            c3627b.c();
            c3627b.f46536h.add(n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05c0  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(boolean r43) {
        /*
            Method dump skipped, instructions count: 1622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3507s.p(boolean):void");
    }

    public final void q() {
        p(false);
        C3497m0 w6 = w();
        if (w6 != null) {
            int i10 = w6.f45844b;
            if ((i10 & 1) != 0) {
                w6.f45844b = i10 | 2;
            }
        }
    }

    public final C3497m0 r() {
        C3497m0 c3497m0;
        C3472a a2;
        D.t0 t0Var;
        ArrayList arrayList = this.f45911E;
        C3497m0 c3497m02 = !arrayList.isEmpty() ? (C3497m0) arrayList.remove(arrayList.size() - 1) : null;
        if (c3497m02 != null) {
            c3497m02.f45844b &= -9;
            this.f45934g.g();
            int i10 = this.f45908B;
            C5247E c5247e = c3497m02.f45848f;
            if (c5247e != null && (c3497m02.f45844b & 16) == 0) {
                Object[] objArr = c5247e.f57848b;
                int[] iArr = c5247e.f57849c;
                long[] jArr = c5247e.f57847a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    loop0: while (true) {
                        long j10 = jArr[i11];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j10 & 255) < 128) {
                                    int i14 = (i11 << 3) + i13;
                                    Object obj = objArr[i14];
                                    if (iArr[i14] != i10) {
                                        t0Var = new D.t0(c3497m02, i10, c5247e, 2);
                                        break loop0;
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            t0Var = null;
            C3627b c3627b = this.f45919M;
            if (t0Var != null) {
                i0.L l10 = c3627b.f46530b.f46528a;
                l10.V(C3637l.f46551d);
                Rj.J.N(l10, 0, t0Var, 1, this.f45935h);
            }
            int i15 = c3497m02.f45844b;
            if ((i15 & 512) != 0) {
                c3497m02.f45844b = i15 & (-513);
                i0.L l11 = c3627b.f46530b.f46528a;
                l11.V(i0.o.f46554d);
                Rj.J.M(l11, 0, c3497m02);
                int i16 = c3497m02.f45844b;
                c3497m02.f45844b = i16 & (-129);
                if ((i16 & 1024) != 0) {
                    c3497m02.f45844b = i16 & (-1153);
                    this.f45949y = false;
                }
            }
        }
        if (c3497m02 != null) {
            int i17 = c3497m02.f45844b;
            if ((i17 & 16) == 0 && ((i17 & 1) != 0 || this.f45942q)) {
                if (c3497m02.f45845c == null) {
                    if (this.f45925S) {
                        A0 a02 = this.f45915I;
                        a2 = a02.b(a02.f45702v);
                    } else {
                        w0 w0Var = this.f45913G;
                        a2 = w0Var.a(w0Var.f45974i);
                    }
                    c3497m02.f45845c = a2;
                }
                c3497m02.f45844b &= -5;
                c3497m0 = c3497m02;
                p(false);
                return c3497m0;
            }
        }
        c3497m0 = null;
        p(false);
        return c3497m0;
    }

    public final void s() {
        if (this.f45912F || this.f45950z != 100) {
            AbstractC3491j0.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.f45950z = -1;
        this.f45949y = false;
    }

    public final void t() {
        p(false);
        this.f45929b.c();
        p(false);
        C3627b c3627b = this.f45919M;
        if (c3627b.f46531c) {
            c3627b.d(false);
            c3627b.d(false);
            c3627b.f46530b.f46528a.V(i0.m.f46552d);
            c3627b.f46531c = false;
        }
        c3627b.b();
        if (c3627b.f46532d.f14897a != 0) {
            AbstractC3508t.c("Missed recording an endGroup()");
        }
        if (!this.f45936i.isEmpty()) {
            AbstractC3508t.c("Start/end imbalance");
        }
        i();
        this.f45913G.c();
        this.f45947w = this.f45948x.b() != 0;
    }

    public final void u(boolean z5, C3487h0 c3487h0) {
        this.f45936i.add(this.f45937j);
        this.f45937j = c3487h0;
        int i10 = this.f45939l;
        C0889y c0889y = this.n;
        c0889y.c(i10);
        c0889y.c(this.m);
        c0889y.c(this.f45938k);
        if (z5) {
            this.f45938k = 0;
        }
        this.f45939l = 0;
        this.m = 0;
    }

    public final void v() {
        x0 x0Var = new x0();
        if (this.f45909C) {
            x0Var.n();
        }
        if (this.f45929b.d()) {
            x0Var.f45989k = new y.z();
        }
        this.f45914H = x0Var;
        A0 s6 = x0Var.s();
        s6.e(true);
        this.f45915I = s6;
    }

    public final C3497m0 w() {
        if (this.f45907A != 0) {
            return null;
        }
        ArrayList arrayList = this.f45911E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (C3497m0) j0.f.d(1, arrayList);
    }

    public final boolean x() {
        if (!z() || this.f45947w) {
            return true;
        }
        C3497m0 w6 = w();
        return (w6 == null || (w6.f45844b & 4) == 0) ? false : true;
    }

    public final C4761d y() {
        if (this.f45909C) {
            return this.f45923Q;
        }
        return null;
    }

    public final boolean z() {
        C3497m0 w6;
        return (this.f45925S || this.f45949y || this.f45947w || (w6 = w()) == null || (w6.f45844b & 8) != 0) ? false : true;
    }
}
