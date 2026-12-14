package e;

import androidx.lifecycle.InterfaceC1349x;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class z extends Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final y f43100a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1349x f43101b;

    public z(InterfaceC1349x interfaceC1349x, y callback) {
        Intrinsics.d(callback, "callback");
        this.f43100a = callback;
        this.f43101b = interfaceC1349x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.f43100a, zVar.f43100a) && Intrinsics.areEqual(this.f43101b, zVar.f43101b);
    }

    public final int hashCode() {
        int hashCode = this.f43100a.hashCode() * 31;
        InterfaceC1349x interfaceC1349x = this.f43101b;
        return hashCode + (interfaceC1349x == null ? 0 : interfaceC1349x.hashCode());
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f43100a + ", owner=" + this.f43101b + ')';
    }
}
