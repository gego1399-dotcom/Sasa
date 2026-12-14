package S0;

import Q0.C0707m;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* renamed from: S0.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0859b0 extends Q0.b0 implements Q0.L, InterfaceC0858b, InterfaceC0865e0 {

    /* renamed from: A, reason: collision with root package name */
    public boolean f14751A;

    /* renamed from: E, reason: collision with root package name */
    public float f14755E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f14756F;

    /* renamed from: G, reason: collision with root package name */
    public Function1 f14757G;

    /* renamed from: I, reason: collision with root package name */
    public float f14759I;

    /* renamed from: K, reason: collision with root package name */
    public boolean f14761K;

    /* renamed from: f, reason: collision with root package name */
    public final O f14762f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14763g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f14766j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14767k;
    public boolean m;

    /* renamed from: o, reason: collision with root package name */
    public Function1 f14769o;

    /* renamed from: p, reason: collision with root package name */
    public float f14770p;

    /* renamed from: r, reason: collision with root package name */
    public Object f14772r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14773s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14774t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f14775v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f14776w;

    /* renamed from: h, reason: collision with root package name */
    public int f14764h = Integer.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public int f14765i = Integer.MAX_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public I f14768l = I.f14659c;
    public long n = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14771q = true;

    /* renamed from: x, reason: collision with root package name */
    public final L f14777x = new L(this, 0);

    /* renamed from: y, reason: collision with root package name */
    public final j0.e f14778y = new j0.e(new C0859b0[16]);

    /* renamed from: z, reason: collision with root package name */
    public boolean f14779z = true;

    /* renamed from: B, reason: collision with root package name */
    public long f14752B = AbstractC4632d.b(0, 0, 15);

    /* renamed from: C, reason: collision with root package name */
    public final C0857a0 f14753C = new C0857a0(this, 1);

    /* renamed from: D, reason: collision with root package name */
    public final C0857a0 f14754D = new C0857a0(this, 0);

    /* renamed from: H, reason: collision with root package name */
    public long f14758H = 0;

    /* renamed from: J, reason: collision with root package name */
    public final C0857a0 f14760J = new C0857a0(this, 2);

    public C0859b0(O o3) {
        this.f14762f = o3;
    }

    @Override // S0.InterfaceC0858b
    public final androidx.compose.ui.node.a C() {
        return (androidx.compose.ui.node.a) this.f14762f.f14677a.f20938E.f14817d;
    }

    @Override // Q0.L
    public final int E(int i10) {
        O o3 = this.f14762f;
        if (!AbstractC0882q.o(o3.f14677a)) {
            p0();
            return o3.a().E(i10);
        }
        X x10 = o3.f14691q;
        Intrinsics.checkNotNull(x10);
        return x10.E(i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        O o3 = this.f14762f;
        if (!AbstractC0882q.o(o3.f14677a)) {
            p0();
            return o3.a().I(i10);
        }
        X x10 = o3.f14691q;
        Intrinsics.checkNotNull(x10);
        return x10.I(i10);
    }

    @Override // Q0.L
    public final Q0.b0 L(long j10) {
        I i10;
        O o3 = this.f14762f;
        LayoutNode layoutNode = o3.f14677a;
        I i11 = layoutNode.f20935B;
        I i12 = I.f14659c;
        if (i11 == i12) {
            layoutNode.e();
        }
        if (AbstractC0882q.o(o3.f14677a)) {
            X x10 = o3.f14691q;
            Intrinsics.checkNotNull(x10);
            x10.f14724j = i12;
            x10.L(j10);
        }
        LayoutNode layoutNode2 = o3.f14677a;
        LayoutNode v10 = layoutNode2.v();
        if (v10 != null) {
            O o10 = v10.f20939F;
            if (this.f14768l != i12 && !layoutNode2.f20937D) {
                P0.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int ordinal = o10.f14680d.ordinal();
            if (ordinal == 0) {
                i10 = I.f14657a;
            } else {
                if (ordinal != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + o10.f14680d);
                }
                i10 = I.f14658b;
            }
            this.f14768l = i10;
        } else {
            this.f14768l = i12;
        }
        y0(j10);
        return this;
    }

    @Override // S0.InterfaceC0858b
    public final void N(Function1 function1) {
        j0.e A9 = this.f14762f.f14677a.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            function1.invoke(((LayoutNode) objArr[i11]).f20939F.f14690p);
        }
    }

    @Override // S0.InterfaceC0858b
    public final void U() {
        LayoutNode.a0(this.f14762f.f14677a, false, 7);
    }

    @Override // Q0.b0
    public final int V(C0707m c0707m) {
        O o3 = this.f14762f;
        LayoutNode v10 = o3.f14677a.v();
        G g8 = v10 != null ? v10.f20939F.f14680d : null;
        G g9 = G.f14644a;
        L l10 = this.f14777x;
        if (g8 == g9) {
            l10.f14666c = true;
        } else {
            LayoutNode v11 = o3.f14677a.v();
            if ((v11 != null ? v11.f20939F.f14680d : null) == G.f14646c) {
                l10.f14667d = true;
            }
        }
        this.m = true;
        int V10 = o3.a().V(c0707m);
        this.m = false;
        return V10;
    }

    @Override // Q0.b0
    public final int W() {
        return this.f14762f.a().W();
    }

    @Override // Q0.b0
    public final int X() {
        return this.f14762f.a().X();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x002d, B:10:0x0031, B:14:0x004d, B:16:0x0055, B:18:0x0061, B:20:0x006c, B:21:0x0070, B:22:0x0059, B:23:0x003d, B:25:0x0043, B:27:0x0047, B:28:0x0049, B:29:0x0084, B:31:0x0088, B:35:0x0090, B:36:0x0095, B:41:0x001a, B:43:0x001e, B:45:0x0022, B:47:0x002a, B:48:0x0026), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0007, B:5:0x0012, B:8:0x002d, B:10:0x0031, B:14:0x004d, B:16:0x0055, B:18:0x0061, B:20:0x006c, B:21:0x0070, B:22:0x0059, B:23:0x003d, B:25:0x0043, B:27:0x0047, B:28:0x0049, B:29:0x0084, B:31:0x0088, B:35:0x0090, B:36:0x0095, B:41:0x001a, B:43:0x001e, B:45:0x0022, B:47:0x002a, B:48:0x0026), top: B:2:0x0007 }] */
    @Override // Q0.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z(long r10, float r12, kotlin.jvm.functions.Function1 r13) {
        /*
            r9 = this;
            S0.O r0 = r9.f14762f
            androidx.compose.ui.node.LayoutNode r1 = r0.f14677a
            androidx.compose.ui.node.LayoutNode r2 = r0.f14677a
            r3 = 1
            r9.f14774t = r3     // Catch: java.lang.Throwable -> L17
            long r4 = r9.n     // Catch: java.lang.Throwable -> L17
            boolean r4 = q1.n.a(r10, r4)     // Catch: java.lang.Throwable -> L17
            r5 = 0
            if (r4 == 0) goto L1a
            boolean r4 = r9.f14761K     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L2d
            goto L1a
        L17:
            r10 = move-exception
            goto L9b
        L1a:
            boolean r4 = r0.f14687k     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L26
            boolean r4 = r0.f14686j     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L26
            boolean r4 = r9.f14761K     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L2a
        L26:
            r9.f14775v = r3     // Catch: java.lang.Throwable -> L17
            r9.f14761K = r5     // Catch: java.lang.Throwable -> L17
        L2a:
            r9.n0()     // Catch: java.lang.Throwable -> L17
        L2d:
            S0.X r4 = r0.f14691q     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L84
            S0.O r6 = r4.f14720f     // Catch: java.lang.Throwable -> L17
            androidx.compose.ui.node.LayoutNode r7 = r6.f14677a     // Catch: java.lang.Throwable -> L17
            boolean r7 = S0.AbstractC0882q.o(r7)     // Catch: java.lang.Throwable -> L17
            if (r7 == 0) goto L3d
            r4 = r3
            goto L4b
        L3d:
            S0.U r4 = r4.f14729q     // Catch: java.lang.Throwable -> L17
            S0.U r7 = S0.U.f14713c     // Catch: java.lang.Throwable -> L17
            if (r4 != r7) goto L49
            boolean r4 = r6.f14678b     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L49
            r6.f14679c = r3     // Catch: java.lang.Throwable -> L17
        L49:
            boolean r4 = r6.f14679c     // Catch: java.lang.Throwable -> L17
        L4b:
            if (r4 != r3) goto L84
            androidx.compose.ui.node.NodeCoordinator r4 = r0.a()     // Catch: java.lang.Throwable -> L17
            androidx.compose.ui.node.NodeCoordinator r4 = r4.f20992r     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L59
            Q0.J r4 = r4.f21013l     // Catch: java.lang.Throwable -> L17
            if (r4 != 0) goto L61
        L59:
            S0.u0 r4 = S0.N.a(r2)     // Catch: java.lang.Throwable -> L17
            Q0.a0 r4 = r4.getPlacementScope()     // Catch: java.lang.Throwable -> L17
        L61:
            S0.X r6 = r0.f14691q     // Catch: java.lang.Throwable -> L17
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Throwable -> L17
            androidx.compose.ui.node.LayoutNode r2 = r2.v()     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L70
            S0.O r2 = r2.f20939F     // Catch: java.lang.Throwable -> L17
            r2.f14684h = r5     // Catch: java.lang.Throwable -> L17
        L70:
            r2 = 2147483647(0x7fffffff, float:NaN)
            r6.f14723i = r2     // Catch: java.lang.Throwable -> L17
            r2 = 32
            long r7 = r10 >> r2
            int r2 = (int) r7     // Catch: java.lang.Throwable -> L17
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r10
            int r7 = (int) r7     // Catch: java.lang.Throwable -> L17
            Q0.a0.f(r4, r6, r2, r7)     // Catch: java.lang.Throwable -> L17
        L84:
            S0.X r0 = r0.f14691q     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L8d
            boolean r0 = r0.f14726l     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L8d
            goto L8e
        L8d:
            r3 = r5
        L8e:
            if (r3 == 0) goto L95
            java.lang.String r0 = "Error: Placement happened before lookahead."
            P0.a.b(r0)     // Catch: java.lang.Throwable -> L17
        L95:
            r9.v0(r10, r12, r13)     // Catch: java.lang.Throwable -> L17
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L17
            return
        L9b:
            r1.d0(r10)
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0859b0.Z(long, float, kotlin.jvm.functions.Function1):void");
    }

    @Override // S0.InterfaceC0858b
    public final L a() {
        return this.f14777x;
    }

    @Override // Q0.L
    public final int b(int i10) {
        O o3 = this.f14762f;
        if (!AbstractC0882q.o(o3.f14677a)) {
            p0();
            return o3.a().b(i10);
        }
        X x10 = o3.f14691q;
        Intrinsics.checkNotNull(x10);
        return x10.b(i10);
    }

    @Override // S0.InterfaceC0858b
    public final InterfaceC0858b e() {
        O o3;
        LayoutNode v10 = this.f14762f.f14677a.v();
        if (v10 == null || (o3 = v10.f20939F) == null) {
            return null;
        }
        return o3.f14690p;
    }

    public final List h0() {
        O o3 = this.f14762f;
        o3.f14677a.k0();
        boolean z5 = this.f14779z;
        j0.e eVar = this.f14778y;
        if (!z5) {
            return eVar.f();
        }
        LayoutNode layoutNode = o3.f14677a;
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (eVar.f49737c <= i11) {
                eVar.b(layoutNode2.f20939F.f14690p);
            } else {
                C0859b0 c0859b0 = layoutNode2.f20939F.f14690p;
                Object[] objArr2 = eVar.f49735a;
                Object obj = objArr2[i11];
                objArr2[i11] = c0859b0;
            }
        }
        eVar.o(layoutNode.getChildren$ui_release().size(), eVar.f49737c);
        this.f14779z = false;
        return eVar.f();
    }

    @Override // Q0.b0, Q0.L
    public final Object j() {
        return this.f14772r;
    }

    public final void k0() {
        boolean z5 = this.f14773s;
        this.f14773s = true;
        LayoutNode layoutNode = this.f14762f.f14677a;
        C0871h0 c0871h0 = layoutNode.f20938E;
        if (!z5) {
            ((androidx.compose.ui.node.a) c0871h0.f14817d).b1();
            if (layoutNode.q()) {
                LayoutNode.a0(layoutNode, true, 6);
            } else if (layoutNode.f20939F.f14681e) {
                LayoutNode.Y(layoutNode, true, 6);
            }
        }
        NodeCoordinator nodeCoordinator = ((androidx.compose.ui.node.a) c0871h0.f14817d).f20991q;
        for (NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release(); !Intrinsics.areEqual(outerCoordinator$ui_release, nodeCoordinator) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.f20991q) {
            if (outerCoordinator$ui_release.f20988I) {
                outerCoordinator$ui_release.W0();
            }
        }
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (layoutNode2.w() != Integer.MAX_VALUE) {
                layoutNode2.f20939F.f14690p.k0();
                LayoutNode.b0(layoutNode2);
            }
        }
    }

    public final void m0() {
        if (this.f14773s) {
            this.f14773s = false;
            O o3 = this.f14762f;
            LayoutNode layoutNode = o3.f14677a;
            NodeCoordinator nodeCoordinator = ((androidx.compose.ui.node.a) layoutNode.f20938E.f14817d).f20991q;
            for (NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release(); !Intrinsics.areEqual(outerCoordinator$ui_release, nodeCoordinator) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.f20991q) {
                AbstractC4836q R02 = outerCoordinator$ui_release.R0(l0.g(1048576));
                if (R02 != null && (R02.f54998a.f55001d & 1048576) != 0) {
                    boolean g8 = l0.g(1048576);
                    AbstractC4836q P02 = outerCoordinator$ui_release.P0();
                    if (g8 || (P02 = P02.f55002e) != null) {
                        for (AbstractC4836q R03 = outerCoordinator$ui_release.R0(g8); R03 != null && (R03.f55001d & 1048576) != 0; R03 = R03.f55003f) {
                            if ((R03.f55000c & 1048576) != 0) {
                                AbstractC4836q abstractC4836q = R03;
                                j0.e eVar = null;
                                while (abstractC4836q != null) {
                                    if ((abstractC4836q.f55000c & 1048576) != 0 && (abstractC4836q instanceof AbstractC0881p)) {
                                        int i10 = 0;
                                        for (AbstractC4836q abstractC4836q2 = ((AbstractC0881p) abstractC4836q).f14868p; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
                                            if ((abstractC4836q2.f55000c & 1048576) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    abstractC4836q = abstractC4836q2;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new j0.e(new AbstractC4836q[16]);
                                                    }
                                                    if (abstractC4836q != null) {
                                                        eVar.b(abstractC4836q);
                                                        abstractC4836q = null;
                                                    }
                                                    eVar.b(abstractC4836q2);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    abstractC4836q = AbstractC0880o.b(eVar);
                                }
                            }
                            if (R03 != P02) {
                            }
                        }
                    }
                }
                outerCoordinator$ui_release.h1();
            }
            j0.e A9 = o3.f14677a.A();
            Object[] objArr = A9.f49735a;
            int i11 = A9.f49737c;
            for (int i12 = 0; i12 < i11; i12++) {
                ((LayoutNode) objArr[i12]).f20939F.f14690p.m0();
            }
        }
    }

    public final void n0() {
        O o3 = this.f14762f;
        if (o3.f14688l > 0) {
            j0.e A9 = o3.f14677a.A();
            Object[] objArr = A9.f49735a;
            int i10 = A9.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                LayoutNode layoutNode = (LayoutNode) objArr[i11];
                O o10 = layoutNode.f20939F;
                boolean z5 = o10.f14686j;
                C0859b0 c0859b0 = o10.f14690p;
                if ((z5 || o10.f14687k) && !c0859b0.f14775v) {
                    layoutNode.Z(false);
                }
                c0859b0.n0();
            }
        }
    }

    @Override // S0.InterfaceC0865e0
    public final void o(boolean z5) {
        O o3 = this.f14762f;
        if (z5 != o3.a().f21010i) {
            o3.a().f21010i = z5;
            this.f14761K = true;
        }
    }

    public final void p0() {
        O o3 = this.f14762f;
        LayoutNode.a0(o3.f14677a, false, 7);
        LayoutNode layoutNode = o3.f14677a;
        LayoutNode v10 = layoutNode.v();
        if (v10 == null || layoutNode.f20935B != I.f14659c) {
            return;
        }
        int ordinal = v10.f20939F.f14680d.ordinal();
        layoutNode.f20935B = ordinal != 0 ? ordinal != 2 ? v10.f20935B : I.f14658b : I.f14657a;
    }

    @Override // S0.InterfaceC0858b
    public final void r() {
        this.f14751A = true;
        L l10 = this.f14777x;
        l10.h();
        boolean z5 = this.f14775v;
        O o3 = this.f14762f;
        if (z5) {
            j0.e A9 = o3.f14677a.A();
            Object[] objArr = A9.f49735a;
            int i10 = A9.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                LayoutNode layoutNode = (LayoutNode) objArr[i11];
                if (layoutNode.q() && layoutNode.r() == I.f14657a && LayoutNode.T(layoutNode)) {
                    LayoutNode.a0(o3.f14677a, false, 7);
                }
            }
        }
        if (this.f14776w || (!this.m && !C().f21012k && this.f14775v)) {
            this.f14775v = false;
            G g8 = o3.f14680d;
            o3.f14680d = G.f14646c;
            o3.g(false);
            LayoutNode layoutNode2 = o3.f14677a;
            w0 snapshotObserver = N.a(layoutNode2).getSnapshotObserver();
            snapshotObserver.a(layoutNode2, snapshotObserver.f14893e, this.f14754D);
            o3.f14680d = g8;
            if (C().f21012k && o3.f14686j) {
                requestLayout();
            }
            this.f14776w = false;
        }
        if (l10.f14667d) {
            l10.f14668e = true;
        }
        if (l10.f14665b && l10.e()) {
            l10.g();
        }
        this.f14751A = false;
    }

    @Override // S0.InterfaceC0858b
    public final void requestLayout() {
        LayoutNode layoutNode = this.f14762f.f14677a;
        F f6 = LayoutNode.f20930Q;
        layoutNode.Z(false);
    }

    public final void s0() {
        this.f14756F = true;
        O o3 = this.f14762f;
        LayoutNode v10 = o3.f14677a.v();
        float f6 = C().f20981B;
        LayoutNode layoutNode = o3.f14677a;
        NodeCoordinator outerCoordinator$ui_release = layoutNode.getOuterCoordinator$ui_release();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) layoutNode.f20938E.f14817d;
        while (outerCoordinator$ui_release != aVar) {
            Intrinsics.b(outerCoordinator$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            androidx.compose.ui.node.b bVar = (androidx.compose.ui.node.b) outerCoordinator$ui_release;
            f6 += bVar.f20981B;
            outerCoordinator$ui_release = bVar.f20991q;
        }
        if (f6 != this.f14755E) {
            this.f14755E = f6;
            if (v10 != null) {
                v10.R();
            }
            if (v10 != null) {
                v10.D();
            }
        }
        if (this.f14773s) {
            ((androidx.compose.ui.node.a) layoutNode.f20938E.f14817d).b1();
        } else {
            if (v10 != null) {
                v10.D();
            }
            k0();
            if (this.f14763g && v10 != null) {
                v10.Z(false);
            }
        }
        if (v10 != null) {
            O o10 = v10.f20939F;
            if (!this.f14763g && o10.f14680d == G.f14646c) {
                if (this.f14765i != Integer.MAX_VALUE) {
                    P0.a.b("Place was called on a node which was placed already");
                }
                int i10 = o10.f14685i;
                this.f14765i = i10;
                o10.f14685i = i10 + 1;
            }
        } else {
            this.f14765i = 0;
        }
        r();
    }

    @Override // S0.InterfaceC0858b
    public final boolean t() {
        return this.f14773s;
    }

    public final void u0(long j10) {
        O o3 = this.f14762f;
        G g8 = o3.f14680d;
        LayoutNode layoutNode = o3.f14677a;
        G g9 = G.f14648e;
        if (g8 != g9) {
            P0.a.b("layout state is not idle before measure starts");
        }
        this.f14752B = j10;
        G g10 = G.f14644a;
        o3.f14680d = g10;
        this.u = false;
        w0 snapshotObserver = N.a(layoutNode).getSnapshotObserver();
        snapshotObserver.a(layoutNode, snapshotObserver.f14891c, this.f14753C);
        if (o3.f14680d == g10) {
            this.f14775v = true;
            this.f14776w = true;
            o3.f14680d = g9;
        }
    }

    public final void v0(long j10, float f6, Function1 function1) {
        O o3 = this.f14762f;
        LayoutNode layoutNode = o3.f14677a;
        LayoutNode layoutNode2 = o3.f14677a;
        if (layoutNode.f20949P) {
            P0.a.a("place is called on a deactivated node");
        }
        o3.f14680d = G.f14646c;
        this.n = j10;
        this.f14770p = f6;
        this.f14769o = function1;
        this.f14756F = false;
        u0 a2 = N.a(layoutNode2);
        if (this.f14775v || !this.f14773s) {
            this.f14777x.f14670g = false;
            o3.f(false);
            this.f14757G = function1;
            this.f14758H = j10;
            this.f14759I = f6;
            w0 snapshotObserver = a2.getSnapshotObserver();
            snapshotObserver.a(layoutNode2, snapshotObserver.f14894f, this.f14760J);
        } else {
            NodeCoordinator a10 = o3.a();
            a10.f1(q1.n.c(j10, a10.f12601e), f6, function1);
            s0();
        }
        o3.f14680d = G.f14648e;
        this.f14767k = true;
    }

    @Override // Q0.L
    public final int x(int i10) {
        O o3 = this.f14762f;
        if (!AbstractC0882q.o(o3.f14677a)) {
            p0();
            return o3.a().x(i10);
        }
        X x10 = o3.f14691q;
        Intrinsics.checkNotNull(x10);
        return x10.x(i10);
    }

    public final boolean y0(long j10) {
        boolean z5;
        long j11;
        O o3 = this.f14762f;
        LayoutNode layoutNode = o3.f14677a;
        LayoutNode layoutNode2 = o3.f14677a;
        try {
            if (layoutNode.f20949P) {
                P0.a.a("measure is called on a deactivated node");
            }
            u0 a2 = N.a(layoutNode2);
            LayoutNode v10 = layoutNode2.v();
            boolean z6 = true;
            if (!layoutNode2.f20937D && (v10 == null || !v10.f20937D)) {
                z5 = false;
                layoutNode2.f20937D = z5;
                if (!layoutNode2.q() && C4631c.b(this.f12600d, j10)) {
                    ((AndroidComposeView) a2).i(layoutNode2, false);
                    layoutNode2.c0();
                    return false;
                }
                this.f14777x.f14669f = false;
                N(C0866f.f14794l);
                this.f14766j = true;
                j11 = o3.a().f12599c;
                e0(j10);
                u0(j10);
                if (q1.r.a(o3.a().f12599c, j11) && o3.a().f12597a == this.f12597a && o3.a().f12598b == this.f12598b) {
                    z6 = false;
                }
                c0((o3.a().f12598b & 4294967295L) | (o3.a().f12597a << 32));
                return z6;
            }
            z5 = true;
            layoutNode2.f20937D = z5;
            if (!layoutNode2.q()) {
                ((AndroidComposeView) a2).i(layoutNode2, false);
                layoutNode2.c0();
                return false;
            }
            this.f14777x.f14669f = false;
            N(C0866f.f14794l);
            this.f14766j = true;
            j11 = o3.a().f12599c;
            e0(j10);
            u0(j10);
            if (q1.r.a(o3.a().f12599c, j11)) {
                z6 = false;
            }
            c0((o3.a().f12598b & 4294967295L) | (o3.a().f12597a << 32));
            return z6;
        } catch (Throwable th2) {
            layoutNode.d0(th2);
            throw null;
        }
    }
}
