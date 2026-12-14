package bf;

import j0.f;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f23102a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23103b;

    public c(int i10, int i11) {
        this.f23102a = i10;
        this.f23103b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f23102a == cVar.f23102a && this.f23103b == cVar.f23103b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23103b) + (Integer.hashCode(this.f23102a) * 31);
    }

    public final String toString() {
        return f.e(this.f23102a, this.f23103b, "Vector(x=", ", y=", ")");
    }
}
