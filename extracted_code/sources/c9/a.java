package c9;

import A.B;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f23596a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23597b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23598c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23599d;

    public a(int i10, int i11, int i12, int i13) {
        this.f23596a = i10;
        this.f23597b = i11;
        this.f23598c = i12;
        this.f23599d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23596a == aVar.f23596a && this.f23597b == aVar.f23597b && this.f23598c == aVar.f23598c && this.f23599d == aVar.f23599d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23599d) + B.e(this.f23598c, B.e(this.f23597b, Integer.hashCode(this.f23596a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder k10 = j0.f.k(this.f23596a, this.f23597b, "BorderRadius(bottomStart=", ", bottomEnd=", ", topStart=");
        k10.append(this.f23598c);
        k10.append(", topEnd=");
        k10.append(this.f23599d);
        k10.append(")");
        return k10.toString();
    }
}
