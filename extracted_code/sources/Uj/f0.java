package Uj;

import Rj.InterfaceC0851g;
import ak.InterfaceC1167K;

/* loaded from: classes4.dex */
public abstract class f0 extends AbstractC0961s implements InterfaceC0851g, Rj.p {
    @Override // Rj.InterfaceC0851g
    public final boolean isExternal() {
        return ((dk.G) w()).f42766f;
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isInfix() {
        w();
        return false;
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isInline() {
        return ((dk.G) w()).f42769i;
    }

    @Override // Rj.InterfaceC0851g
    public final boolean isOperator() {
        w();
        return false;
    }

    @Override // Rj.InterfaceC0847c
    public final boolean isSuspend() {
        w();
        return false;
    }

    @Override // Uj.AbstractC0961s
    public final F l() {
        return x().f16338f;
    }

    @Override // Uj.AbstractC0961s
    public final Vj.e m() {
        return null;
    }

    @Override // Uj.AbstractC0961s
    public final boolean p() {
        return x().p();
    }

    public abstract InterfaceC1167K w();

    public abstract l0 x();
}
