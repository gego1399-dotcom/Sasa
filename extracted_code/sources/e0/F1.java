package e0;

import A0.C0076u;

/* loaded from: classes3.dex */
public final class F1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f43217a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43218b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43219c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43220d;

    /* renamed from: e, reason: collision with root package name */
    public final long f43221e;

    public F1(long j10, long j11, long j12, long j13, long j14) {
        this.f43217a = j10;
        this.f43218b = j11;
        this.f43219c = j12;
        this.f43220d = j13;
        this.f43221e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof F1)) {
            return false;
        }
        F1 f12 = (F1) obj;
        return C0076u.c(this.f43217a, f12.f43217a) && C0076u.c(this.f43218b, f12.f43218b) && C0076u.c(this.f43219c, f12.f43219c) && C0076u.c(this.f43220d, f12.f43220d) && C0076u.c(this.f43221e, f12.f43221e);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43221e) + A.B.f(A.B.f(A.B.f(Long.hashCode(this.f43217a) * 31, 31, this.f43218b), 31, this.f43219c), 31, this.f43220d);
    }
}
