package Ci;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Qi.a f2750a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2751b;

    public d(Qi.a expectedType, Object response) {
        Intrinsics.d(expectedType, "expectedType");
        Intrinsics.d(response, "response");
        this.f2750a = expectedType;
        this.f2751b = response;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f2750a, dVar.f2750a) && Intrinsics.areEqual(this.f2751b, dVar.f2751b);
    }

    public final int hashCode() {
        return this.f2751b.hashCode() + (this.f2750a.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.f2750a + ", response=" + this.f2751b + ')';
    }
}
