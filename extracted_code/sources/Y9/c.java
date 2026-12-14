package Y9;

import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f18694a;

    /* renamed from: b, reason: collision with root package name */
    public final d f18695b;

    public c(d textState, InterfaceC3475b0 interfaceC3475b0) {
        Intrinsics.d(textState, "textState");
        this.f18694a = interfaceC3475b0;
        this.f18695b = textState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f18694a, cVar.f18694a) && Intrinsics.areEqual(this.f18695b, cVar.f18695b);
    }

    public final int hashCode() {
        return this.f18695b.hashCode() + (this.f18694a.hashCode() * 31);
    }

    public final String toString() {
        return "InternalButtonState(isEnabled=" + this.f18694a + ", textState=" + this.f18695b + ")";
    }
}
