package w0;

import S0.AbstractC0882q;
import S0.B;
import S0.I0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import o2.C4479d;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class f extends AbstractC4836q implements I0, B {

    /* renamed from: o, reason: collision with root package name */
    public f f56914o;

    /* renamed from: p, reason: collision with root package name */
    public f f56915p;

    /* renamed from: q, reason: collision with root package name */
    public long f56916q;

    @Override // t0.AbstractC4836q
    public final void D0() {
        this.f56915p = null;
        this.f56914o = null;
    }

    public final boolean K0(C4479d c4479d) {
        f fVar = this.f56914o;
        if (fVar != null) {
            return fVar.K0(c4479d);
        }
        f fVar2 = this.f56915p;
        if (fVar2 != null) {
            return fVar2.K0(c4479d);
        }
        return false;
    }

    public final void L0(C4479d c4479d) {
        f fVar = this.f56915p;
        if (fVar != null) {
            fVar.L0(c4479d);
            return;
        }
        f fVar2 = this.f56914o;
        if (fVar2 != null) {
            fVar2.L0(c4479d);
        }
    }

    public final void M0(C4479d c4479d) {
        f fVar = this.f56915p;
        if (fVar != null) {
            fVar.M0(c4479d);
        }
        f fVar2 = this.f56914o;
        if (fVar2 != null) {
            fVar2.M0(c4479d);
        }
        this.f56914o = null;
    }

    public final void N0(C4479d c4479d) {
        I0 i02;
        f fVar;
        f fVar2 = this.f56914o;
        if (fVar2 == null || !g.a(fVar2, q7.c.d(c4479d))) {
            if (this.f54998a.n) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                AbstractC0882q.t(this, new e(objectRef, this, c4479d));
                i02 = (I0) objectRef.f50892a;
            } else {
                i02 = null;
            }
            fVar = (f) i02;
        } else {
            fVar = fVar2;
        }
        if (fVar != null && fVar2 == null) {
            fVar.L0(c4479d);
            fVar.N0(c4479d);
            f fVar3 = this.f56915p;
            if (fVar3 != null) {
                fVar3.M0(c4479d);
            }
        } else if (fVar == null && fVar2 != null) {
            f fVar4 = this.f56915p;
            if (fVar4 != null) {
                fVar4.L0(c4479d);
                fVar4.N0(c4479d);
            }
            fVar2.M0(c4479d);
        } else if (!Intrinsics.areEqual(fVar, fVar2)) {
            if (fVar != null) {
                fVar.L0(c4479d);
                fVar.N0(c4479d);
            }
            if (fVar2 != null) {
                fVar2.M0(c4479d);
            }
        } else if (fVar != null) {
            fVar.N0(c4479d);
        } else {
            f fVar5 = this.f56915p;
            if (fVar5 != null) {
                fVar5.N0(c4479d);
            }
        }
        this.f56914o = fVar;
    }

    public final void O0(C4479d c4479d) {
        f fVar = this.f56915p;
        if (fVar != null) {
            fVar.O0(c4479d);
            return;
        }
        f fVar2 = this.f56914o;
        if (fVar2 != null) {
            fVar2.O0(c4479d);
        }
    }

    @Override // S0.I0
    public final Object g() {
        return d.f56910a;
    }

    @Override // S0.B
    public final void i(long j10) {
        this.f56916q = j10;
    }
}
