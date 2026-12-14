package x7;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b extends d {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f57467a;

    public b(Throwable th2) {
        this.f57467a = th2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f57467a, ((b) obj).f57467a);
    }

    public final int hashCode() {
        return this.f57467a.hashCode();
    }

    public final String toString() {
        return "NetworkError(throwable=" + this.f57467a + ")";
    }
}
