package f;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3229e extends Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f44261a;

    /* renamed from: b, reason: collision with root package name */
    public final long f44262b;

    public C3229e(Object obj, long j10) {
        this.f44261a = obj;
        this.f44262b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3229e)) {
            return false;
        }
        C3229e c3229e = (C3229e) obj;
        return Intrinsics.areEqual(this.f44261a, c3229e.f44261a) && this.f44262b == c3229e.f44262b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f44262b) + (this.f44261a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PredictiveBackHandlerInfo(owner=");
        sb2.append(this.f44261a);
        sb2.append(", compositeKey=");
        return C.r(sb2, this.f44262b, ')');
    }
}
