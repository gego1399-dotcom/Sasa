package S0;

import M0.C0585d;
import Q0.C0707m;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class X extends Q0.b0 implements Q0.L, InterfaceC0858b, InterfaceC0865e0 {

    /* renamed from: f, reason: collision with root package name */
    public final O f14720f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14721g;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14725k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14726l;
    public boolean m;
    public C4631c n;

    /* renamed from: p, reason: collision with root package name */
    public Function1 f14728p;
    public boolean u;

    /* renamed from: w, reason: collision with root package name */
    public Object f14734w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14735x;

    /* renamed from: h, reason: collision with root package name */
    public int f14722h = Integer.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f14723i = Integer.MAX_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public I f14724j = I.f14659c;

    /* renamed from: o, reason: collision with root package name */
    public long f14727o = 0;

    /* renamed from: q, reason: collision with root package name */
    public U f14729q = U.f14713c;

    /* renamed from: r, reason: collision with root package name */
    public final L f14730r = new L(this, 1);

    /* renamed from: s, reason: collision with root package name */
    public final j0.e f14731s = new j0.e(new X[16]);

    /* renamed from: t, reason: collision with root package name */
    public boolean f14732t = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f14733v = true;

    public X(O o3) {
        this.f14720f = o3;
        this.f14734w = o3.f14690p.f14772r;
    }

    @Override // S0.InterfaceC0858b
    public final androidx.compose.ui.node.a C() {
        return (androidx.compose.ui.node.a) this.f14720f.f14677a.f20938E.f14817d;
    }

    @Override // Q0.L
    public final int E(int i10) {
        n0();
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.E(i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        n0();
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.I(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 != null ? r1.f20939F.f14680d : null) == S0.G.f14647d) goto L13;
     */
    @Override // Q0.L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Q0.b0 L(long r6) {
        /*
            r5 = this;
            S0.O r0 = r5.f14720f
            androidx.compose.ui.node.LayoutNode r1 = r0.f14677a
            androidx.compose.ui.node.LayoutNode r1 = r1.v()
            r2 = 0
            if (r1 == 0) goto L10
            S0.O r1 = r1.f20939F
            S0.G r1 = r1.f14680d
            goto L11
        L10:
            r1 = r2
        L11:
            S0.G r3 = S0.G.f14645b
            if (r1 == r3) goto L25
            androidx.compose.ui.node.LayoutNode r1 = r0.f14677a
            androidx.compose.ui.node.LayoutNode r1 = r1.v()
            if (r1 == 0) goto L21
            S0.O r1 = r1.f20939F
            S0.G r2 = r1.f14680d
        L21:
            S0.G r1 = S0.G.f14647d
            if (r2 != r1) goto L28
        L25:
            r1 = 0
            r0.f14678b = r1
        L28:
            androidx.compose.ui.node.LayoutNode r1 = r0.f14677a
            androidx.compose.ui.node.LayoutNode r2 = r1.v()
            if (r2 == 0) goto L72
            S0.O r2 = r2.f20939F
            S0.I r3 = r5.f14724j
            S0.I r4 = S0.I.f14659c
            if (r3 == r4) goto L42
            boolean r1 = r1.f20937D
            if (r1 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r1 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            P0.a.b(r1)
        L42:
            S0.G r1 = r2.f14680d
            int r1 = r1.ordinal()
            if (r1 == 0) goto L6d
            r3 = 1
            if (r1 == r3) goto L6d
            r3 = 2
            if (r1 == r3) goto L6a
            r3 = 3
            if (r1 != r3) goto L54
            goto L6a
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            r7.<init>(r0)
            S0.G r0 = r2.f14680d
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L6a:
            S0.I r1 = S0.I.f14658b
            goto L6f
        L6d:
            S0.I r1 = S0.I.f14657a
        L6f:
            r5.f14724j = r1
            goto L76
        L72:
            S0.I r1 = S0.I.f14659c
            r5.f14724j = r1
        L76:
            androidx.compose.ui.node.LayoutNode r0 = r0.f14677a
            S0.I r1 = r0.f20935B
            S0.I r2 = S0.I.f14659c
            if (r1 != r2) goto L81
            r0.e()
        L81:
            r5.u0(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.X.L(long):Q0.b0");
    }

    @Override // S0.InterfaceC0858b
    public final void N(Function1 function1) {
        j0.e A9 = this.f14720f.f14677a.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            X x10 = ((LayoutNode) objArr[i11]).f20939F.f14691q;
            Intrinsics.checkNotNull(x10);
            function1.invoke(x10);
        }
    }

    @Override // S0.InterfaceC0858b
    public final void U() {
        LayoutNode.Y(this.f14720f.f14677a, false, 7);
    }

    @Override // Q0.b0
    public final int V(C0707m c0707m) {
        O o3 = this.f14720f;
        LayoutNode v10 = o3.f14677a.v();
        G g8 = v10 != null ? v10.f20939F.f14680d : null;
        G g9 = G.f14645b;
        L l10 = this.f14730r;
        if (g8 == g9) {
            l10.f14666c = true;
        } else {
            LayoutNode v11 = o3.f14677a.v();
            if ((v11 != null ? v11.f20939F.f14680d : null) == G.f14647d) {
                l10.f14667d = true;
            }
        }
        this.f14725k = true;
        T N02 = o3.a().N0();
        Intrinsics.checkNotNull(N02);
        int V10 = N02.V(c0707m);
        this.f14725k = false;
        return V10;
    }

    @Override // Q0.b0
    public final int W() {
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.W();
    }

    @Override // Q0.b0
    public final int X() {
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.X();
    }

    @Override // Q0.b0
    public final void Z(long j10, float f6, Function1 function1) {
        s0(j10, function1);
    }

    @Override // S0.InterfaceC0858b
    public final L a() {
        return this.f14730r;
    }

    @Override // Q0.L
    public final int b(int i10) {
        n0();
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.b(i10);
    }

    @Override // S0.InterfaceC0858b
    public final InterfaceC0858b e() {
        O o3;
        LayoutNode v10 = this.f14720f.f14677a.v();
        if (v10 == null || (o3 = v10.f20939F) == null) {
            return null;
        }
        return o3.f14691q;
    }

    public final void h0(boolean z5) {
        O o3 = this.f14720f;
        if (z5 && o3.f14679c) {
            return;
        }
        if (z5 || o3.f14679c) {
            this.f14729q = U.f14713c;
            j0.e A9 = o3.f14677a.A();
            Object[] objArr = A9.f49735a;
            int i10 = A9.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                X x10 = ((LayoutNode) objArr[i11]).f20939F.f14691q;
                Intrinsics.checkNotNull(x10);
                x10.h0(true);
            }
        }
    }

    @Override // Q0.b0, Q0.L
    public final Object j() {
        return this.f14734w;
    }

    public final void k0() {
        U u = this.f14729q;
        O o3 = this.f14720f;
        boolean z5 = o3.f14679c;
        LayoutNode layoutNode = o3.f14677a;
        if (z5) {
            this.f14729q = U.f14712b;
        } else {
            this.f14729q = U.f14711a;
        }
        if (u != U.f14711a && o3.f14681e) {
            LayoutNode.Y(layoutNode, true, 6);
        }
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            X x10 = layoutNode2.f20939F.f14691q;
            if (x10 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (x10.f14723i != Integer.MAX_VALUE) {
                x10.k0();
                LayoutNode.b0(layoutNode2);
            }
        }
    }

    public final void m0() {
        O o3 = this.f14720f;
        if (o3.f14689o > 0) {
            j0.e A9 = o3.f14677a.A();
            Object[] objArr = A9.f49735a;
            int i10 = A9.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                LayoutNode layoutNode = (LayoutNode) objArr[i11];
                O o10 = layoutNode.f20939F;
                if ((o10.m || o10.n) && !o10.f14682f) {
                    layoutNode.X(false);
                }
                X x10 = o10.f14691q;
                if (x10 != null) {
                    x10.m0();
                }
            }
        }
    }

    public final void n0() {
        O o3 = this.f14720f;
        LayoutNode.Y(o3.f14677a, false, 7);
        LayoutNode layoutNode = o3.f14677a;
        LayoutNode v10 = layoutNode.v();
        if (v10 == null || layoutNode.f20935B != I.f14659c) {
            return;
        }
        int ordinal = v10.f20939F.f14680d.ordinal();
        layoutNode.f20935B = ordinal != 0 ? ordinal != 2 ? v10.f20935B : I.f14658b : I.f14657a;
    }

    @Override // S0.InterfaceC0865e0
    public final void o(boolean z5) {
        T N02;
        O o3 = this.f14720f;
        T N03 = o3.a().N0();
        if (Intrinsics.areEqual(Boolean.valueOf(z5), N03 != null ? Boolean.valueOf(N03.f21010i) : null) || (N02 = o3.a().N0()) == null) {
            return;
        }
        N02.f21010i = z5;
    }

    public final void p0() {
        G g8;
        this.f14735x = true;
        O o3 = this.f14720f;
        LayoutNode v10 = o3.f14677a.v();
        U u = this.f14729q;
        if ((u != U.f14711a && !o3.f14679c) || (u != U.f14712b && o3.f14679c)) {
            k0();
            if (this.f14721g && v10 != null) {
                v10.X(false);
            }
        }
        if (v10 != null) {
            O o10 = v10.f20939F;
            if (!this.f14721g && ((g8 = o10.f14680d) == G.f14646c || g8 == G.f14647d)) {
                if (this.f14723i != Integer.MAX_VALUE) {
                    P0.a.b("Place was called on a node which was placed already");
                }
                int i10 = o10.f14684h;
                this.f14723i = i10;
                o10.f14684h = i10 + 1;
            }
        } else {
            this.f14723i = 0;
        }
        r();
    }

    @Override // S0.InterfaceC0858b
    public final void r() {
        this.u = true;
        L l10 = this.f14730r;
        l10.h();
        O o3 = this.f14720f;
        boolean z5 = o3.f14682f;
        LayoutNode layoutNode = o3.f14677a;
        if (z5) {
            j0.e A9 = layoutNode.A();
            Object[] objArr = A9.f49735a;
            int i10 = A9.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
                O o10 = layoutNode2.f20939F;
                if (o10.f14681e && layoutNode2.s() == I.f14657a) {
                    X x10 = o10.f14691q;
                    Intrinsics.checkNotNull(x10);
                    X x11 = o10.f14691q;
                    C4631c c4631c = x11 != null ? x11.n : null;
                    Intrinsics.checkNotNull(c4631c);
                    if (x10.u0(c4631c.f54243a)) {
                        LayoutNode.Y(layoutNode, false, 7);
                    }
                }
            }
        }
        C0888x c0888x = C().f21002S;
        Intrinsics.checkNotNull(c0888x);
        if (o3.f14683g || (!this.f14725k && !c0888x.f21012k && o3.f14682f)) {
            o3.f14682f = false;
            G g8 = o3.f14680d;
            o3.f14680d = G.f14647d;
            u0 a2 = N.a(layoutNode);
            o3.i(false);
            w0 snapshotObserver = a2.getSnapshotObserver();
            C0585d c0585d = new C0585d(5, this, c0888x);
            snapshotObserver.getClass();
            if (layoutNode.f20956g != null) {
                snapshotObserver.a(layoutNode, snapshotObserver.f14896h, c0585d);
            } else {
                snapshotObserver.a(layoutNode, snapshotObserver.f14893e, c0585d);
            }
            o3.f14680d = g8;
            if (o3.m && c0888x.f21012k) {
                requestLayout();
            }
            o3.f14683g = false;
        }
        if (l10.f14667d) {
            l10.f14668e = true;
        }
        if (l10.f14665b && l10.e()) {
            l10.g();
        }
        this.u = false;
    }

    @Override // S0.InterfaceC0858b
    public final void requestLayout() {
        LayoutNode layoutNode = this.f14720f.f14677a;
        F f6 = LayoutNode.f20930Q;
        layoutNode.X(false);
    }

    public final void s0(long j10, Function1 function1) {
        O o3 = this.f14720f;
        LayoutNode layoutNode = o3.f14677a;
        LayoutNode layoutNode2 = o3.f14677a;
        try {
            LayoutNode v10 = layoutNode.v();
            G g8 = v10 != null ? v10.f20939F.f14680d : null;
            G g9 = G.f14647d;
            if (g8 == g9) {
                o3.f14679c = false;
            }
            if (layoutNode2.f20949P) {
                P0.a.a("place is called on a deactivated node");
            }
            o3.f14680d = g9;
            this.f14726l = true;
            this.f14735x = false;
            if (!q1.n.a(j10, this.f14727o)) {
                if (o3.n || o3.m) {
                    o3.f14682f = true;
                }
                m0();
            }
            u0 a2 = N.a(layoutNode2);
            if (o3.f14682f || !t()) {
                o3.h(false);
                this.f14730r.f14670g = false;
                w0 snapshotObserver = a2.getSnapshotObserver();
                W w6 = new W(this, a2, j10);
                snapshotObserver.getClass();
                if (layoutNode2.f20956g != null) {
                    snapshotObserver.a(layoutNode2, snapshotObserver.f14895g, w6);
                } else {
                    snapshotObserver.a(layoutNode2, snapshotObserver.f14894f, w6);
                }
            } else {
                T N02 = o3.a().N0();
                Intrinsics.checkNotNull(N02);
                N02.G0(q1.n.c(j10, N02.f12601e));
                p0();
            }
            this.f14727o = j10;
            this.f14728p = function1;
            o3.f14680d = G.f14648e;
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th2) {
            layoutNode.d0(th2);
            throw null;
        }
    }

    @Override // S0.InterfaceC0858b
    public final boolean t() {
        return this.f14729q != U.f14713c;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0069, B:30:0x0073, B:34:0x0084, B:35:0x0089, B:37:0x009f, B:42:0x006c), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0069, B:30:0x0073, B:34:0x0084, B:35:0x0089, B:37:0x009f, B:42:0x006c), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0069, B:30:0x0073, B:34:0x0084, B:35:0x0089, B:37:0x009f, B:42:0x006c), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0069, B:30:0x0073, B:34:0x0084, B:35:0x0089, B:37:0x009f, B:42:0x006c), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u0(long r13) {
        /*
            r12 = this;
            S0.O r0 = r12.f14720f
            androidx.compose.ui.node.LayoutNode r1 = r0.f14677a
            androidx.compose.ui.node.LayoutNode r2 = r0.f14677a
            boolean r3 = r1.f20949P     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L13
            java.lang.String r3 = "measure is called on a deactivated node"
            P0.a.a(r3)     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r13 = move-exception
            goto La9
        L13:
            androidx.compose.ui.node.LayoutNode r3 = r2.v()     // Catch: java.lang.Throwable -> L10
            boolean r4 = r2.f20937D     // Catch: java.lang.Throwable -> L10
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L26
            if (r3 == 0) goto L24
            boolean r3 = r3.f20937D     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L24
            goto L26
        L24:
            r3 = r6
            goto L27
        L26:
            r3 = r5
        L27:
            r2.f20937D = r3     // Catch: java.lang.Throwable -> L10
            S0.O r3 = r2.f20939F     // Catch: java.lang.Throwable -> L10
            boolean r3 = r3.f14681e     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L4b
            q1.c r3 = r12.n     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L35
            r3 = r6
            goto L3b
        L35:
            long r3 = r3.f54243a     // Catch: java.lang.Throwable -> L10
            boolean r3 = q1.C4631c.b(r3, r13)     // Catch: java.lang.Throwable -> L10
        L3b:
            if (r3 != 0) goto L3e
            goto L4b
        L3e:
            S0.u0 r13 = r2.m     // Catch: java.lang.Throwable -> L10
            if (r13 == 0) goto L47
            androidx.compose.ui.platform.AndroidComposeView r13 = (androidx.compose.ui.platform.AndroidComposeView) r13     // Catch: java.lang.Throwable -> L10
            r13.i(r2, r5)     // Catch: java.lang.Throwable -> L10
        L47:
            r2.c0()     // Catch: java.lang.Throwable -> L10
            return r6
        L4b:
            q1.c r2 = new q1.c     // Catch: java.lang.Throwable -> L10
            r2.<init>(r13)     // Catch: java.lang.Throwable -> L10
            r12.n = r2     // Catch: java.lang.Throwable -> L10
            r12.e0(r13)     // Catch: java.lang.Throwable -> L10
            S0.L r2 = r12.f14730r     // Catch: java.lang.Throwable -> L10
            r2.f14669f = r6     // Catch: java.lang.Throwable -> L10
            S0.f r2 = S0.C0866f.f14791i     // Catch: java.lang.Throwable -> L10
            r12.N(r2)     // Catch: java.lang.Throwable -> L10
            boolean r2 = r12.m     // Catch: java.lang.Throwable -> L10
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 32
            if (r2 == 0) goto L6c
            long r8 = r12.f12599c     // Catch: java.lang.Throwable -> L10
            goto L73
        L6c:
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            long r8 = (long) r2     // Catch: java.lang.Throwable -> L10
            long r10 = r8 << r7
            long r8 = r8 & r3
            long r8 = r8 | r10
        L73:
            r12.m = r5     // Catch: java.lang.Throwable -> L10
            androidx.compose.ui.node.NodeCoordinator r2 = r0.a()     // Catch: java.lang.Throwable -> L10
            S0.T r2 = r2.N0()     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L81
            r10 = r5
            goto L82
        L81:
            r10 = r6
        L82:
            if (r10 != 0) goto L89
            java.lang.String r10 = "Lookahead result from lookaheadRemeasure cannot be null"
            P0.a.b(r10)     // Catch: java.lang.Throwable -> L10
        L89:
            r0.c(r13)     // Catch: java.lang.Throwable -> L10
            int r13 = r2.f12597a     // Catch: java.lang.Throwable -> L10
            int r14 = r2.f12598b     // Catch: java.lang.Throwable -> L10
            long r10 = (long) r13     // Catch: java.lang.Throwable -> L10
            long r10 = r10 << r7
            long r13 = (long) r14     // Catch: java.lang.Throwable -> L10
            long r13 = r13 & r3
            long r13 = r13 | r10
            r12.c0(r13)     // Catch: java.lang.Throwable -> L10
            long r13 = r8 >> r7
            int r13 = (int) r13     // Catch: java.lang.Throwable -> L10
            int r14 = r2.f12597a     // Catch: java.lang.Throwable -> L10
            if (r13 != r14) goto La8
            long r13 = r8 & r3
            int r13 = (int) r13     // Catch: java.lang.Throwable -> L10
            int r14 = r2.f12598b     // Catch: java.lang.Throwable -> L10
            if (r13 == r14) goto La7
            goto La8
        La7:
            return r6
        La8:
            return r5
        La9:
            r1.d0(r13)
            r13 = 0
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.X.u0(long):boolean");
    }

    @Override // Q0.L
    public final int x(int i10) {
        n0();
        T N02 = this.f14720f.a().N0();
        Intrinsics.checkNotNull(N02);
        return N02.x(i10);
    }
}
