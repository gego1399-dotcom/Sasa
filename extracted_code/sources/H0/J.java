package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class J implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f45729a;

    public J(InterfaceC3475b0 interfaceC3475b0) {
        this.f45729a = interfaceC3475b0;
    }

    @Override // h0.R0
    public final Object a(InterfaceC3489i0 interfaceC3489i0) {
        return ((H0) this.f45729a).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J) && Intrinsics.areEqual(this.f45729a, ((J) obj).f45729a);
    }

    public final int hashCode() {
        return this.f45729a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f45729a + ')';
    }
}
