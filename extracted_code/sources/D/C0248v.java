package D;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: D.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0248v {

    /* renamed from: a, reason: collision with root package name */
    public final float f3014a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.T f3015b;

    public C0248v(float f6, A0.T t9) {
        this.f3014a = f6;
        this.f3015b = t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0248v)) {
            return false;
        }
        C0248v c0248v = (C0248v) obj;
        return q1.i.a(this.f3014a, c0248v.f3014a) && Intrinsics.areEqual(this.f3015b, c0248v.f3015b);
    }

    public final int hashCode() {
        return this.f3015b.hashCode() + (Float.hashCode(this.f3014a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) q1.i.b(this.f3014a)) + ", brush=" + this.f3015b + ')';
    }
}
