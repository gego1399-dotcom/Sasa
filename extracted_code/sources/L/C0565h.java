package L;

/* renamed from: L.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0565h {

    /* renamed from: a, reason: collision with root package name */
    public final int f9467a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9468b;

    public C0565h(int i10, int i11) {
        this.f9467a = i10;
        this.f9468b = i11;
        if (!(i10 >= 0)) {
            H.b.a("negative start index");
        }
        if (i11 >= i10) {
            return;
        }
        H.b.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0565h)) {
            return false;
        }
        C0565h c0565h = (C0565h) obj;
        return this.f9467a == c0565h.f9467a && this.f9468b == c0565h.f9468b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9468b) + (Integer.hashCode(this.f9467a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f9467a);
        sb2.append(", end=");
        return j0.f.j(sb2, this.f9468b, ')');
    }
}
