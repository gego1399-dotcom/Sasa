package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class N implements InterfaceC2831b {

    /* renamed from: a, reason: collision with root package name */
    public final String f41652a;

    public N(String str) {
        this.f41652a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof N) {
            return Intrinsics.areEqual(this.f41652a, ((N) obj).f41652a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41652a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("UrlAnnotation(url="), this.f41652a, ')');
    }
}
