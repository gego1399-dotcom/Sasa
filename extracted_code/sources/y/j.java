package Y;

import P.Z;
import S0.InterfaceC0878m;
import S0.InterfaceC0879n;
import S0.InterfaceC0884t;
import a0.C1067V;
import androidx.compose.ui.node.NodeCoordinator;
import h0.H0;
import h0.InterfaceC3475b0;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class j extends AbstractC4836q implements InterfaceC0878m, InterfaceC0884t, InterfaceC0879n {

    /* renamed from: o, reason: collision with root package name */
    public b f18536o;

    /* renamed from: p, reason: collision with root package name */
    public Z f18537p;

    /* renamed from: q, reason: collision with root package name */
    public C1067V f18538q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC3475b0 f18539r = androidx.compose.runtime.d.j(null);

    public j(b bVar, Z z5, C1067V c1067v) {
        this.f18536o = bVar;
        this.f18537p = z5;
        this.f18538q = c1067v;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        b bVar = this.f18536o;
        if (bVar.f18513a != null) {
            H.b.c("Expected textInputModifierNode to be null");
        }
        bVar.f18513a = this;
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        this.f18536o.k(this);
    }

    @Override // S0.InterfaceC0884t
    public final void v0(NodeCoordinator nodeCoordinator) {
        ((H0) this.f18539r).setValue(nodeCoordinator);
    }
}
