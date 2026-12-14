package v8;

import Rh.C;

/* loaded from: classes3.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final int f56685a;

    public j(int i10) {
        this.f56685a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f56685a == ((j) obj).f56685a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56685a);
    }

    public final String toString() {
        return C.j(this.f56685a, "HttpFailure(code=", ")");
    }
}
