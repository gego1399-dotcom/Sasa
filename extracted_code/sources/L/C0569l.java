package L;

import S0.InterfaceC0883s;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* renamed from: L.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0569l extends AbstractC4836q implements InterfaceC0883s {

    /* renamed from: o, reason: collision with root package name */
    public androidx.compose.foundation.lazy.layout.c f9476o;

    @Override // t0.AbstractC4836q
    public final void C0() {
        this.f9476o.getClass();
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        androidx.compose.foundation.lazy.layout.c cVar = this.f9476o;
        cVar.c();
        cVar.f20757b = null;
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        ArrayList arrayList = this.f9476o.f20763h;
        if (arrayList.size() <= 0) {
            m.a();
        } else {
            A.B.u(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0569l) && Intrinsics.areEqual(this.f9476o, ((C0569l) obj).f9476o);
    }

    public final int hashCode() {
        return this.f9476o.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f9476o + ')';
    }
}
