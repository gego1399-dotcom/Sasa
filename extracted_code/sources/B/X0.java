package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class X0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0159s f1086a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0171y f1087b;

    public X0(AbstractC0159s abstractC0159s, InterfaceC0171y interfaceC0171y) {
        this.f1086a = abstractC0159s;
        this.f1087b = interfaceC0171y;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X0)) {
            return false;
        }
        X0 x02 = (X0) obj;
        return Intrinsics.areEqual(this.f1086a, x02.f1086a) && Intrinsics.areEqual(this.f1087b, x02.f1087b);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.f1087b.hashCode() + (this.f1086a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f1086a + ", easing=" + this.f1087b + ", arcMode=ArcMode(value=0))";
    }
}
