package h0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import r0.AbstractC4681f;

/* loaded from: classes3.dex */
public abstract class C0 extends r0.w implements r0.o, InterfaceC3475b0, O0 {

    /* renamed from: b, reason: collision with root package name */
    public B0 f45709b;

    @Override // r0.o
    public final I0 b() {
        return W.f45776f;
    }

    public final float e() {
        return ((B0) r0.n.t(this.f45709b, this)).f45706c;
    }

    @Override // r0.v
    public final r0.x f(r0.x xVar, r0.x xVar2, r0.x xVar3) {
        if (((B0) xVar2).f45706c == ((B0) xVar3).f45706c) {
            return xVar2;
        }
        return null;
    }

    public final void g(float f6) {
        AbstractC4681f k10;
        B0 b0 = (B0) r0.n.i(this.f45709b);
        if (b0.f45706c == f6) {
            return;
        }
        B0 b02 = this.f45709b;
        synchronized (r0.n.f54460c) {
            k10 = r0.n.k();
            ((B0) r0.n.o(b02, this, k10, b0)).f45706c = f6;
            Unit unit = Unit.INSTANCE;
        }
        r0.n.n(k10, this);
    }

    @Override // h0.O0
    public Object getValue() {
        return Float.valueOf(e());
    }

    @Override // r0.v
    public final r0.x n() {
        return this.f45709b;
    }

    @Override // r0.v
    public final void r(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f45709b = (B0) xVar;
    }

    @Override // h0.InterfaceC3475b0
    public void setValue(Object obj) {
        g(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((B0) r0.n.i(this.f45709b)).f45706c + ")@" + hashCode();
    }
}
