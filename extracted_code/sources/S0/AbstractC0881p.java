package S0;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.C5247E;

/* renamed from: S0.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0881p extends AbstractC4836q {

    /* renamed from: o, reason: collision with root package name */
    public final int f14867o = l0.e(this);

    /* renamed from: p, reason: collision with root package name */
    public AbstractC4836q f14868p;

    @Override // t0.AbstractC4836q
    public final void A0() {
        super.A0();
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.J0(this.f55005h);
            if (!abstractC4836q.n) {
                abstractC4836q.A0();
            }
        }
    }

    @Override // t0.AbstractC4836q
    public final void B0() {
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.B0();
        }
        super.B0();
    }

    @Override // t0.AbstractC4836q
    public final void F0() {
        super.F0();
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.F0();
        }
    }

    @Override // t0.AbstractC4836q
    public final void G0() {
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.G0();
        }
        super.G0();
    }

    @Override // t0.AbstractC4836q
    public final void H0() {
        super.H0();
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.H0();
        }
    }

    @Override // t0.AbstractC4836q
    public final void I0(AbstractC4836q abstractC4836q) {
        this.f54998a = abstractC4836q;
        for (AbstractC4836q abstractC4836q2 = this.f14868p; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
            abstractC4836q2.I0(abstractC4836q);
        }
    }

    @Override // t0.AbstractC4836q
    public final void J0(NodeCoordinator nodeCoordinator) {
        this.f55005h = nodeCoordinator;
        for (AbstractC4836q abstractC4836q = this.f14868p; abstractC4836q != null; abstractC4836q = abstractC4836q.f55003f) {
            abstractC4836q.J0(nodeCoordinator);
        }
    }

    public final InterfaceC0879n K0(InterfaceC0879n interfaceC0879n) {
        AbstractC4836q abstractC4836q = ((AbstractC4836q) interfaceC0879n).f54998a;
        if (abstractC4836q != interfaceC0879n) {
            AbstractC4836q abstractC4836q2 = interfaceC0879n instanceof AbstractC4836q ? (AbstractC4836q) interfaceC0879n : null;
            AbstractC4836q abstractC4836q3 = abstractC4836q2 != null ? abstractC4836q2.f55002e : null;
            if (abstractC4836q != this.f54998a || !Intrinsics.areEqual(abstractC4836q3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
        } else {
            if (abstractC4836q.n) {
                P0.a.b("Cannot delegate to an already attached node");
            }
            abstractC4836q.I0(this.f54998a);
            int i10 = this.f55000c;
            int f6 = l0.f(abstractC4836q);
            abstractC4836q.f55000c = f6;
            int i11 = this.f55000c;
            int i12 = f6 & 2;
            if (i12 != 0 && (i11 & 2) != 0 && !(this instanceof C)) {
                P0.a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + abstractC4836q);
            }
            abstractC4836q.f55003f = this.f14868p;
            this.f14868p = abstractC4836q;
            abstractC4836q.f55002e = this;
            M0(f6 | this.f55000c, false);
            if (this.n) {
                if (i12 == 0 || (i10 & 2) != 0) {
                    J0(this.f55005h);
                } else {
                    C0871h0 c0871h0 = AbstractC0880o.g(this).f20938E;
                    this.f54998a.J0(null);
                    c0871h0.q();
                }
                abstractC4836q.A0();
                abstractC4836q.G0();
                if (!abstractC4836q.n) {
                    P0.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                l0.a(abstractC4836q, -1, 1);
            }
        }
        return interfaceC0879n;
    }

    public final void L0(InterfaceC0879n interfaceC0879n) {
        AbstractC4836q abstractC4836q = null;
        for (AbstractC4836q abstractC4836q2 = this.f14868p; abstractC4836q2 != null; abstractC4836q2 = abstractC4836q2.f55003f) {
            if (abstractC4836q2 == interfaceC0879n) {
                boolean z5 = abstractC4836q2.n;
                if (z5) {
                    C5247E c5247e = l0.f14860a;
                    if (!z5) {
                        P0.a.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    l0.a(abstractC4836q2, -1, 2);
                    abstractC4836q2.H0();
                    abstractC4836q2.B0();
                }
                abstractC4836q2.I0(abstractC4836q2);
                abstractC4836q2.f55001d = 0;
                if (abstractC4836q == null) {
                    this.f14868p = abstractC4836q2.f55003f;
                } else {
                    abstractC4836q.f55003f = abstractC4836q2.f55003f;
                }
                abstractC4836q2.f55003f = null;
                abstractC4836q2.f55002e = null;
                int i10 = this.f55000c;
                int f6 = l0.f(this);
                M0(f6, true);
                if (this.n && (i10 & 2) != 0 && (f6 & 2) == 0) {
                    C0871h0 c0871h0 = AbstractC0880o.g(this).f20938E;
                    this.f54998a.J0(null);
                    c0871h0.q();
                    return;
                }
                return;
            }
            abstractC4836q = abstractC4836q2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC0879n).toString());
    }

    public final void M0(int i10, boolean z5) {
        AbstractC4836q abstractC4836q;
        int i11 = this.f55000c;
        this.f55000c = i10;
        if (i11 != i10) {
            AbstractC4836q abstractC4836q2 = this.f54998a;
            if (abstractC4836q2 == this) {
                this.f55001d = i10;
            }
            if (this.n) {
                AbstractC4836q abstractC4836q3 = this;
                while (abstractC4836q3 != null) {
                    i10 |= abstractC4836q3.f55000c;
                    abstractC4836q3.f55000c = i10;
                    if (abstractC4836q3 == abstractC4836q2) {
                        break;
                    } else {
                        abstractC4836q3 = abstractC4836q3.f55002e;
                    }
                }
                if (z5 && abstractC4836q3 == abstractC4836q2) {
                    i10 = l0.f(abstractC4836q2);
                    abstractC4836q2.f55000c = i10;
                }
                int i12 = i10 | ((abstractC4836q3 == null || (abstractC4836q = abstractC4836q3.f55003f) == null) ? 0 : abstractC4836q.f55001d);
                while (abstractC4836q3 != null) {
                    i12 |= abstractC4836q3.f55000c;
                    abstractC4836q3.f55001d = i12;
                    abstractC4836q3 = abstractC4836q3.f55002e;
                }
            }
        }
    }
}
