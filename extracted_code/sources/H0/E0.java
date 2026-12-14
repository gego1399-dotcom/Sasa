package h0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import r0.AbstractC4681f;

/* loaded from: classes3.dex */
public abstract class E0 extends r0.w implements r0.o, InterfaceC3475b0, O0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f45718b;

    /* renamed from: c, reason: collision with root package name */
    public r0.x f45719c;

    @Override // r0.o
    public final I0 b() {
        switch (this.f45718b) {
        }
        return W.f45776f;
    }

    public int e() {
        return ((D0) r0.n.t((D0) this.f45719c, this)).f45711c;
    }

    @Override // r0.v
    public final r0.x f(r0.x xVar, r0.x xVar2, r0.x xVar3) {
        switch (this.f45718b) {
            case 0:
                if (((D0) xVar2).f45711c == ((D0) xVar3).f45711c) {
                }
                break;
            default:
                if (((F0) xVar2).f45723c == ((F0) xVar3).f45723c) {
                }
                break;
        }
        return xVar2;
    }

    public void g(int i10) {
        AbstractC4681f k10;
        D0 d02 = (D0) r0.n.i((D0) this.f45719c);
        if (d02.f45711c != i10) {
            D0 d03 = (D0) this.f45719c;
            synchronized (r0.n.f54460c) {
                k10 = r0.n.k();
                ((D0) r0.n.o(d03, this, k10, d02)).f45711c = i10;
                Unit unit = Unit.INSTANCE;
            }
            r0.n.n(k10, this);
        }
    }

    @Override // h0.O0
    public Object getValue() {
        switch (this.f45718b) {
            case 0:
                return Integer.valueOf(e());
            default:
                return Long.valueOf(((F0) r0.n.t((F0) this.f45719c, this)).f45723c);
        }
    }

    public void h(long j10) {
        AbstractC4681f k10;
        F0 f02 = (F0) r0.n.i((F0) this.f45719c);
        if (f02.f45723c != j10) {
            F0 f03 = (F0) this.f45719c;
            synchronized (r0.n.f54460c) {
                k10 = r0.n.k();
                ((F0) r0.n.o(f03, this, k10, f02)).f45723c = j10;
                Unit unit = Unit.INSTANCE;
            }
            r0.n.n(k10, this);
        }
    }

    @Override // r0.v
    public final r0.x n() {
        switch (this.f45718b) {
            case 0:
                return (D0) this.f45719c;
            default:
                return (F0) this.f45719c;
        }
    }

    @Override // r0.v
    public final void r(r0.x xVar) {
        switch (this.f45718b) {
            case 0:
                Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
                this.f45719c = (D0) xVar;
                break;
            default:
                Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
                this.f45719c = (F0) xVar;
                break;
        }
    }

    @Override // h0.InterfaceC3475b0
    public void setValue(Object obj) {
        switch (this.f45718b) {
            case 0:
                g(((Number) obj).intValue());
                break;
            default:
                h(((Number) obj).longValue());
                break;
        }
    }

    public final String toString() {
        switch (this.f45718b) {
            case 0:
                return "MutableIntState(value=" + ((D0) r0.n.i((D0) this.f45719c)).f45711c + ")@" + hashCode();
            default:
                return "MutableLongState(value=" + ((F0) r0.n.i((F0) this.f45719c)).f45723c + ")@" + hashCode();
        }
    }
}
