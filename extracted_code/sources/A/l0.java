package A;

import B.P0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f154a;

    /* renamed from: b, reason: collision with root package name */
    public final P0 f155b;

    public l0(long j10, P0 p02) {
        this.f154a = j10;
        this.f155b = p02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Float.compare(0.92f, 0.92f) == 0 && A0.W.a(this.f154a, l0Var.f154a) && Intrinsics.areEqual(this.f155b, l0Var.f155b);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(0.92f) * 31;
        int i10 = A0.W.f284c;
        return this.f155b.hashCode() + B.f(hashCode, 31, this.f154a);
    }

    public final String toString() {
        return "Scale(scale=0.92, transformOrigin=" + ((Object) A0.W.d(this.f154a)) + ", animationSpec=" + this.f155b + ')';
    }
}
