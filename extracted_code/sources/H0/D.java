package h0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class D implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f45710a;

    public D(Function1 function1) {
        this.f45710a = function1;
    }

    @Override // h0.R0
    public final Object a(InterfaceC3489i0 interfaceC3489i0) {
        return this.f45710a.invoke(interfaceC3489i0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D) && Intrinsics.areEqual(this.f45710a, ((D) obj).f45710a);
    }

    public final int hashCode() {
        return this.f45710a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f45710a + ')';
    }
}
