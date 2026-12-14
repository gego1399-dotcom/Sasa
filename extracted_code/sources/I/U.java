package I;

/* loaded from: classes3.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final int f6767a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6768b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6769c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6770d;

    public U(int i10, int i11, int i12, int i13) {
        this.f6767a = i10;
        this.f6768b = i11;
        this.f6769c = i12;
        this.f6770d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u = (U) obj;
        return this.f6767a == u.f6767a && this.f6768b == u.f6768b && this.f6769c == u.f6769c && this.f6770d == u.f6770d;
    }

    public final int hashCode() {
        return (((((this.f6767a * 31) + this.f6768b) * 31) + this.f6769c) * 31) + this.f6770d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f6767a);
        sb2.append(", top=");
        sb2.append(this.f6768b);
        sb2.append(", right=");
        sb2.append(this.f6769c);
        sb2.append(", bottom=");
        return j0.f.j(sb2, this.f6770d, ')');
    }
}
