package V;

import D.C0239l;
import M0.C0596o;
import M0.J;
import M0.O;
import S0.AbstractC0881p;
import S0.InterfaceC0878m;
import S0.InterfaceC0884t;
import a0.C1058L;
import androidx.compose.ui.node.NodeCoordinator;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.W;

/* loaded from: classes3.dex */
public final class e extends AbstractC0881p implements InterfaceC0878m, InterfaceC0884t {

    /* renamed from: q, reason: collision with root package name */
    public C1058L f16419q;

    /* renamed from: r, reason: collision with root package name */
    public final InterfaceC3475b0 f16420r = androidx.compose.runtime.d.i(null, W.f45773c);

    public e(C1058L c1058l) {
        this.f16419q = c1058l;
        C0239l c0239l = new C0239l(3, this);
        C0596o c0596o = J.f9948a;
        K0(new O(null, null, c0239l));
    }

    @Override // S0.InterfaceC0884t
    public final void v0(NodeCoordinator nodeCoordinator) {
        ((H0) this.f16420r).setValue(nodeCoordinator);
    }
}
