package W9;

import A.B;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f17834a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17835b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17836c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17837d;

    public h(int i10, int i11, int i12, int i13) {
        this.f17834a = i10;
        this.f17835b = i11;
        this.f17836c = i12;
        this.f17837d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f17834a == hVar.f17834a && this.f17835b == hVar.f17835b && this.f17836c == hVar.f17836c && this.f17837d == hVar.f17837d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17837d) + B.e(this.f17836c, B.e(this.f17835b, Integer.hashCode(this.f17834a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder k10 = j0.f.k(this.f17834a, this.f17835b, "Padding(top=", ", bottom=", ", start=");
        k10.append(this.f17836c);
        k10.append(", end=");
        k10.append(this.f17837d);
        k10.append(")");
        return k10.toString();
    }

    public /* synthetic */ h(int i10, int i11, int i12, int i13, int i14) {
        this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : 12, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }
}
