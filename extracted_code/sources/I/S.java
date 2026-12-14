package I;

import Q0.InterfaceC0718y;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import t0.InterfaceC4835p;

/* loaded from: classes3.dex */
public final class S implements InterfaceC0718y, R0.c, InterfaceC4835p {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f6762a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f6763b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f6764c;

    public S(p0 p0Var) {
        this.f6762a = p0Var;
        this.f6763b = androidx.compose.runtime.d.j(p0Var);
        this.f6764c = androidx.compose.runtime.d.j(p0Var);
    }

    @Override // Q0.InterfaceC0718y
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        InterfaceC3475b0 interfaceC3475b0 = this.f6763b;
        int a2 = ((p0) ((H0) interfaceC3475b0).getValue()).a(o3, o3.getLayoutDirection());
        int d7 = ((p0) ((H0) interfaceC3475b0).getValue()).d(o3);
        int b7 = ((p0) ((H0) interfaceC3475b0).getValue()).b(o3, o3.getLayoutDirection()) + a2;
        int c2 = ((p0) ((H0) interfaceC3475b0).getValue()).c(o3) + d7;
        Q0.b0 L10 = l10.L(AbstractC4632d.i(-b7, -c2, j10));
        return o3.Q(AbstractC4632d.g(L10.f12597a + b7, j10), AbstractC4632d.f(L10.f12598b + c2, j10), kotlin.collections.t.f50853a, new Q(L10, a2, d7, 0));
    }

    @Override // R0.c
    public final void e(R0.f fVar) {
        p0 p0Var = (p0) fVar.a(AbstractC0461d.f6800c);
        p0 p0Var2 = this.f6762a;
        ((H0) this.f6763b).setValue(new C0481y(p0Var2, p0Var));
        ((H0) this.f6764c).setValue(new m0(p0Var, p0Var2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof S) {
            return Intrinsics.areEqual(((S) obj).f6762a, this.f6762a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6762a.hashCode();
    }
}
