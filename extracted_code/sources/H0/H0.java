package h0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import r0.AbstractC4681f;
import r0.C4676a;

/* loaded from: classes3.dex */
public abstract class H0 extends r0.w implements r0.o {

    /* renamed from: b, reason: collision with root package name */
    public final I0 f45727b;

    /* renamed from: c, reason: collision with root package name */
    public G0 f45728c;

    public H0(Object obj, I0 i02) {
        this.f45727b = i02;
        AbstractC4681f k10 = r0.n.k();
        G0 g02 = new G0(k10.g(), obj);
        if (!(k10 instanceof C4676a)) {
            g02.f54498b = new G0(1, obj);
        }
        this.f45728c = g02;
    }

    @Override // r0.o
    public final I0 b() {
        return this.f45727b;
    }

    @Override // r0.v
    public final r0.x f(r0.x xVar, r0.x xVar2, r0.x xVar3) {
        if (this.f45727b.a(((G0) xVar2).f45726c, ((G0) xVar3).f45726c)) {
            return xVar2;
        }
        return null;
    }

    @Override // h0.O0
    public final Object getValue() {
        return ((G0) r0.n.t(this.f45728c, this)).f45726c;
    }

    @Override // r0.v
    public final r0.x n() {
        return this.f45728c;
    }

    @Override // r0.v
    public final void r(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f45728c = (G0) xVar;
    }

    @Override // h0.InterfaceC3475b0
    public final void setValue(Object obj) {
        AbstractC4681f k10;
        G0 g02 = (G0) r0.n.i(this.f45728c);
        if (this.f45727b.a(g02.f45726c, obj)) {
            return;
        }
        G0 g03 = this.f45728c;
        synchronized (r0.n.f54460c) {
            k10 = r0.n.k();
            ((G0) r0.n.o(g03, this, k10, g02)).f45726c = obj;
            Unit unit = Unit.INSTANCE;
        }
        r0.n.n(k10, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((G0) r0.n.i(this.f45728c)).f45726c + ")@" + hashCode();
    }
}
