package kotlin.jvm.internal;

/* loaded from: classes4.dex */
public final class o implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f50896a;

    public o(String str, Class jClass) {
        Intrinsics.d(jClass, "jClass");
        this.f50896a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f50896a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return Intrinsics.areEqual(this.f50896a, ((o) obj).f50896a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f50896a.hashCode();
    }

    public final String toString() {
        return this.f50896a.toString() + " (Kotlin reflection is not available)";
    }
}
