package S0;

import T0.C0928t;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;
import t0.AbstractC4836q;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final LayoutNode f14739a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14741c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14742d;

    /* renamed from: i, reason: collision with root package name */
    public C4631c f14747i;

    /* renamed from: b, reason: collision with root package name */
    public final C5066c f14740b = new C5066c(15);

    /* renamed from: e, reason: collision with root package name */
    public final Y.i f14743e = new Y.i(26);

    /* renamed from: f, reason: collision with root package name */
    public final j0.e f14744f = new j0.e(new t0[16]);

    /* renamed from: g, reason: collision with root package name */
    public final long f14745g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final j0.e f14746h = new j0.e(new Y[16]);

    public Z(LayoutNode layoutNode) {
        this.f14739a = layoutNode;
    }

    public static boolean b(LayoutNode layoutNode, C4631c c4631c) {
        boolean u02;
        LayoutNode layoutNode2 = layoutNode.f20956g;
        O o3 = layoutNode.f20939F;
        if (layoutNode2 == null) {
            return false;
        }
        if (c4631c != null) {
            if (layoutNode2 != null) {
                X x10 = o3.f14691q;
                Intrinsics.checkNotNull(x10);
                u02 = x10.u0(c4631c.f54243a);
            }
            u02 = false;
        } else {
            X x11 = o3.f14691q;
            C4631c c4631c2 = x11 != null ? x11.n : null;
            if (c4631c2 != null && layoutNode2 != null) {
                Intrinsics.checkNotNull(x11);
                u02 = x11.u0(c4631c2.f54243a);
            }
            u02 = false;
        }
        LayoutNode v10 = layoutNode.v();
        if (u02 && v10 != null) {
            if (v10.f20956g == null) {
                LayoutNode.a0(v10, false, 3);
                return u02;
            }
            if (layoutNode.s() == I.f14657a) {
                LayoutNode.Y(v10, false, 3);
                return u02;
            }
            if (layoutNode.s() == I.f14658b) {
                v10.X(false);
            }
        }
        return u02;
    }

    public static boolean c(LayoutNode layoutNode, C4631c c4631c) {
        boolean S6 = c4631c != null ? layoutNode.S(c4631c) : LayoutNode.T(layoutNode);
        LayoutNode v10 = layoutNode.v();
        if (S6 && v10 != null) {
            if (layoutNode.r() == I.f14657a) {
                LayoutNode.a0(v10, false, 3);
                return S6;
            }
            if (layoutNode.r() == I.f14658b) {
                v10.Z(false);
            }
        }
        return S6;
    }

    public static boolean h(LayoutNode layoutNode) {
        X x10;
        L l10;
        if (layoutNode.f20939F.f14681e) {
            return (layoutNode.s() == I.f14659c && ((x10 = layoutNode.f20939F.f14691q) == null || (l10 = x10.f14730r) == null || !l10.e())) ? false : true;
        }
        return false;
    }

    public static boolean i(LayoutNode layoutNode) {
        if (!layoutNode.q()) {
            return false;
        }
        do {
            if (layoutNode.r() == I.f14659c && !layoutNode.f20939F.f14690p.f14777x.e()) {
                LayoutNode v10 = layoutNode.v();
                if ((v10 != null ? v10.f20939F.f14680d : null) != G.f14644a) {
                    return false;
                }
            }
            layoutNode = layoutNode.v();
            if (layoutNode == null) {
                return false;
            }
        } while (!layoutNode.K());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r4 < r2) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r8) {
        /*
            r7 = this;
            r0 = 1
            Y.i r1 = r7.f14743e
            if (r8 == 0) goto L17
            java.lang.Object r8 = r1.f18534a
            j0.e r8 = (j0.e) r8
            androidx.compose.ui.node.LayoutNode r2 = r7.f14739a
            int r3 = r2.f20948O
            if (r3 <= 0) goto L17
            r8.g()
            r8.b(r2)
            r2.f20947N = r0
        L17:
            java.lang.Object r8 = r1.f18534a
            j0.e r8 = (j0.e) r8
            int r2 = r8.f49737c
            if (r2 == 0) goto L62
            S0.q0 r3 = S0.q0.f14872b
            java.lang.Object[] r4 = r8.f49735a
            r5 = 0
            kotlin.collections.ArraysKt.b0(r4, r3, r5, r2)
            int r2 = r8.f49737c
            java.lang.Object r3 = r1.f18535b
            androidx.compose.ui.node.LayoutNode[] r3 = (androidx.compose.ui.node.LayoutNode[]) r3
            if (r3 == 0) goto L32
            int r4 = r3.length
            if (r4 >= r2) goto L3a
        L32:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r2)
            androidx.compose.ui.node.LayoutNode[] r3 = new androidx.compose.ui.node.LayoutNode[r3]
        L3a:
            r4 = 0
            r1.f18535b = r4
        L3d:
            if (r5 >= r2) goto L48
            java.lang.Object[] r6 = r8.f49735a
            r6 = r6[r5]
            r3[r5] = r6
            int r5 = r5 + 1
            goto L3d
        L48:
            r8.g()
            int r2 = r2 - r0
        L4c:
            r8 = -1
            if (r8 >= r2) goto L60
            r8 = r3[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r0 = r8.f20947N
            if (r0 == 0) goto L5b
            Y.i.F0(r8)
        L5b:
            r3[r2] = r4
            int r2 = r2 + (-1)
            goto L4c
        L60:
            r1.f18535b = r3
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.Z.a(boolean):void");
    }

    public final void d() {
        j0.e eVar = this.f14746h;
        int i10 = eVar.f49737c;
        if (i10 != 0) {
            Object[] objArr = eVar.f49735a;
            for (int i11 = 0; i11 < i10; i11++) {
                Y y6 = (Y) objArr[i11];
                LayoutNode layoutNode = y6.f14736a;
                boolean z5 = y6.f14738c;
                LayoutNode layoutNode2 = y6.f14736a;
                if (layoutNode.J()) {
                    if (y6.f14737b) {
                        LayoutNode.Y(layoutNode2, z5, 2);
                    } else {
                        LayoutNode.a0(layoutNode2, z5, 2);
                    }
                }
            }
            eVar.g();
        }
    }

    public final void e(LayoutNode layoutNode) {
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (Intrinsics.areEqual(layoutNode2.L(), Boolean.TRUE) && !layoutNode2.f20949P) {
                if (this.f14740b.y(layoutNode2)) {
                    layoutNode2.M();
                }
                e(layoutNode2);
            }
        }
    }

    public final void f(LayoutNode layoutNode, boolean z5) {
        if (!this.f14741c) {
            P0.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z5 ? layoutNode.f20939F.f14681e : layoutNode.q()) {
            P0.a.a("node not yet measured");
        }
        g(layoutNode, z5);
    }

    public final void g(LayoutNode layoutNode, boolean z5) {
        X x10;
        L l10;
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if ((!z5 && (layoutNode2.r() == I.f14657a || layoutNode2.f20939F.f14690p.f14777x.e())) || (z5 && (layoutNode2.s() == I.f14657a || ((x10 = layoutNode2.f20939F.f14691q) != null && (l10 = x10.f14730r) != null && l10.e())))) {
                boolean o3 = AbstractC0882q.o(layoutNode2);
                O o10 = layoutNode2.f20939F;
                if (o3 && !z5) {
                    if (o10.f14681e && this.f14740b.y(layoutNode2)) {
                        m(layoutNode2, true, false);
                    } else {
                        f(layoutNode2, true);
                    }
                }
                if (z5 ? o10.f14681e : layoutNode2.q()) {
                    m(layoutNode2, z5, false);
                }
                if (!(z5 ? o10.f14681e : layoutNode2.q())) {
                    g(layoutNode2, z5);
                }
            }
        }
        if (z5 ? layoutNode.f20939F.f14681e : layoutNode.q()) {
            m(layoutNode, z5, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [t0.q] */
    public final boolean j(C0928t c0928t) {
        boolean z5;
        AbstractC4836q abstractC4836q;
        AbstractC4836q abstractC4836q2;
        boolean z6;
        LayoutNode layoutNode;
        boolean z10;
        C5066c c5066c = this.f14740b;
        LayoutNode layoutNode2 = this.f14739a;
        if (!layoutNode2.J()) {
            P0.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!layoutNode2.K()) {
            P0.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f14741c) {
            P0.a.a("performMeasureAndLayout called during measure layout");
        }
        int i10 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        if (this.f14747i != null) {
            this.f14741c = true;
            this.f14742d = true;
            try {
                boolean C9 = c5066c.C();
                P2.u uVar = (P2.u) c5066c.f56856b;
                if (C9) {
                    z5 = false;
                    while (true) {
                        P2.u uVar2 = (P2.u) c5066c.f56858d;
                        P2.u uVar3 = (P2.u) c5066c.f56857c;
                        if (!((E0) uVar.f12196b).isEmpty()) {
                            layoutNode = (LayoutNode) ((E0) uVar.f12196b).first();
                            uVar.W(layoutNode);
                            z10 = layoutNode.f20956g != null;
                            z6 = false;
                        } else if (!((E0) uVar3.f12196b).isEmpty()) {
                            layoutNode = (LayoutNode) ((E0) uVar3.f12196b).first();
                            uVar3.W(layoutNode);
                            z10 = layoutNode.f20956g != null;
                            z6 = true;
                        } else {
                            if (((E0) uVar2.f12196b).isEmpty()) {
                                break;
                            }
                            LayoutNode layoutNode3 = (LayoutNode) ((E0) uVar2.f12196b).first();
                            uVar2.W(layoutNode3);
                            z6 = true;
                            layoutNode = layoutNode3;
                            z10 = false;
                        }
                        boolean m = m(layoutNode, z10, z6);
                        if (!z6) {
                            if (layoutNode.f20939F.f14682f) {
                                c5066c.r(layoutNode, EnumC0890z.f14902b);
                            }
                            if (layoutNode.p()) {
                                c5066c.r(layoutNode, EnumC0890z.f14904d);
                            }
                        }
                        if (layoutNode == layoutNode2 && m) {
                            z5 = true;
                        }
                    }
                    if (c0928t != null) {
                        c0928t.invoke();
                    }
                } else {
                    z5 = false;
                }
            } finally {
            }
        } else {
            z5 = false;
        }
        j0.e eVar = this.f14744f;
        Object[] objArr = eVar.f49735a;
        int i11 = eVar.f49737c;
        int i12 = 0;
        while (i12 < i11) {
            C0871h0 c0871h0 = ((LayoutNode) ((t0) objArr[i12])).f20938E;
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) c0871h0.f14817d;
            boolean g8 = l0.g(128);
            if (g8) {
                abstractC4836q = aVar.f21001R;
            } else {
                abstractC4836q = aVar.f21001R.f55002e;
                if (abstractC4836q == null) {
                    i12++;
                    i10 = 0;
                }
            }
            C0866f c0866f = NodeCoordinator.f20973K;
            AbstractC4836q R02 = aVar.R0(g8);
            while (R02 != null && (R02.f55001d & 128) != 0) {
                if ((R02.f55000c & 128) != 0) {
                    AbstractC0881p abstractC0881p = R02;
                    j0.e eVar2 = null;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof B) {
                            ((B) abstractC0881p).c0((androidx.compose.ui.node.a) c0871h0.f14817d);
                        } else if ((abstractC0881p.f55000c & 128) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                            abstractC4836q2 = abstractC0881p;
                            eVar2 = eVar2;
                            while (abstractC4836q3 != null) {
                                if ((abstractC4836q3.f55000c & 128) != 0) {
                                    i10++;
                                    eVar2 = eVar2;
                                    if (i10 == 1) {
                                        abstractC4836q2 = abstractC4836q3;
                                    } else {
                                        if (eVar2 == null) {
                                            eVar2 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC4836q2 != null) {
                                            eVar2.b(abstractC4836q2);
                                            abstractC4836q2 = null;
                                        }
                                        eVar2.b(abstractC4836q3);
                                    }
                                }
                                abstractC4836q3 = abstractC4836q3.f55003f;
                                abstractC4836q2 = abstractC4836q2;
                                eVar2 = eVar2;
                            }
                            if (i10 == 1) {
                                i10 = 0;
                                abstractC0881p = abstractC4836q2;
                                eVar2 = eVar2;
                            }
                        }
                        abstractC4836q2 = AbstractC0880o.b(eVar2);
                        i10 = 0;
                        abstractC0881p = abstractC4836q2;
                        eVar2 = eVar2;
                    }
                }
                if (R02 != abstractC4836q) {
                    R02 = R02.f55003f;
                    i10 = 0;
                }
            }
            i12++;
            i10 = 0;
        }
        eVar.g();
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final void k(LayoutNode layoutNode, long j10) {
        AbstractC4836q abstractC4836q;
        AbstractC4836q abstractC4836q2;
        if (layoutNode.f20949P) {
            return;
        }
        LayoutNode layoutNode2 = this.f14739a;
        if (Intrinsics.areEqual(layoutNode, layoutNode2)) {
            P0.a.a("measureAndLayout called on root");
        }
        if (!layoutNode2.J()) {
            P0.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!layoutNode2.K()) {
            P0.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f14741c) {
            P0.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z5 = false;
        if (this.f14747i != null) {
            this.f14741c = true;
            this.f14742d = false;
            try {
                C5066c c5066c = this.f14740b;
                ((P2.u) c5066c.f56856b).W(layoutNode);
                ((P2.u) c5066c.f56857c).W(layoutNode);
                ((P2.u) c5066c.f56858d).W(layoutNode);
                if ((b(layoutNode, new C4631c(j10)) || layoutNode.f20939F.f14682f) && Intrinsics.areEqual(layoutNode.L(), Boolean.TRUE)) {
                    layoutNode.M();
                }
                e(layoutNode);
                c(layoutNode, new C4631c(j10));
                if (layoutNode.p() && layoutNode.K()) {
                    layoutNode.W();
                    Y.i iVar = this.f14743e;
                    iVar.getClass();
                    if (layoutNode.f20948O > 0) {
                        ((j0.e) iVar.f18534a).b(layoutNode);
                        layoutNode.f20947N = true;
                    }
                }
                d();
            } finally {
            }
        }
        j0.e eVar = this.f14744f;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        int i11 = 0;
        while (i11 < i10) {
            C0871h0 c0871h0 = ((LayoutNode) ((t0) objArr[i11])).f20938E;
            androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) c0871h0.f14817d;
            boolean g8 = l0.g(128);
            if (g8) {
                abstractC4836q = aVar.f21001R;
            } else {
                abstractC4836q = aVar.f21001R.f55002e;
                if (abstractC4836q == null) {
                    i11++;
                    z5 = false;
                }
            }
            C0866f c0866f = NodeCoordinator.f20973K;
            AbstractC4836q R02 = aVar.R0(g8);
            while (R02 != null && (R02.f55001d & 128) != 0) {
                if ((R02.f55000c & 128) != 0) {
                    AbstractC0881p abstractC0881p = R02;
                    j0.e eVar2 = null;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof B) {
                            ((B) abstractC0881p).c0((androidx.compose.ui.node.a) c0871h0.f14817d);
                        } else if ((abstractC0881p.f55000c & 128) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q3 = abstractC0881p.f14868p;
                            ?? r15 = z5;
                            abstractC4836q2 = abstractC0881p;
                            eVar2 = eVar2;
                            while (abstractC4836q3 != null) {
                                if ((abstractC4836q3.f55000c & 128) != 0) {
                                    r15++;
                                    eVar2 = eVar2;
                                    if (r15 == 1) {
                                        abstractC4836q2 = abstractC4836q3;
                                    } else {
                                        if (eVar2 == null) {
                                            eVar2 = new j0.e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC4836q2 != null) {
                                            eVar2.b(abstractC4836q2);
                                            abstractC4836q2 = null;
                                        }
                                        eVar2.b(abstractC4836q3);
                                    }
                                }
                                abstractC4836q3 = abstractC4836q3.f55003f;
                                abstractC4836q2 = abstractC4836q2;
                                eVar2 = eVar2;
                                r15 = r15;
                            }
                            if (r15 == 1) {
                                z5 = false;
                                abstractC0881p = abstractC4836q2;
                                eVar2 = eVar2;
                            }
                        }
                        abstractC4836q2 = AbstractC0880o.b(eVar2);
                        z5 = false;
                        abstractC0881p = abstractC4836q2;
                        eVar2 = eVar2;
                    }
                }
                if (R02 != abstractC4836q) {
                    R02 = R02.f55003f;
                    z5 = false;
                }
            }
            i11++;
            z5 = false;
        }
        eVar.g();
    }

    public final void l() {
        C5066c c5066c = this.f14740b;
        if (c5066c.C()) {
            LayoutNode layoutNode = this.f14739a;
            if (!layoutNode.J()) {
                P0.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!layoutNode.K()) {
                P0.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f14741c) {
                P0.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f14747i != null) {
                this.f14741c = true;
                this.f14742d = false;
                try {
                    if (!((E0) ((P2.u) c5066c.f56858d).f12196b).isEmpty() && !((E0) ((P2.u) c5066c.f56856b).f12196b).isEmpty()) {
                        if (layoutNode.f20956g != null) {
                            o(layoutNode, true);
                        } else {
                            n(layoutNode);
                        }
                    }
                    o(layoutNode, false);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        this.f14741c = false;
                        this.f14742d = false;
                    }
                }
            }
        }
    }

    public final boolean m(LayoutNode layoutNode, boolean z5, boolean z6) {
        C4631c c4631c;
        boolean z10;
        Q0.a0 placementScope;
        androidx.compose.ui.node.a aVar;
        LayoutNode v10;
        X x10;
        L l10;
        boolean z11 = layoutNode.f20949P;
        O o3 = layoutNode.f20939F;
        if (z11 || (!layoutNode.K() && !o3.f14690p.f14774t && !i(layoutNode) && !Intrinsics.areEqual(layoutNode.L(), Boolean.TRUE) && !h(layoutNode) && !o3.f14690p.f14777x.e() && ((x10 = o3.f14691q) == null || (l10 = x10.f14730r) == null || !l10.e()))) {
            return false;
        }
        LayoutNode layoutNode2 = this.f14739a;
        if (layoutNode == layoutNode2) {
            c4631c = this.f14747i;
            Intrinsics.checkNotNull(c4631c);
        } else {
            c4631c = null;
        }
        if (z5) {
            z10 = o3.f14681e ? b(layoutNode, c4631c) : false;
            if (z6 && ((z10 || o3.f14682f) && Intrinsics.areEqual(layoutNode.L(), Boolean.TRUE))) {
                layoutNode.M();
            }
        } else {
            boolean c2 = layoutNode.q() ? c(layoutNode, c4631c) : false;
            if (z6 && layoutNode.p() && (layoutNode == layoutNode2 || ((v10 = layoutNode.v()) != null && v10.K() && o3.f14690p.f14774t))) {
                if (layoutNode == layoutNode2) {
                    if (layoutNode.f20935B == I.f14659c) {
                        layoutNode.f();
                    }
                    LayoutNode v11 = layoutNode.v();
                    if (v11 == null || (aVar = (androidx.compose.ui.node.a) v11.f20938E.f14817d) == null || (placementScope = aVar.f21013l) == null) {
                        placementScope = N.a(layoutNode).getPlacementScope();
                    }
                    Q0.a0.i(placementScope, o3.f14690p, 0, 0);
                } else {
                    layoutNode.W();
                }
                Y.i iVar = this.f14743e;
                iVar.getClass();
                if (layoutNode.f20948O > 0) {
                    ((j0.e) iVar.f18534a).b(layoutNode);
                    layoutNode.f20947N = true;
                }
                N.a(layoutNode).getRectManager().e(layoutNode);
            }
            z10 = c2;
        }
        d();
        return z10;
    }

    public final void n(LayoutNode layoutNode) {
        j0.e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (layoutNode2.r() == I.f14657a || layoutNode2.f20939F.f14690p.f14777x.e()) {
                if (AbstractC0882q.o(layoutNode2)) {
                    o(layoutNode2, true);
                } else {
                    n(layoutNode2);
                }
            }
        }
    }

    public final void o(LayoutNode layoutNode, boolean z5) {
        C4631c c4631c;
        if (layoutNode.f20949P) {
            return;
        }
        if (layoutNode == this.f14739a) {
            c4631c = this.f14747i;
            Intrinsics.checkNotNull(c4631c);
        } else {
            c4631c = null;
        }
        if (z5) {
            b(layoutNode, c4631c);
        } else {
            c(layoutNode, c4631c);
        }
    }

    public final boolean p(LayoutNode layoutNode, boolean z5) {
        int ordinal = layoutNode.f20939F.f14680d.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2 || ordinal == 3) {
                this.f14746h.b(new Y(layoutNode, false, z5));
            } else {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!layoutNode.q() || z5) {
                    layoutNode.f20939F.f14690p.u = true;
                    if (!layoutNode.f20949P && (layoutNode.K() || i(layoutNode))) {
                        LayoutNode v10 = layoutNode.v();
                        if (v10 == null || !v10.q()) {
                            this.f14740b.r(layoutNode, EnumC0890z.f14903c);
                        }
                        if (!this.f14742d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void q(long j10) {
        C4631c c4631c = this.f14747i;
        if (c4631c == null ? false : C4631c.b(c4631c.f54243a, j10)) {
            return;
        }
        if (this.f14741c) {
            P0.a.a("updateRootConstraints called while measuring");
        }
        this.f14747i = new C4631c(j10);
        LayoutNode layoutNode = this.f14739a;
        LayoutNode layoutNode2 = layoutNode.f20956g;
        O o3 = layoutNode.f20939F;
        if (layoutNode2 != null) {
            o3.f14681e = true;
        }
        o3.f14690p.u = true;
        this.f14740b.r(layoutNode, layoutNode2 != null ? EnumC0890z.f14901a : EnumC0890z.f14903c);
    }
}
