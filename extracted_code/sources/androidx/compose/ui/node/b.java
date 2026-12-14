package androidx.compose.ui.node;

import A0.C0065i;
import A0.C0076u;
import A0.InterfaceC0074s;
import A0.M;
import Q0.C0707m;
import Q0.b0;
import S0.AbstractC0882q;
import S0.C;
import S0.D;
import S0.N;
import S0.T;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.n;
import q1.r;
import t0.AbstractC4836q;
import y.C5247E;

/* loaded from: classes3.dex */
public final class b extends NodeCoordinator {

    /* renamed from: T, reason: collision with root package name */
    public static final C0065i f21003T;

    /* renamed from: R, reason: collision with root package name */
    public C f21004R;

    /* renamed from: S, reason: collision with root package name */
    public D f21005S;

    static {
        C0065i g8 = M.g();
        int i10 = C0076u.f327i;
        g8.i(C0076u.f324f);
        g8.o(1.0f);
        g8.p(1);
        f21003T = g8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(LayoutNode layoutNode, C c2) {
        super(layoutNode);
        this.f21004R = c2;
        this.f21005S = layoutNode.f20956g != null ? new D(this) : null;
        if ((((AbstractC4836q) c2).f54998a.f55000c & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // Q0.L
    public final int E(int i10) {
        C c2 = this.f21004R;
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        return c2.C(this, nodeCoordinator, i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        C c2 = this.f21004R;
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        return c2.r(this, nodeCoordinator, i10);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void K0() {
        if (this.f21005S == null) {
            this.f21005S = new D(this);
        }
    }

    @Override // Q0.L
    public final b0 L(long j10) {
        e0(j10);
        C c2 = this.f21004R;
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        i1(c2.c(this, nodeCoordinator, j10));
        a1();
        return this;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final T N0() {
        return this.f21005S;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final AbstractC4836q P0() {
        return ((AbstractC4836q) this.f21004R).f54998a;
    }

    @Override // Q0.b0
    public final void Z(long j10, float f6, Function1 function1) {
        f1(j10, f6, function1);
        if (this.f21011j) {
            return;
        }
        b1();
        v0().b();
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        nodeCoordinator.getClass();
    }

    @Override // Q0.L
    public final int b(int i10) {
        C c2 = this.f21004R;
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        return c2.W(this, nodeCoordinator, i10);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void e1(InterfaceC0074s interfaceC0074s, D0.c cVar) {
        NodeCoordinator nodeCoordinator;
        NodeCoordinator nodeCoordinator2 = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator2);
        nodeCoordinator2.I0(interfaceC0074s, cVar);
        if (!N.a(this.f20990p).getShowLayoutBounds() || (nodeCoordinator = this.f20991q) == null) {
            return;
        }
        if (r.a(this.f12599c, nodeCoordinator.f12599c) && n.a(nodeCoordinator.f20980A, 0L)) {
            return;
        }
        long j10 = this.f12599c;
        interfaceC0074s.o(0.5f, 0.5f, ((int) (j10 >> 32)) - 0.5f, ((int) (j10 & 4294967295L)) - 0.5f, f21003T);
    }

    @Override // androidx.compose.ui.node.c
    public final int k0(C0707m c0707m) {
        D d7 = this.f21005S;
        if (d7 == null) {
            return AbstractC0882q.b(this, c0707m);
        }
        C5247E c5247e = d7.u;
        int d8 = c5247e.d(c0707m);
        return d8 >= 0 ? c5247e.f57849c[d8] : LinearLayoutManager.INVALID_OFFSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(C c2) {
        if (!Intrinsics.areEqual(c2, this.f21004R) && (((AbstractC4836q) c2).f54998a.f55000c & 512) != 0) {
            throw new ClassCastException();
        }
        this.f21004R = c2;
    }

    @Override // Q0.L
    public final int x(int i10) {
        C c2 = this.f21004R;
        NodeCoordinator nodeCoordinator = this.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        return c2.e0(this, nodeCoordinator, i10);
    }
}
