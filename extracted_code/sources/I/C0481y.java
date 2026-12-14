package I;

import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* renamed from: I.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0481y implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f6909a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f6910b;

    public C0481y(p0 p0Var, p0 p0Var2) {
        this.f6909a = p0Var;
        this.f6910b = p0Var2;
    }

    @Override // I.p0
    public final int a(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        int a2 = this.f6909a.a(interfaceC4633e, tVar) - this.f6910b.a(interfaceC4633e, tVar);
        if (a2 < 0) {
            return 0;
        }
        return a2;
    }

    @Override // I.p0
    public final int b(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        int b7 = this.f6909a.b(interfaceC4633e, tVar) - this.f6910b.b(interfaceC4633e, tVar);
        if (b7 < 0) {
            return 0;
        }
        return b7;
    }

    @Override // I.p0
    public final int c(InterfaceC4633e interfaceC4633e) {
        int c2 = this.f6909a.c(interfaceC4633e) - this.f6910b.c(interfaceC4633e);
        if (c2 < 0) {
            return 0;
        }
        return c2;
    }

    @Override // I.p0
    public final int d(InterfaceC4633e interfaceC4633e) {
        int d7 = this.f6909a.d(interfaceC4633e) - this.f6910b.d(interfaceC4633e);
        if (d7 < 0) {
            return 0;
        }
        return d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0481y)) {
            return false;
        }
        C0481y c0481y = (C0481y) obj;
        return Intrinsics.areEqual(c0481y.f6909a, this.f6909a) && Intrinsics.areEqual(c0481y.f6910b, this.f6910b);
    }

    public final int hashCode() {
        return this.f6910b.hashCode() + (this.f6909a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f6909a + " - " + this.f6910b + ')';
    }
}
