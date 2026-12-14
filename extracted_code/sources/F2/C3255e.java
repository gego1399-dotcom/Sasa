package f2;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: f2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3255e {

    /* renamed from: a, reason: collision with root package name */
    public final String f44413a;

    public C3255e(String name) {
        Intrinsics.d(name, "name");
        this.f44413a = name;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3255e)) {
            return false;
        }
        return Intrinsics.areEqual(this.f44413a, ((C3255e) obj).f44413a);
    }

    public final int hashCode() {
        return this.f44413a.hashCode();
    }

    public final String toString() {
        return this.f44413a;
    }
}
