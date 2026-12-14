package v9;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f56751a;

    /* renamed from: b, reason: collision with root package name */
    public final int f56752b;

    /* renamed from: c, reason: collision with root package name */
    public final int f56753c;

    public n(int i10, int i11, int i12) {
        this.f56751a = i10;
        this.f56752b = i11;
        this.f56753c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f56751a == nVar.f56751a && this.f56752b == nVar.f56752b && this.f56753c == nVar.f56753c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56753c) + A.B.e(this.f56752b, Integer.hashCode(this.f56751a) * 31, 31);
    }

    public final String toString() {
        return Rh.C.k(this.f56753c, ")", j0.f.k(this.f56751a, this.f56752b, "InfoRow(icon=", ", subtitle=", ", body="));
    }
}
