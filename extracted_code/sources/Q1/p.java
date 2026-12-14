package q1;

import A.B;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final p f54253e = new p(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f54254a;

    /* renamed from: b, reason: collision with root package name */
    public final int f54255b;

    /* renamed from: c, reason: collision with root package name */
    public final int f54256c;

    /* renamed from: d, reason: collision with root package name */
    public final int f54257d;

    public p(int i10, int i11, int i12, int i13) {
        this.f54254a = i10;
        this.f54255b = i11;
        this.f54256c = i12;
        this.f54257d = i13;
    }

    public final long a() {
        return (((b() / 2) + this.f54255b) & 4294967295L) | (((d() / 2) + this.f54254a) << 32);
    }

    public final int b() {
        return this.f54257d - this.f54255b;
    }

    public final long c() {
        return (this.f54254a << 32) | (this.f54255b & 4294967295L);
    }

    public final int d() {
        return this.f54256c - this.f54254a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f54254a == pVar.f54254a && this.f54255b == pVar.f54255b && this.f54256c == pVar.f54256c && this.f54257d == pVar.f54257d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f54257d) + B.e(this.f54256c, B.e(this.f54255b, Integer.hashCode(this.f54254a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f54254a);
        sb2.append(", ");
        sb2.append(this.f54255b);
        sb2.append(", ");
        sb2.append(this.f54256c);
        sb2.append(", ");
        return j0.f.j(sb2, this.f54257d, ')');
    }
}
