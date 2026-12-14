package I;

import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class T implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f6765a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4633e f6766b;

    public T(p0 p0Var, InterfaceC4633e interfaceC4633e) {
        this.f6765a = p0Var;
        this.f6766b = interfaceC4633e;
    }

    @Override // I.b0
    public final float a() {
        p0 p0Var = this.f6765a;
        InterfaceC4633e interfaceC4633e = this.f6766b;
        return interfaceC4633e.a0(p0Var.c(interfaceC4633e));
    }

    @Override // I.b0
    public final float b(q1.t tVar) {
        p0 p0Var = this.f6765a;
        InterfaceC4633e interfaceC4633e = this.f6766b;
        return interfaceC4633e.a0(p0Var.b(interfaceC4633e, tVar));
    }

    @Override // I.b0
    public final float c(q1.t tVar) {
        p0 p0Var = this.f6765a;
        InterfaceC4633e interfaceC4633e = this.f6766b;
        return interfaceC4633e.a0(p0Var.a(interfaceC4633e, tVar));
    }

    @Override // I.b0
    public final float d() {
        p0 p0Var = this.f6765a;
        InterfaceC4633e interfaceC4633e = this.f6766b;
        return interfaceC4633e.a0(p0Var.d(interfaceC4633e));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return Intrinsics.areEqual(this.f6765a, t9.f6765a) && Intrinsics.areEqual(this.f6766b, t9.f6766b);
    }

    public final int hashCode() {
        return this.f6766b.hashCode() + (this.f6765a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f6765a + ", density=" + this.f6766b + ')';
    }
}
