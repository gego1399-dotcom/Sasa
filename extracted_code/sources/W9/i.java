package W9;

import Rh.C;

/* loaded from: classes3.dex */
public final class i extends k {

    /* renamed from: a, reason: collision with root package name */
    public final int f17838a;

    public i(int i10) {
        this.f17838a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f17838a == ((i) obj).f17838a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17838a);
    }

    public final String toString() {
        return C.j(this.f17838a, "Exact(value=", ")");
    }
}
