package d1;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class O implements InterfaceC2831b {

    /* renamed from: a, reason: collision with root package name */
    public final String f41653a;

    public O(String str) {
        this.f41653a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O) {
            return Intrinsics.areEqual(this.f41653a, ((O) obj).f41653a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41653a.hashCode();
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f41653a, ')');
    }
}
