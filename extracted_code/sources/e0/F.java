package e0;

import A0.C0076u;

/* loaded from: classes3.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final long f43193a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43194b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43195c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43196d;

    /* renamed from: e, reason: collision with root package name */
    public final long f43197e;

    /* renamed from: f, reason: collision with root package name */
    public final long f43198f;

    /* renamed from: g, reason: collision with root package name */
    public final long f43199g;

    /* renamed from: h, reason: collision with root package name */
    public final long f43200h;

    /* renamed from: i, reason: collision with root package name */
    public final long f43201i;

    /* renamed from: j, reason: collision with root package name */
    public final long f43202j;

    /* renamed from: k, reason: collision with root package name */
    public final long f43203k;

    /* renamed from: l, reason: collision with root package name */
    public final long f43204l;

    public F(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f43193a = j10;
        this.f43194b = j11;
        this.f43195c = j12;
        this.f43196d = j13;
        this.f43197e = j14;
        this.f43198f = j15;
        this.f43199g = j16;
        this.f43200h = j17;
        this.f43201i = j18;
        this.f43202j = j19;
        this.f43203k = j20;
        this.f43204l = j21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof F)) {
            return false;
        }
        F f6 = (F) obj;
        return C0076u.c(this.f43193a, f6.f43193a) && C0076u.c(this.f43194b, f6.f43194b) && C0076u.c(this.f43195c, f6.f43195c) && C0076u.c(this.f43196d, f6.f43196d) && C0076u.c(this.f43197e, f6.f43197e) && C0076u.c(this.f43198f, f6.f43198f) && C0076u.c(this.f43199g, f6.f43199g) && C0076u.c(this.f43200h, f6.f43200h) && C0076u.c(this.f43201i, f6.f43201i) && C0076u.c(this.f43202j, f6.f43202j) && C0076u.c(this.f43203k, f6.f43203k) && C0076u.c(this.f43204l, f6.f43204l);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43204l) + A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(A.B.f(Long.hashCode(this.f43193a) * 31, 31, this.f43194b), 31, this.f43195c), 31, this.f43196d), 31, this.f43197e), 31, this.f43198f), 31, this.f43199g), 31, this.f43200h), 31, this.f43201i), 31, this.f43202j), 31, this.f43203k);
    }
}
