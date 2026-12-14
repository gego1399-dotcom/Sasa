package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class G implements InterfaceC2831b {

    /* renamed from: a, reason: collision with root package name */
    public final String f41622a;

    public final boolean equals(Object obj) {
        if (obj instanceof G) {
            return Intrinsics.areEqual(this.f41622a, ((G) obj).f41622a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41622a.hashCode();
    }

    public final String toString() {
        return Rh.C.i(')', "StringAnnotation(value=", this.f41622a);
    }
}
