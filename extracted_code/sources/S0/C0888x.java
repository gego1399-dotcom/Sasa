package S0;

import Q0.C0707m;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: S0.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0888x extends T {
    @Override // Q0.L
    public final int E(int i10) {
        Y.i u = this.f14706p.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.d(layoutNode.getOuterCoordinator$ui_release(), layoutNode.l(), i10);
    }

    @Override // S0.T
    public final void F0() {
        X x10 = this.f14706p.f20990p.f20939F.f14691q;
        Intrinsics.checkNotNull(x10);
        x10.p0();
    }

    @Override // Q0.L
    public final int I(int i10) {
        Y.i u = this.f14706p.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.j(layoutNode.getOuterCoordinator$ui_release(), layoutNode.l(), i10);
    }

    @Override // Q0.L
    public final Q0.b0 L(long j10) {
        e0(j10);
        NodeCoordinator nodeCoordinator = this.f14706p;
        j0.e A9 = nodeCoordinator.f20990p.A();
        Object[] objArr = A9.f49735a;
        int i10 = A9.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            X x10 = ((LayoutNode) objArr[i11]).f20939F.f14691q;
            Intrinsics.checkNotNull(x10);
            x10.f14724j = I.f14659c;
        }
        LayoutNode layoutNode = nodeCoordinator.f20990p;
        T.E0(this, layoutNode.f20968v.f(this, layoutNode.l(), j10));
        return this;
    }

    @Override // Q0.L
    public final int b(int i10) {
        Y.i u = this.f14706p.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.e(layoutNode.getOuterCoordinator$ui_release(), layoutNode.l(), i10);
    }

    @Override // androidx.compose.ui.node.c
    public final int k0(C0707m c0707m) {
        X x10 = this.f14706p.f20990p.f20939F.f14691q;
        Intrinsics.checkNotNull(x10);
        L l10 = x10.f14730r;
        if (!x10.f14725k) {
            O o3 = x10.f14720f;
            if (o3.f14680d == G.f14645b) {
                l10.f14669f = true;
                if (l10.f14665b) {
                    o3.f14682f = true;
                    o3.f14683g = true;
                }
            } else {
                l10.f14670g = true;
            }
        }
        C0888x c0888x = x10.C().f21002S;
        if (c0888x != null) {
            c0888x.f21012k = true;
        }
        x10.r();
        C0888x c0888x2 = x10.C().f21002S;
        if (c0888x2 != null) {
            c0888x2.f21012k = false;
        }
        Integer num = (Integer) l10.f14672i.get(c0707m);
        int intValue = num != null ? num.intValue() : LinearLayoutManager.INVALID_OFFSET;
        this.u.h(intValue, c0707m);
        return intValue;
    }

    @Override // Q0.L
    public final int x(int i10) {
        Y.i u = this.f14706p.f20990p.u();
        Q0.M K02 = u.K0();
        LayoutNode layoutNode = (LayoutNode) u.f18534a;
        return K02.c(layoutNode.getOuterCoordinator$ui_release(), layoutNode.l(), i10);
    }
}
