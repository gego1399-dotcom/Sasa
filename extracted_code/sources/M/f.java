package M;

import B5.A;
import Bj.h;
import F.C0335h;
import M0.C0585d;
import Q0.InterfaceC0716w;
import S0.AbstractC0880o;
import S0.B;
import androidx.compose.ui.node.NodeCoordinator;
import dl.J;
import kotlin.Unit;
import t0.AbstractC4836q;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class f extends AbstractC4836q implements X0.a, B {

    /* renamed from: o, reason: collision with root package name */
    public C0335h f9930o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9931p;

    public static final C5365c K0(f fVar, NodeCoordinator nodeCoordinator, C0585d c0585d) {
        C5365c c5365c;
        if (fVar.n && fVar.f9931p) {
            NodeCoordinator f6 = AbstractC0880o.f(fVar);
            if (!nodeCoordinator.P0().n) {
                nodeCoordinator = null;
            }
            if (nodeCoordinator != null && (c5365c = (C5365c) c0585d.invoke()) != null) {
                return c5365c.h(f6.v(nodeCoordinator, false).c());
            }
        }
        return null;
    }

    @Override // S0.B
    public final void c0(InterfaceC0716w interfaceC0716w) {
        this.f9931p = true;
    }

    @Override // X0.a
    public final Object m0(NodeCoordinator nodeCoordinator, C0585d c0585d, Cj.c cVar) {
        Object k10 = J.k(new e(this, nodeCoordinator, c0585d, new A(this, nodeCoordinator, c0585d, 4), null), cVar);
        return k10 == h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
