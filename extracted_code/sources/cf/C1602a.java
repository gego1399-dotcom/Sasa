package cf;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: cf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1602a {

    /* renamed from: a, reason: collision with root package name */
    public final double f23730a;

    /* renamed from: b, reason: collision with root package name */
    public final double f23731b;

    public C1602a(double d7, double d8) {
        this.f23730a = d7;
        this.f23731b = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C1602a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type com.google.maps.android.geometry.Point");
        C1602a c1602a = (C1602a) obj;
        return this.f23730a == c1602a.f23730a && this.f23731b == c1602a.f23731b;
    }

    public final int hashCode() {
        return Double.hashCode(this.f23731b) + (Double.hashCode(this.f23730a) * 31);
    }

    public final String toString() {
        return "Point(x=" + this.f23730a + ", y=" + this.f23731b + ")";
    }
}
