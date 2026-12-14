package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Q0 implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45762a;

    public Q0(Object obj) {
        this.f45762a = obj;
    }

    @Override // h0.R0
    public final Object a(InterfaceC3489i0 interfaceC3489i0) {
        return this.f45762a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Q0) && Intrinsics.areEqual(this.f45762a, ((Q0) obj).f45762a);
    }

    public final int hashCode() {
        Object obj = this.f45762a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f45762a + ')';
    }
}
