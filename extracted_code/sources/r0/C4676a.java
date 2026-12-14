package r0;

import B.C0164u0;
import h0.Y;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: r0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4676a extends C4677b {
    @Override // r0.C4677b
    public final C4677b C(Function1 function1, Function1 function12) {
        return (C4677b) ((AbstractC4681f) n.f(new C0164u0(7, new Ck.k(8, function1, function12))));
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void c() {
        synchronized (n.f54460c) {
            o();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void k() {
        r.k();
        throw null;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void l() {
        r.k();
        throw null;
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void m() {
        n.a();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final AbstractC4681f u(Function1 function1) {
        return (C4680e) ((AbstractC4681f) n.f(new C0164u0(7, new Y(1, function1))));
    }

    @Override // r0.C4677b
    public final j w() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
