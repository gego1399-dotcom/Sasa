package Vk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17095a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17096b;

    public a(Object obj, Object obj2) {
        this.f17095a = obj;
        this.f17096b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f17095a, aVar.f17095a) && Intrinsics.areEqual(this.f17096b, aVar.f17096b);
    }

    public final int hashCode() {
        Object obj = this.f17095a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f17096b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f17095a + ", upper=" + this.f17096b + ')';
    }
}
