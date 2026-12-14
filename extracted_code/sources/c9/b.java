package c9;

import A.B;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f23600a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23601b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23602c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23603d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23604e;

    /* renamed from: f, reason: collision with root package name */
    public final long f23605f;

    /* renamed from: g, reason: collision with root package name */
    public final long f23606g;

    /* renamed from: h, reason: collision with root package name */
    public final long f23607h;

    /* renamed from: i, reason: collision with root package name */
    public final long f23608i;

    /* renamed from: j, reason: collision with root package name */
    public final long f23609j;

    /* renamed from: k, reason: collision with root package name */
    public final long f23610k;

    /* renamed from: l, reason: collision with root package name */
    public final long f23611l;
    public final long m;

    public b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22) {
        this.f23600a = j10;
        this.f23601b = j11;
        this.f23602c = j12;
        this.f23603d = j13;
        this.f23604e = j14;
        this.f23605f = j15;
        this.f23606g = j16;
        this.f23607h = j17;
        this.f23608i = j18;
        this.f23609j = j19;
        this.f23610k = j20;
        this.f23611l = j21;
        this.m = j22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f23600a == bVar.f23600a && this.f23601b == bVar.f23601b && this.f23602c == bVar.f23602c && this.f23603d == bVar.f23603d && this.f23604e == bVar.f23604e && this.f23605f == bVar.f23605f && this.f23606g == bVar.f23606g && this.f23607h == bVar.f23607h && this.f23608i == bVar.f23608i && this.f23609j == bVar.f23609j && this.f23610k == bVar.f23610k && this.f23611l == bVar.f23611l && this.m == bVar.m;
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + B.f(B.f(B.f(B.f(B.f(B.f(B.f(B.f(B.f(B.f(B.f(Long.hashCode(this.f23600a) * 31, 31, this.f23601b), 31, this.f23602c), 31, this.f23603d), 31, this.f23604e), 31, this.f23605f), 31, this.f23606g), 31, this.f23607h), 31, this.f23608i), 31, this.f23609j), 31, this.f23610k), 31, this.f23611l);
    }

    public final String toString() {
        StringBuilder n = j0.f.n("ColorTokens(disabled=", this.f23600a, ", error=");
        n.append(this.f23601b);
        B.y(n, ", inverse=", this.f23602c, ", action=");
        n.append(this.f23603d);
        B.y(n, ", success=", this.f23604e, ", primary=");
        n.append(this.f23605f);
        B.y(n, ", secondary=", this.f23606g, ", formBorder=");
        n.append(this.f23607h);
        B.y(n, ", border=", this.f23608i, ", outline=");
        n.append(this.f23609j);
        B.y(n, ", formBackground=", this.f23610k, ", background=");
        n.append(this.f23611l);
        n.append(", scrolledContainer=");
        n.append(this.m);
        n.append(")");
        return n.toString();
    }
}
