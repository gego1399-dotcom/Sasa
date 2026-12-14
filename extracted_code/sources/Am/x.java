package am;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f20163a;

    public x(String str) {
        this.f20163a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.areEqual(this.f20163a, ((x) obj).f20163a);
    }

    public final int hashCode() {
        return this.f20163a.hashCode();
    }

    public final String toString() {
        return A.B.m("Value(text=", this.f20163a, ")");
    }
}
