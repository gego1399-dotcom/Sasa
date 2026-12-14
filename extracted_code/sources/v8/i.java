package v8;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Exception f56684a;

    public i(Exception exc) {
        this.f56684a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.areEqual(this.f56684a, ((i) obj).f56684a);
    }

    public final int hashCode() {
        return this.f56684a.hashCode();
    }

    public final String toString() {
        return "ExceptionFailure(cause=" + this.f56684a + ")";
    }
}
