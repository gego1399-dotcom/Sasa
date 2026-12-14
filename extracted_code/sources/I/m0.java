package I;

import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class m0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f6844a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f6845b;

    public m0(p0 p0Var, p0 p0Var2) {
        this.f6844a = p0Var;
        this.f6845b = p0Var2;
    }

    @Override // I.p0
    public final int a(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return Math.max(this.f6844a.a(interfaceC4633e, tVar), this.f6845b.a(interfaceC4633e, tVar));
    }

    @Override // I.p0
    public final int b(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return Math.max(this.f6844a.b(interfaceC4633e, tVar), this.f6845b.b(interfaceC4633e, tVar));
    }

    @Override // I.p0
    public final int c(InterfaceC4633e interfaceC4633e) {
        return Math.max(this.f6844a.c(interfaceC4633e), this.f6845b.c(interfaceC4633e));
    }

    @Override // I.p0
    public final int d(InterfaceC4633e interfaceC4633e) {
        return Math.max(this.f6844a.d(interfaceC4633e), this.f6845b.d(interfaceC4633e));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.areEqual(m0Var.f6844a, this.f6844a) && Intrinsics.areEqual(m0Var.f6845b, this.f6845b);
    }

    public final int hashCode() {
        return (this.f6845b.hashCode() * 31) + this.f6844a.hashCode();
    }

    public final String toString() {
        return "(" + this.f6844a + " ∪ " + this.f6845b + ')';
    }
}
