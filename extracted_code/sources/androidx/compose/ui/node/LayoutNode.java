package androidx.compose.ui.node;

import A.D;
import A.P;
import A0.InterfaceC0074s;
import E6.m;
import I3.d;
import P2.u;
import Q0.M;
import Q0.S;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0859b0;
import S0.C0866f;
import S0.C0869g0;
import S0.C0871h0;
import S0.C0874j;
import S0.C0887w;
import S0.E;
import S0.F;
import S0.F0;
import S0.I;
import S0.InterfaceC0877l;
import S0.J;
import S0.K;
import S0.L;
import S0.N;
import S0.O;
import S0.U;
import S0.X;
import S0.Z;
import S0.s0;
import S0.t0;
import S0.u0;
import S0.v0;
import S0.w0;
import S0.z0;
import T0.AbstractC0939y0;
import T0.c1;
import Y.i;
import a1.AbstractC1115o;
import a1.C1111k;
import a1.InterfaceC1113m;
import a1.v;
import androidx.compose.ui.platform.AndroidComposeView;
import b1.C1427a;
import h0.C3474b;
import h0.C3514z;
import h0.H0;
import h0.InterfaceC3470A;
import h0.InterfaceC3475b0;
import h0.InterfaceC3490j;
import h0.P0;
import j0.e;
import j6.C3927b;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mi.AbstractC4307q;
import p0.f;
import q1.C4631c;
import q1.InterfaceC4633e;
import q1.n;
import q1.t;
import s0.AbstractC4760c;
import s0.AbstractC4762e;
import s0.C4761d;
import t0.AbstractC4836q;
import t0.C4831l;
import t0.C4834o;
import t0.InterfaceC4835p;
import t0.InterfaceC4837r;
import t1.q;
import vi.C5066c;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u00022\u00020\u0006:\u0003\u0015\u0016\u0017J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Lh0/j;", "", "LS0/v0;", "La1/m;", "LS0/l;", "LS0/t0;", "instance", "", "j", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/String;", "", "getChildren$ui_release", "()Ljava/util/List;", "children", "Landroidx/compose/ui/node/NodeCoordinator;", "getOuterCoordinator$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "outerCoordinator", "getChildrenInfo", "childrenInfo", "S0/H", "S0/G", "S0/I", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LayoutNode implements InterfaceC3490j, v0, InterfaceC1113m, InterfaceC0877l, t0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final F f20930Q = new F("Undefined intrinsics block and it is required");

    /* renamed from: R, reason: collision with root package name */
    public static final C0874j f20931R = C0874j.f14833e;

    /* renamed from: S, reason: collision with root package name */
    public static final E f20932S = new E();

    /* renamed from: T, reason: collision with root package name */
    public static final d f20933T = new d(8);

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC3470A f20934A;

    /* renamed from: B, reason: collision with root package name */
    public I f20935B;

    /* renamed from: C, reason: collision with root package name */
    public I f20936C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f20937D;

    /* renamed from: E, reason: collision with root package name */
    public final C0871h0 f20938E;

    /* renamed from: F, reason: collision with root package name */
    public final O f20939F;

    /* renamed from: G, reason: collision with root package name */
    public Q0.I f20940G;

    /* renamed from: H, reason: collision with root package name */
    public NodeCoordinator f20941H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f20942I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC4837r f20943J;

    /* renamed from: K, reason: collision with root package name */
    public InterfaceC4837r f20944K;

    /* renamed from: L, reason: collision with root package name */
    public t1.c f20945L;

    /* renamed from: M, reason: collision with root package name */
    public M0.E f20946M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f20947N;

    /* renamed from: O, reason: collision with root package name */
    public int f20948O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f20949P;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f20950a;

    /* renamed from: b, reason: collision with root package name */
    public int f20951b;

    /* renamed from: c, reason: collision with root package name */
    public long f20952c;

    /* renamed from: d, reason: collision with root package name */
    public long f20953d;

    /* renamed from: e, reason: collision with root package name */
    public long f20954e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20955f;

    /* renamed from: g, reason: collision with root package name */
    public LayoutNode f20956g;

    /* renamed from: h, reason: collision with root package name */
    public int f20957h;

    /* renamed from: i, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f20958i;

    /* renamed from: j, reason: collision with root package name */
    public e f20959j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f20960k;

    /* renamed from: l, reason: collision with root package name */
    public LayoutNode f20961l;
    public u0 m;
    public q n;

    /* renamed from: o, reason: collision with root package name */
    public int f20962o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f20963p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f20964q;

    /* renamed from: r, reason: collision with root package name */
    public C1111k f20965r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f20966s;

    /* renamed from: t, reason: collision with root package name */
    public final e f20967t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public M f20968v;

    /* renamed from: w, reason: collision with root package name */
    public i f20969w;

    /* renamed from: x, reason: collision with root package name */
    public InterfaceC4633e f20970x;

    /* renamed from: y, reason: collision with root package name */
    public t f20971y;

    /* renamed from: z, reason: collision with root package name */
    public c1 f20972z;

    public LayoutNode(int i10) {
        this((i10 & 1) == 0, AbstractC1115o.f19664a.addAndGet(1));
    }

    public static boolean T(LayoutNode layoutNode) {
        C0859b0 c0859b0 = layoutNode.f20939F.f14690p;
        return layoutNode.S(c0859b0.f14766j ? new C4631c(c0859b0.f12600d) : null);
    }

    public static void Y(LayoutNode layoutNode, boolean z5, int i10) {
        LayoutNode v10;
        if ((i10 & 1) != 0) {
            z5 = false;
        }
        boolean z6 = (i10 & 2) != 0;
        boolean z10 = (i10 & 4) != 0;
        if (layoutNode.f20956g == null) {
            P0.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        u0 u0Var = layoutNode.m;
        if (u0Var == null || layoutNode.f20963p || layoutNode.f20950a) {
            return;
        }
        ((AndroidComposeView) u0Var).w(layoutNode, true, z5, z6);
        if (z10) {
            X x10 = layoutNode.f20939F.f14691q;
            Intrinsics.checkNotNull(x10);
            O o3 = x10.f14720f;
            LayoutNode v11 = o3.f14677a.v();
            I i11 = o3.f14677a.f20935B;
            if (v11 == null || i11 == I.f14659c) {
                return;
            }
            while (v11.f20935B == i11 && (v10 = v11.v()) != null) {
                v11 = v10;
            }
            int ordinal = i11.ordinal();
            if (ordinal == 0) {
                if (v11.f20956g != null) {
                    Y(v11, z5, 6);
                    return;
                } else {
                    a0(v11, z5, 6);
                    return;
                }
            }
            if (ordinal != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (v11.f20956g != null) {
                v11.X(z5);
            } else {
                v11.Z(z5);
            }
        }
    }

    public static void a0(LayoutNode layoutNode, boolean z5, int i10) {
        u0 u0Var;
        LayoutNode v10;
        if ((i10 & 1) != 0) {
            z5 = false;
        }
        boolean z6 = (i10 & 2) != 0;
        boolean z10 = (i10 & 4) != 0;
        if (layoutNode.f20963p || layoutNode.f20950a || (u0Var = layoutNode.m) == null) {
            return;
        }
        ((AndroidComposeView) u0Var).w(layoutNode, false, z5, z6);
        if (z10) {
            O o3 = layoutNode.f20939F.f14690p.f14762f;
            LayoutNode v11 = o3.f14677a.v();
            I i11 = o3.f14677a.f20935B;
            if (v11 == null || i11 == I.f14659c) {
                return;
            }
            while (v11.f20935B == i11 && (v10 = v11.v()) != null) {
                v11 = v10;
            }
            int ordinal = i11.ordinal();
            if (ordinal == 0) {
                a0(v11, z5, 6);
            } else {
                if (ordinal != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                v11.Z(z5);
            }
        }
    }

    public static void b0(LayoutNode layoutNode) {
        O o3 = layoutNode.f20939F;
        if (J.f14661a[o3.f14680d.ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + o3.f14680d);
        }
        if (o3.f14681e) {
            Y(layoutNode, true, 6);
            return;
        }
        if (o3.f14682f) {
            layoutNode.X(true);
        }
        if (layoutNode.q()) {
            a0(layoutNode, true, 6);
        } else if (layoutNode.p()) {
            layoutNode.Z(true);
        }
    }

    private final String j(LayoutNode instance) {
        StringBuilder sb2 = new StringBuilder("Cannot insert ");
        sb2.append(instance);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(g(0));
        sb2.append(" Other tree: ");
        LayoutNode layoutNode = instance.f20961l;
        sb2.append(layoutNode != null ? layoutNode.g(0) : null);
        return sb2.toString();
    }

    public final e A() {
        k0();
        if (this.f20957h == 0) {
            return (e) this.f20958i.f49152b;
        }
        e eVar = this.f20959j;
        Intrinsics.checkNotNull(eVar);
        return eVar;
    }

    public final void B(long j10, C0887w c0887w, int i10, boolean z5) {
        NodeCoordinator outerCoordinator$ui_release = getOuterCoordinator$ui_release();
        C0866f c0866f = NodeCoordinator.f20973K;
        getOuterCoordinator$ui_release().U0(NodeCoordinator.f20978P, outerCoordinator$ui_release.M0(j10), c0887w, i10, z5);
    }

    public final void C(int i10, LayoutNode layoutNode) {
        if (layoutNode.f20961l != null && layoutNode.m != null) {
            P0.a.b(j(layoutNode));
        }
        layoutNode.f20961l = this;
        io.sentry.internal.debugmeta.b bVar = this.f20958i;
        ((e) bVar.f49152b).a(i10, layoutNode);
        ((D) bVar.f49153c).invoke();
        R();
        if (layoutNode.f20950a) {
            this.f20957h++;
        }
        I();
        u0 u0Var = this.m;
        if (u0Var != null) {
            layoutNode.d(u0Var);
        }
        if (layoutNode.f20939F.f14688l > 0) {
            O o3 = this.f20939F;
            o3.d(o3.f14688l + 1);
        }
        if (layoutNode.f20948O > 0) {
            f0(this.f20948O + 1);
        }
    }

    public final void D() {
        if (this.f20942I) {
            NodeCoordinator nodeCoordinator = (a) this.f20938E.f14817d;
            NodeCoordinator nodeCoordinator2 = getOuterCoordinator$ui_release().f20992r;
            this.f20941H = null;
            while (true) {
                if (Intrinsics.areEqual(nodeCoordinator, nodeCoordinator2)) {
                    break;
                }
                if ((nodeCoordinator != null ? nodeCoordinator.f20989J : null) != null) {
                    this.f20941H = nodeCoordinator;
                    break;
                }
                nodeCoordinator = nodeCoordinator != null ? nodeCoordinator.f20992r : null;
            }
        }
        NodeCoordinator nodeCoordinator3 = this.f20941H;
        if (nodeCoordinator3 != null && nodeCoordinator3.f20989J == null) {
            throw AbstractC4307q.j("layer was not set");
        }
        if (nodeCoordinator3 != null) {
            nodeCoordinator3.W0();
            return;
        }
        LayoutNode v10 = v();
        if (v10 != null) {
            v10.D();
        }
    }

    public final void E() {
        NodeCoordinator outerCoordinator$ui_release = getOuterCoordinator$ui_release();
        C0871h0 c0871h0 = this.f20938E;
        a aVar = (a) c0871h0.f14817d;
        while (outerCoordinator$ui_release != aVar) {
            Intrinsics.b(outerCoordinator$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            b bVar = (b) outerCoordinator$ui_release;
            s0 s0Var = bVar.f20989J;
            if (s0Var != null) {
                s0Var.invalidate();
            }
            outerCoordinator$ui_release = bVar.f20991q;
        }
        s0 s0Var2 = ((a) c0871h0.f14817d).f20989J;
        if (s0Var2 != null) {
            s0Var2.invalidate();
        }
    }

    public final void F() {
        if (this.f20950a) {
            LayoutNode v10 = v();
            if (v10 != null) {
                v10.F();
                return;
            }
            return;
        }
        if (this.f20956g != null) {
            Y(this, false, 7);
        } else {
            a0(this, false, 7);
        }
    }

    public final void G() {
        if (n.a(this.f20952c, 9223372034707292159L)) {
            return;
        }
        this.f20952c = 9223372034707292159L;
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((LayoutNode) objArr[i11]).G();
        }
    }

    public final void H() {
        if (this.f20966s) {
            return;
        }
        if (((C0869g0) this.f20938E.f14816c).f55003f != null || this.f20944K != null) {
            this.f20964q = true;
            return;
        }
        C1111k c1111k = this.f20965r;
        this.f20966s = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = new C1111k();
        w0 snapshotObserver = N.a(this).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f14892d, new K(this, objectRef));
        this.f20966s = false;
        this.f20965r = (C1111k) objectRef.f50892a;
        this.f20964q = false;
        u0 a2 = N.a(this);
        a2.getSemanticsOwner().b(this, c1111k);
        ((AndroidComposeView) a2).y();
    }

    public final void I() {
        LayoutNode layoutNode;
        if (this.f20957h > 0) {
            this.f20960k = true;
        }
        if (!this.f20950a || (layoutNode = this.f20961l) == null) {
            return;
        }
        layoutNode.I();
    }

    public final boolean J() {
        return this.m != null;
    }

    public final boolean K() {
        return this.f20939F.f14690p.f14773s;
    }

    public final Boolean L() {
        X x10 = this.f20939F.f14691q;
        if (x10 != null) {
            return Boolean.valueOf(x10.t());
        }
        return null;
    }

    public final void M() {
        LayoutNode v10;
        if (this.f20935B == I.f14659c) {
            f();
        }
        X x10 = this.f20939F.f14691q;
        Intrinsics.checkNotNull(x10);
        x10.getClass();
        try {
            x10.f14721g = true;
            if (!x10.f14726l) {
                P0.a.b("replace() called on item that was not placed");
            }
            x10.f14735x = false;
            boolean t9 = x10.t();
            x10.s0(x10.f14727o, x10.f14728p);
            if (t9 && !x10.f14735x && (v10 = x10.f14720f.f14677a.v()) != null) {
                v10.X(false);
            }
            x10.f14721g = false;
        } catch (Throwable th2) {
            x10.f14721g = false;
            throw th2;
        }
    }

    public final void N(int i10, int i11, int i12) {
        if (i10 == i11) {
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i10 > i11 ? i10 + i13 : i10;
            int i15 = i10 > i11 ? i11 + i13 : (i11 + i12) - 2;
            io.sentry.internal.debugmeta.b bVar = this.f20958i;
            e eVar = (e) bVar.f49152b;
            D d7 = (D) bVar.f49153c;
            Object n = eVar.n(i14);
            d7.invoke();
            ((e) bVar.f49152b).a(i15, (LayoutNode) n);
            d7.invoke();
        }
        R();
        I();
        F();
    }

    public final void O(LayoutNode layoutNode) {
        if (layoutNode.f20939F.f14688l > 0) {
            this.f20939F.d(r0.f14688l - 1);
        }
        if (this.m != null) {
            layoutNode.h();
        }
        layoutNode.f20961l = null;
        if (layoutNode.f20948O > 0) {
            f0(this.f20948O - 1);
        }
        layoutNode.getOuterCoordinator$ui_release().f20992r = null;
        if (layoutNode.f20950a) {
            this.f20957h--;
            e eVar = (e) layoutNode.f20958i.f49152b;
            Object[] objArr = eVar.f49735a;
            int i10 = eVar.f49737c;
            for (int i11 = 0; i11 < i10; i11++) {
                ((LayoutNode) objArr[i11]).getOuterCoordinator$ui_release().f20992r = null;
            }
        }
        I();
        R();
    }

    @Override // S0.v0
    public final boolean P() {
        return J();
    }

    public final void Q() {
        this.f20955f = true;
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((LayoutNode) objArr[i11]).G();
        }
    }

    public final void R() {
        if (!this.f20950a) {
            this.u = true;
            return;
        }
        LayoutNode v10 = v();
        if (v10 != null) {
            v10.R();
        }
    }

    public final boolean S(C4631c c4631c) {
        if (c4631c == null) {
            return false;
        }
        if (this.f20935B == I.f14659c) {
            e();
        }
        return this.f20939F.f14690p.y0(c4631c.f54243a);
    }

    public final void U() {
        io.sentry.internal.debugmeta.b bVar = this.f20958i;
        e eVar = (e) bVar.f49152b;
        e eVar2 = (e) bVar.f49152b;
        int i10 = eVar.f49737c;
        while (true) {
            i10--;
            if (-1 >= i10) {
                eVar2.g();
                ((D) bVar.f49153c).invoke();
                return;
            }
            O((LayoutNode) eVar2.f49735a[i10]);
        }
    }

    public final void V(int i10, int i11) {
        if (i11 < 0) {
            P0.a.a("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            io.sentry.internal.debugmeta.b bVar = this.f20958i;
            O((LayoutNode) ((e) bVar.f49152b).f49735a[i12]);
            Object n = ((e) bVar.f49152b).n(i12);
            ((D) bVar.f49153c).invoke();
            if (i12 == i10) {
                return;
            } else {
                i12--;
            }
        }
    }

    public final void W() {
        LayoutNode v10;
        if (this.f20935B == I.f14659c) {
            f();
        }
        C0859b0 c0859b0 = this.f20939F.f14690p;
        O o3 = c0859b0.f14762f;
        try {
            c0859b0.f14763g = true;
            if (!c0859b0.f14767k) {
                P0.a.b("replace called on unplaced item");
            }
            boolean z5 = c0859b0.f14773s;
            c0859b0.v0(c0859b0.n, c0859b0.f14770p, c0859b0.f14769o);
            if (z5 && !c0859b0.f14756F && (v10 = o3.f14677a.v()) != null) {
                v10.Z(false);
            }
        } finally {
        }
    }

    public final void X(boolean z5) {
        u0 u0Var;
        if (this.f20950a || (u0Var = this.m) == null) {
            return;
        }
        ((AndroidComposeView) u0Var).x(this, true, z5);
    }

    public final void Z(boolean z5) {
        u0 u0Var;
        if (this.f20950a || (u0Var = this.m) == null) {
            return;
        }
        ((AndroidComposeView) u0Var).x(this, false, z5);
    }

    @Override // h0.InterfaceC3490j
    public final void a() {
        q qVar = this.n;
        if (qVar != null) {
            qVar.a();
        }
        Q0.I i10 = this.f20940G;
        if (i10 != null) {
            i10.f(true);
        }
        this.f20949P = true;
        AbstractC4836q abstractC4836q = (F0) this.f20938E.f14819f;
        for (AbstractC4836q abstractC4836q2 = abstractC4836q; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55002e) {
            if (abstractC4836q2.n) {
                abstractC4836q2.F0();
            }
        }
        for (AbstractC4836q abstractC4836q3 = abstractC4836q; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55002e) {
            if (abstractC4836q3.n) {
                abstractC4836q3.H0();
            }
        }
        while (abstractC4836q != null) {
            if (abstractC4836q.n) {
                abstractC4836q.B0();
            }
            abstractC4836q = abstractC4836q.f55002e;
        }
        if (J()) {
            this.f20965r = null;
            this.f20964q = false;
        }
        u0 u0Var = this.m;
        if (u0Var != null) {
            AndroidComposeView androidComposeView = (AndroidComposeView) u0Var;
            androidComposeView.getRectManager().j(this);
            u0.c cVar = androidComposeView._autofillManager;
            if (cVar == null || !cVar.f55292h.e(this.f20951b)) {
                return;
            }
            cVar.f55285a.r(cVar.f55287c, this.f20951b, false);
        }
    }

    @Override // h0.InterfaceC3490j
    public final void b() {
        q qVar = this.n;
        if (qVar != null) {
            qVar.b();
        }
        Q0.I i10 = this.f20940G;
        if (i10 != null) {
            i10.b();
        }
        NodeCoordinator nodeCoordinator = ((a) this.f20938E.f14817d).f20991q;
        for (NodeCoordinator outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !Intrinsics.areEqual(outerCoordinator$ui_release, nodeCoordinator) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.f20991q) {
            outerCoordinator$ui_release.c1();
        }
    }

    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.ui.node.NodeCoordinator, t0.q] */
    public final void c(InterfaceC4837r interfaceC4837r) {
        ?? r7;
        e eVar;
        C0871h0 c0871h0;
        C0869g0 c0869g0;
        e eVar2;
        boolean z5;
        boolean z6;
        boolean z10;
        C0871h0 c0871h02;
        boolean z11;
        P p10;
        C0871h0 c0871h03 = this.f20938E;
        boolean n = c0871h03.n(16);
        AbstractC4836q abstractC4836q = (F0) c0871h03.f14819f;
        boolean n3 = c0871h03.n(1024);
        this.f20943J = interfaceC4837r;
        a aVar = (a) c0871h03.f14817d;
        LayoutNode layoutNode = (LayoutNode) c0871h03.f14815b;
        AbstractC4836q abstractC4836q2 = (AbstractC4836q) c0871h03.f14820g;
        C0869g0 c0869g02 = (C0869g0) c0871h03.f14816c;
        if (abstractC4836q2 == c0869g02) {
            P0.a.b("padChain called on already padded chain");
        }
        AbstractC4836q abstractC4836q3 = (AbstractC4836q) c0871h03.f14820g;
        abstractC4836q3.f55002e = c0869g02;
        c0869g02.f55003f = abstractC4836q3;
        e eVar3 = (e) c0871h03.f14821h;
        int i10 = eVar3 != null ? eVar3.f49737c : 0;
        e eVar4 = (e) c0871h03.f14822i;
        if (eVar4 == null) {
            eVar4 = new e(new InterfaceC4835p[16]);
        }
        e eVar5 = (e) c0871h03.f14823j;
        eVar5.b(interfaceC4837r);
        P p11 = null;
        while (true) {
            int i11 = eVar5.f49737c;
            if (i11 == 0) {
                break;
            }
            InterfaceC4837r interfaceC4837r2 = (InterfaceC4837r) eVar5.n(i11 - 1);
            if (interfaceC4837r2 instanceof C4831l) {
                C4831l c4831l = (C4831l) interfaceC4837r2;
                eVar5.b(c4831l.f54993b);
                eVar5.b(c4831l.f54992a);
            } else if (interfaceC4837r2 instanceof InterfaceC4835p) {
                eVar4.b(interfaceC4837r2);
            } else {
                if (p11 == null) {
                    p10 = new P(14, eVar4);
                    p11 = p10;
                } else {
                    p10 = p11;
                }
                interfaceC4837r2.b(p10);
            }
        }
        int i12 = eVar4.f49737c;
        if (i12 == i10) {
            AbstractC4836q abstractC4836q4 = c0869g02.f55003f;
            C0871h0 c0871h04 = c0871h03;
            int i13 = 0;
            while (abstractC4836q4 != null && i13 < i10) {
                if (eVar3 == null) {
                    throw AbstractC4307q.j("expected prior modifier list to be non-empty");
                }
                InterfaceC4835p interfaceC4835p = (InterfaceC4835p) eVar3.f49735a[i13];
                InterfaceC4835p interfaceC4835p2 = (InterfaceC4835p) eVar4.f49735a[i13];
                if (Intrinsics.areEqual(interfaceC4835p, interfaceC4835p2)) {
                    c0871h02 = c0871h04;
                    z11 = 2;
                } else {
                    c0871h02 = c0871h04;
                    z11 = interfaceC4835p.getClass() == interfaceC4835p2.getClass();
                }
                if (!z11) {
                    abstractC4836q4 = abstractC4836q4.f55002e;
                    break;
                }
                if (z11) {
                    C0871h0.r(interfaceC4835p, interfaceC4835p2, abstractC4836q4);
                }
                abstractC4836q4 = abstractC4836q4.f55003f;
                i13++;
                c0871h04 = c0871h02;
            }
            c0871h02 = c0871h04;
            if (i13 >= i10) {
                c0871h03 = c0871h02;
                z6 = false;
                c0871h0 = c0871h03;
                eVar = eVar3;
                c0869g0 = c0869g02;
                eVar2 = eVar4;
                z5 = false;
                r7 = z6;
            } else {
                if (eVar3 == null) {
                    throw AbstractC4307q.j("expected prior modifier list to be non-empty");
                }
                if (abstractC4836q4 == null) {
                    throw AbstractC4307q.j("structuralUpdate requires a non-null tail");
                }
                boolean z12 = layoutNode.f20944K != null;
                eVar = eVar3;
                eVar2 = eVar4;
                z10 = false;
                AbstractC4836q abstractC4836q5 = abstractC4836q4;
                c0871h0 = c0871h02;
                c0871h0.p(i13, eVar, eVar2, abstractC4836q5, !z12);
                c0869g0 = c0869g02;
                z5 = true;
                r7 = z10;
            }
        } else {
            r7 = 0;
            z10 = false;
            z6 = false;
            InterfaceC4837r interfaceC4837r3 = layoutNode.f20944K;
            if (interfaceC4837r3 != null && i10 == 0) {
                AbstractC4836q abstractC4836q6 = c0869g02;
                for (int i14 = 0; i14 < eVar4.f49737c; i14++) {
                    abstractC4836q6 = C0871h0.b((InterfaceC4835p) eVar4.f49735a[i14], abstractC4836q6);
                }
                int i15 = 0;
                for (AbstractC4836q abstractC4836q7 = abstractC4836q.f55002e; abstractC4836q7 != null && abstractC4836q7 != c0869g02; abstractC4836q7 = abstractC4836q7.f55002e) {
                    i15 |= abstractC4836q7.f55000c;
                    abstractC4836q7.f55001d = i15;
                }
                c0871h0 = c0871h03;
                eVar = eVar3;
                c0869g0 = c0869g02;
                eVar2 = eVar4;
                z5 = true;
                r7 = z10;
            } else if (i12 != 0) {
                if (eVar3 == null) {
                    eVar3 = new e(new InterfaceC4835p[16]);
                }
                eVar = eVar3;
                c0871h0 = c0871h03;
                c0869g0 = c0869g02;
                eVar2 = eVar4;
                c0871h0.p(0, eVar, eVar2, c0869g0, !(interfaceC4837r3 != null));
                z5 = true;
            } else {
                if (eVar3 == null) {
                    throw AbstractC4307q.j("expected prior modifier list to be non-empty");
                }
                AbstractC4836q abstractC4836q8 = c0869g02.f55003f;
                for (int i16 = 0; abstractC4836q8 != null && i16 < eVar3.f49737c; i16++) {
                    abstractC4836q8 = C0871h0.c(abstractC4836q8).f55003f;
                }
                LayoutNode v10 = layoutNode.v();
                aVar.f20992r = v10 != null ? (a) v10.f20938E.f14817d : null;
                c0871h03.f14818e = aVar;
                c0871h0 = c0871h03;
                eVar = eVar3;
                c0869g0 = c0869g02;
                eVar2 = eVar4;
                z5 = false;
                r7 = z6;
            }
        }
        c0871h0.f14821h = eVar2;
        if (eVar != null) {
            eVar.g();
        } else {
            eVar = r7;
        }
        c0871h0.f14822i = eVar;
        AbstractC4836q abstractC4836q9 = c0869g0.f55003f;
        if (abstractC4836q9 != null) {
            abstractC4836q = abstractC4836q9;
        }
        abstractC4836q.f55002e = r7;
        c0869g0.f55003f = r7;
        c0869g0.f55001d = -1;
        c0869g0.f55005h = r7;
        if (abstractC4836q == c0869g0) {
            P0.a.b("trimChain did not update the head");
        }
        c0871h0.f14820g = abstractC4836q;
        if (z5) {
            c0871h0.q();
        }
        boolean n10 = c0871h0.n(16);
        boolean n11 = c0871h0.n(1024);
        this.f20939F.j();
        if (this.f20956g == null && c0871h0.n(512)) {
            g0(this);
        }
        if (n == n10 && n3 == n11) {
            return;
        }
        C1427a rectManager = N.a(this).getRectManager();
        rectManager.getClass();
        if (J()) {
            m mVar = rectManager.f22617a;
            int i17 = this.f20951b & 67108863;
            long[] jArr = (long[]) mVar.f4071b;
            int i18 = mVar.f4070a;
            for (int i19 = 0; i19 < jArr.length - 2 && i19 < i18; i19 += 3) {
                int i20 = i19 + 2;
                long j10 = jArr[i20];
                if ((((int) j10) & 67108863) == i17) {
                    jArr[i20] = ((n10 ? 1L : 0L) * Long.MIN_VALUE) | (4611686018427387903L & j10) | ((n11 ? 1L : 0L) * 4611686018427387904L);
                    return;
                }
            }
        }
    }

    public final void c0() {
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode = (LayoutNode) objArr[i11];
            I i12 = layoutNode.f20936C;
            layoutNode.f20935B = i12;
            if (i12 != I.f14659c) {
                layoutNode.c0();
            }
        }
    }

    public final void d(u0 u0Var) {
        LayoutNode layoutNode;
        C1111k x10;
        if (this.m != null) {
            P0.a.b("Cannot attach " + this + " as it already is attached.  Tree: " + g(0));
        }
        LayoutNode layoutNode2 = this.f20961l;
        if (layoutNode2 != null && !Intrinsics.areEqual(layoutNode2.m, u0Var)) {
            StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
            sb2.append(u0Var);
            sb2.append(") than the parent's owner(");
            LayoutNode v10 = v();
            sb2.append(v10 != null ? v10.m : null);
            sb2.append("). This tree: ");
            sb2.append(g(0));
            sb2.append(" Parent tree: ");
            LayoutNode layoutNode3 = this.f20961l;
            sb2.append(layoutNode3 != null ? layoutNode3.g(0) : null);
            P0.a.b(sb2.toString());
        }
        LayoutNode v11 = v();
        O o3 = this.f20939F;
        if (v11 == null) {
            o3.f14690p.f14773s = true;
            X x11 = o3.f14691q;
            if (x11 != null) {
                x11.f14729q = U.f14711a;
            }
        }
        getOuterCoordinator$ui_release().f20992r = v11 != null ? (a) v11.f20938E.f14817d : null;
        this.m = u0Var;
        this.f20962o = (v11 != null ? v11.f20962o : -1) + 1;
        InterfaceC4837r interfaceC4837r = this.f20944K;
        if (interfaceC4837r != null) {
            c(interfaceC4837r);
        }
        this.f20944K = null;
        AndroidComposeView androidComposeView = (AndroidComposeView) u0Var;
        androidComposeView.getLayoutNodes().h(this.f20951b, this);
        LayoutNode layoutNode4 = this.f20961l;
        if (layoutNode4 == null || (layoutNode = layoutNode4.f20956g) == null) {
            layoutNode = this.f20956g;
        }
        g0(layoutNode);
        LayoutNode layoutNode5 = this.f20956g;
        C0871h0 c0871h0 = this.f20938E;
        if (layoutNode5 == null && c0871h0.n(512)) {
            g0(this);
        }
        if (!this.f20949P) {
            for (AbstractC4836q abstractC4836q = (AbstractC4836q) c0871h0.f14820g; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
                abstractC4836q.A0();
            }
        }
        e eVar = (e) this.f20958i.f49152b;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((LayoutNode) objArr[i11]).d(u0Var);
        }
        if (!this.f20949P) {
            c0871h0.o();
        }
        F();
        if (v11 != null) {
            v11.F();
        }
        t1.c cVar = this.f20945L;
        if (cVar != null) {
            cVar.invoke(u0Var);
        }
        o3.j();
        if (!this.f20949P && c0871h0.n(8)) {
            H();
        }
        u0.c cVar2 = androidComposeView._autofillManager;
        if (cVar2 == null || (x10 = x()) == null || !x10.f19655a.b(v.f19726q)) {
            return;
        }
        cVar2.f55292h.a(this.f20951b);
        cVar2.f55285a.r(cVar2.f55287c, this.f20951b, true);
    }

    public final void d0(Throwable th2) {
        InterfaceC3470A interfaceC3470A = this.f20934A;
        P0 p02 = AbstractC4762e.f54720a;
        f fVar = (f) interfaceC3470A;
        fVar.getClass();
        C4761d c4761d = (C4761d) C3474b.o(fVar, p02);
        if (c4761d == null) {
            throw th2;
        }
        AbstractC4760c.a(th2, new C3927b(10, c4761d, this));
        throw th2;
    }

    public final void e() {
        this.f20936C = this.f20935B;
        this.f20935B = I.f14659c;
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode = (LayoutNode) objArr[i11];
            if (layoutNode.f20935B != I.f14659c) {
                layoutNode.e();
            }
        }
    }

    public final void e0(InterfaceC4633e interfaceC4633e) {
        if (Intrinsics.areEqual(this.f20970x, interfaceC4633e)) {
            return;
        }
        this.f20970x = interfaceC4633e;
        F();
        LayoutNode v10 = v();
        if (v10 != null) {
            v10.D();
        }
        E();
        for (AbstractC4836q abstractC4836q = (AbstractC4836q) this.f20938E.f14820g; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.b();
        }
    }

    public final void f() {
        this.f20936C = this.f20935B;
        this.f20935B = I.f14659c;
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode = (LayoutNode) objArr[i11];
            if (layoutNode.f20935B == I.f14658b) {
                layoutNode.f();
            }
        }
    }

    public final void f0(int i10) {
        LayoutNode v10;
        LayoutNode v11;
        int i11 = this.f20948O;
        if (i11 != i10) {
            if (i10 > 0 && i11 == 0 && (v11 = v()) != null) {
                v11.f0(v11.f20948O + 1);
            }
            if (i10 == 0 && this.f20948O > 0 && (v10 = v()) != null) {
                v10.f0(v10.f20948O - 1);
            }
            this.f20948O = i10;
        }
    }

    public final String g(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        e A9 = A();
        Object[] objArr = A9.f49735a;
        int i12 = A9.f49737c;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(((LayoutNode) objArr[i13]).g(i10 + 1));
        }
        String sb3 = sb2.toString();
        if (i10 != 0) {
            return sb3;
        }
        String substring = sb3.substring(0, sb3.length() - 1);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public final void g0(LayoutNode layoutNode) {
        if (Intrinsics.areEqual(layoutNode, this.f20956g)) {
            return;
        }
        this.f20956g = layoutNode;
        O o3 = this.f20939F;
        if (layoutNode != null) {
            if (o3.f14691q == null) {
                o3.f14691q = new X(o3);
            }
            NodeCoordinator nodeCoordinator = ((a) this.f20938E.f14817d).f20991q;
            for (NodeCoordinator outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !Intrinsics.areEqual(outerCoordinator$ui_release, nodeCoordinator) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.f20991q) {
                outerCoordinator$ui_release.K0();
            }
        } else {
            o3.f14691q = null;
            o3.f14682f = false;
            o3.f14681e = false;
        }
        F();
    }

    public final List<LayoutNode> getChildren$ui_release() {
        return A().f();
    }

    @Override // a1.InterfaceC1113m
    public List<InterfaceC1113m> getChildrenInfo() {
        return getChildren$ui_release();
    }

    public final NodeCoordinator getOuterCoordinator$ui_release() {
        return (NodeCoordinator) this.f20938E.f14818e;
    }

    public final void h() {
        L l10;
        u0 u0Var = this.m;
        if (u0Var == null) {
            StringBuilder sb2 = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            LayoutNode v10 = v();
            sb2.append(v10 != null ? v10.g(0) : null);
            P0.a.c(sb2.toString());
            throw new KotlinNothingValueException();
        }
        LayoutNode v11 = v();
        O o3 = this.f20939F;
        if (v11 != null) {
            v11.D();
            v11.F();
            C0859b0 c0859b0 = o3.f14690p;
            I i10 = I.f14659c;
            c0859b0.f14768l = i10;
            X x10 = o3.f14691q;
            if (x10 != null) {
                x10.f14724j = i10;
            }
        }
        L l11 = o3.f14690p.f14777x;
        l11.f14665b = true;
        l11.f14666c = false;
        l11.f14668e = false;
        l11.f14667d = false;
        l11.f14669f = false;
        l11.f14670g = false;
        l11.f14671h = null;
        X x11 = o3.f14691q;
        if (x11 != null && (l10 = x11.f14730r) != null) {
            l10.f14665b = true;
            l10.f14666c = false;
            l10.f14668e = false;
            l10.f14667d = false;
            l10.f14669f = false;
            l10.f14670g = false;
            l10.f14671h = null;
        }
        C0871h0 c0871h0 = this.f20938E;
        a aVar = (a) c0871h0.f14817d;
        AbstractC4836q abstractC4836q = (F0) c0871h0.f14819f;
        NodeCoordinator nodeCoordinator = aVar.f20991q;
        for (NodeCoordinator outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !Intrinsics.areEqual(outerCoordinator$ui_release, nodeCoordinator) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.f20991q) {
            outerCoordinator$ui_release.h1();
        }
        M0.E e10 = this.f20946M;
        if (e10 != null) {
            e10.invoke(u0Var);
        }
        for (AbstractC4836q abstractC4836q2 = abstractC4836q; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55002e) {
            if (abstractC4836q2.n) {
                abstractC4836q2.H0();
            }
        }
        this.f20963p = true;
        e eVar = (e) this.f20958i.f49152b;
        Object[] objArr = eVar.f49735a;
        int i11 = eVar.f49737c;
        for (int i12 = 0; i12 < i11; i12++) {
            ((LayoutNode) objArr[i12]).h();
        }
        Unit unit = Unit.INSTANCE;
        this.f20963p = false;
        while (abstractC4836q != null) {
            if (abstractC4836q.n) {
                abstractC4836q.B0();
            }
            abstractC4836q = abstractC4836q.f55002e;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) u0Var;
        androidComposeView.getLayoutNodes().g(this.f20951b);
        Z z5 = androidComposeView.f21034O;
        C5066c c5066c = z5.f14740b;
        ((u) c5066c.f56856b).W(this);
        ((u) c5066c.f56857c).W(this);
        ((u) c5066c.f56858d).W(this);
        ((e) z5.f14743e.f18534a).m(this);
        androidComposeView.f21026G = true;
        androidComposeView.getRectManager().j(this);
        u0.c cVar = androidComposeView._autofillManager;
        if (cVar != null && cVar.f55292h.e(this.f20951b)) {
            cVar.f55285a.r(cVar.f55287c, this.f20951b, false);
        }
        this.m = null;
        this.f20952c = 9223372034707292159L;
        g0(null);
        this.f20962o = 0;
        C0859b0 c0859b02 = o3.f14690p;
        c0859b02.f14765i = Integer.MAX_VALUE;
        c0859b02.f14764h = Integer.MAX_VALUE;
        c0859b02.f14773s = false;
        X x12 = o3.f14691q;
        if (x12 != null) {
            x12.f14723i = Integer.MAX_VALUE;
            x12.f14722h = Integer.MAX_VALUE;
            x12.f14729q = U.f14713c;
        }
        if (c0871h0.n(8)) {
            C1111k c1111k = this.f20965r;
            this.f20965r = null;
            this.f20964q = false;
            u0Var.getSemanticsOwner().b(this, c1111k);
            androidComposeView.y();
        }
    }

    public final void h0(M m) {
        if (Intrinsics.areEqual(this.f20968v, m)) {
            return;
        }
        this.f20968v = m;
        i iVar = this.f20969w;
        if (iVar != null) {
            ((H0) ((InterfaceC3475b0) iVar.f18535b)).setValue(m);
        }
        F();
    }

    public final void i(InterfaceC0074s interfaceC0074s, D0.c cVar) {
        try {
            getOuterCoordinator$ui_release().I0(interfaceC0074s, cVar);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th2) {
            d0(th2);
            throw null;
        }
    }

    public final void i0(InterfaceC4837r interfaceC4837r) {
        if (this.f20950a && this.f20943J != C4834o.f54997a) {
            P0.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (this.f20949P) {
            P0.a.a("modifier is updated when deactivated");
        }
        if (!J()) {
            this.f20944K = interfaceC4837r;
            return;
        }
        c(interfaceC4837r);
        if (this.f20964q) {
            H();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void j0(c1 c1Var) {
        if (Intrinsics.areEqual(this.f20972z, c1Var)) {
            return;
        }
        this.f20972z = c1Var;
        AbstractC4836q abstractC4836q = (AbstractC4836q) this.f20938E.f14820g;
        if ((abstractC4836q.f55001d & 16) != 0) {
            while (abstractC4836q != null) {
                if ((abstractC4836q.f55000c & 16) != 0) {
                    AbstractC0881p abstractC0881p = abstractC4836q;
                    ?? r32 = 0;
                    while (abstractC0881p != 0) {
                        if (abstractC0881p instanceof z0) {
                            ((z0) abstractC0881p).s0();
                        } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                            AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                            int i10 = 0;
                            abstractC0881p = abstractC0881p;
                            r32 = r32;
                            while (abstractC4836q2 != null) {
                                if ((abstractC4836q2.f55000c & 16) != 0) {
                                    i10++;
                                    r32 = r32;
                                    if (i10 == 1) {
                                        abstractC0881p = abstractC4836q2;
                                    } else {
                                        if (r32 == 0) {
                                            r32 = new e(new AbstractC4836q[16]);
                                        }
                                        if (abstractC0881p != 0) {
                                            r32.b(abstractC0881p);
                                            abstractC0881p = 0;
                                        }
                                        r32.b(abstractC4836q2);
                                    }
                                }
                                abstractC4836q2 = abstractC4836q2.f55003f;
                                abstractC0881p = abstractC0881p;
                                r32 = r32;
                            }
                            if (i10 == 1) {
                            }
                        }
                        abstractC0881p = AbstractC0880o.b(r32);
                    }
                }
                if ((abstractC4836q.f55001d & 16) == 0) {
                    return;
                } else {
                    abstractC4836q = abstractC4836q.f55003f;
                }
            }
        }
    }

    public final void k() {
        if (this.f20956g != null) {
            Y(this, false, 5);
        } else {
            a0(this, false, 5);
        }
        C0859b0 c0859b0 = this.f20939F.f14690p;
        C4631c c4631c = c0859b0.f14766j ? new C4631c(c0859b0.f12600d) : null;
        if (c4631c != null) {
            u0 u0Var = this.m;
            if (u0Var != null) {
                ((AndroidComposeView) u0Var).s(this, c4631c.f54243a);
                return;
            }
            return;
        }
        u0 u0Var2 = this.m;
        if (u0Var2 != null) {
            ((AndroidComposeView) u0Var2).r(true);
        }
    }

    public final void k0() {
        if (this.f20957h <= 0 || !this.f20960k) {
            return;
        }
        this.f20960k = false;
        e eVar = this.f20959j;
        if (eVar == null) {
            eVar = new e(new LayoutNode[16]);
            this.f20959j = eVar;
        }
        eVar.g();
        e eVar2 = (e) this.f20958i.f49152b;
        Object[] objArr = eVar2.f49735a;
        int i10 = eVar2.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode = (LayoutNode) objArr[i11];
            if (layoutNode.f20950a) {
                eVar.c(eVar.f49737c, layoutNode.A());
            } else {
                eVar.b(layoutNode);
            }
        }
        O o3 = this.f20939F;
        o3.f14690p.f14779z = true;
        X x10 = o3.f14691q;
        if (x10 != null) {
            x10.f14732t = true;
        }
    }

    public final List l() {
        X x10 = this.f20939F.f14691q;
        Intrinsics.checkNotNull(x10);
        e eVar = x10.f14731s;
        O o3 = x10.f14720f;
        o3.f14677a.getChildren$ui_release();
        if (!x10.f14732t) {
            return eVar.f();
        }
        LayoutNode layoutNode = o3.f14677a;
        e A9 = layoutNode.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i11];
            if (eVar.f49737c <= i11) {
                X x11 = layoutNode2.f20939F.f14691q;
                Intrinsics.checkNotNull(x11);
                eVar.b(x11);
            } else {
                X x12 = layoutNode2.f20939F.f14691q;
                Intrinsics.checkNotNull(x12);
                Object[] objArr2 = eVar.f49735a;
                Object obj = objArr2[i11];
                objArr2[i11] = x12;
            }
        }
        eVar.o(layoutNode.getChildren$ui_release().size(), eVar.f49737c);
        x10.f14732t = false;
        return eVar.f();
    }

    public final List m() {
        return this.f20939F.f14690p.h0();
    }

    public final List n() {
        return ((e) this.f20958i.f49152b).f();
    }

    public final int o() {
        return this.f20939F.f14690p.f12598b;
    }

    public final boolean p() {
        return this.f20939F.f14690p.f14775v;
    }

    public final boolean q() {
        return this.f20939F.f14690p.u;
    }

    public final I r() {
        return this.f20939F.f14690p.f14768l;
    }

    public final I s() {
        I i10;
        X x10 = this.f20939F.f14691q;
        return (x10 == null || (i10 = x10.f14724j) == null) ? I.f14659c : i10;
    }

    public final List t() {
        C0871h0 c0871h0 = this.f20938E;
        e eVar = (e) c0871h0.f14821h;
        if (eVar == null) {
            return CollectionsKt.emptyList();
        }
        e eVar2 = new e(new S[eVar.f49737c]);
        AbstractC4836q abstractC4836q = (AbstractC4836q) c0871h0.f14820g;
        int i10 = 0;
        while (abstractC4836q != null) {
            F0 f02 = (F0) c0871h0.f14819f;
            if (abstractC4836q == f02) {
                break;
            }
            NodeCoordinator nodeCoordinator = abstractC4836q.f55005h;
            if (nodeCoordinator == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            s0 s0Var = nodeCoordinator.f20989J;
            s0 s0Var2 = ((a) c0871h0.f14817d).f20989J;
            AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
            if (abstractC4836q2 != f02 || nodeCoordinator == abstractC4836q2.f55005h) {
                s0Var2 = null;
            }
            if (s0Var == null) {
                s0Var = s0Var2;
            }
            eVar2.b(new S((InterfaceC4837r) eVar.f49735a[i10], nodeCoordinator, s0Var));
            abstractC4836q = abstractC4836q.f55003f;
            i10++;
        }
        return eVar2.f();
    }

    public final String toString() {
        return AbstractC0939y0.n(this) + " children: " + getChildren$ui_release().size() + " measurePolicy: " + this.f20968v + " deactivated: " + this.f20949P;
    }

    public final i u() {
        i iVar = this.f20969w;
        if (iVar != null) {
            return iVar;
        }
        M m = this.f20968v;
        i iVar2 = new i();
        iVar2.f18534a = this;
        iVar2.f18535b = androidx.compose.runtime.d.j(m);
        this.f20969w = iVar2;
        return iVar2;
    }

    public final LayoutNode v() {
        LayoutNode layoutNode = this.f20961l;
        while (layoutNode != null && layoutNode.f20950a) {
            layoutNode = layoutNode.f20961l;
        }
        return layoutNode;
    }

    public final int w() {
        return this.f20939F.f14690p.f14765i;
    }

    public final C1111k x() {
        if (J() && !this.f20949P && this.f20938E.n(8)) {
            return this.f20965r;
        }
        return null;
    }

    public final int y() {
        return this.f20939F.f14690p.f12597a;
    }

    public final e z() {
        boolean z5 = this.u;
        e eVar = this.f20967t;
        if (z5) {
            eVar.g();
            eVar.c(eVar.f49737c, A());
            ArraysKt.b0(eVar.f49735a, f20933T, 0, eVar.f49737c);
            this.u = false;
        }
        return eVar;
    }

    public LayoutNode(boolean z5, int i10) {
        this.f20950a = z5;
        this.f20951b = i10;
        this.f20952c = 9223372034707292159L;
        this.f20953d = 0L;
        this.f20954e = 9223372034707292159L;
        this.f20955f = true;
        this.f20958i = new io.sentry.internal.debugmeta.b(24, new e(new LayoutNode[16]), new D(22, this));
        this.f20967t = new e(new LayoutNode[16]);
        this.u = true;
        this.f20968v = f20930Q;
        this.f20970x = N.f14676a;
        this.f20971y = t.f54259a;
        this.f20972z = f20932S;
        InterfaceC3470A.f45683B0.getClass();
        this.f20934A = C3514z.f46015b;
        I i11 = I.f14659c;
        this.f20935B = i11;
        this.f20936C = i11;
        this.f20938E = new C0871h0(this);
        this.f20939F = new O(this);
        this.f20942I = true;
        this.f20943J = C4834o.f54997a;
    }
}
