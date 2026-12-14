package Y9;

import h0.InterfaceC3475b0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f18696a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f18697b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f18698c;

    public d(InterfaceC3475b0 text, InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02) {
        Intrinsics.d(text, "text");
        this.f18696a = text;
        this.f18697b = interfaceC3475b0;
        this.f18698c = interfaceC3475b02;
    }

    public static d a(d dVar, InterfaceC3475b0 interfaceC3475b0) {
        InterfaceC3475b0 textId = dVar.f18697b;
        InterfaceC3475b0 isVisible = dVar.f18698c;
        dVar.getClass();
        Intrinsics.d(textId, "textId");
        Intrinsics.d(isVisible, "isVisible");
        return new d(interfaceC3475b0, textId, isVisible);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f18696a, dVar.f18696a) && Intrinsics.areEqual(this.f18697b, dVar.f18697b) && Intrinsics.areEqual(this.f18698c, dVar.f18698c);
    }

    public final int hashCode() {
        return this.f18698c.hashCode() + ((this.f18697b.hashCode() + (this.f18696a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TextLabelState(text=" + this.f18696a + ", textId=" + this.f18697b + ", isVisible=" + this.f18698c + ")";
    }

    public /* synthetic */ d(InterfaceC3475b0 interfaceC3475b0, int i10) {
        this((i10 & 1) != 0 ? androidx.compose.runtime.d.j("") : interfaceC3475b0, androidx.compose.runtime.d.j(null), androidx.compose.runtime.d.j(Boolean.FALSE));
    }
}
