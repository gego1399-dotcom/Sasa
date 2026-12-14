package e0;

import A0.C0076u;

/* renamed from: e0.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3114i0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f43616a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43617b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43618c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43619d;

    /* renamed from: e, reason: collision with root package name */
    public final long f43620e;

    /* renamed from: f, reason: collision with root package name */
    public final long f43621f;

    public C3114i0(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f43616a = j10;
        this.f43617b = j11;
        this.f43618c = j12;
        this.f43619d = j13;
        this.f43620e = j14;
        this.f43621f = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3114i0)) {
            return false;
        }
        C3114i0 c3114i0 = (C3114i0) obj;
        return C0076u.c(this.f43616a, c3114i0.f43616a) && C0076u.c(this.f43617b, c3114i0.f43617b) && C0076u.c(this.f43618c, c3114i0.f43618c) && C0076u.c(this.f43619d, c3114i0.f43619d) && C0076u.c(this.f43620e, c3114i0.f43620e) && C0076u.c(this.f43621f, c3114i0.f43621f);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43621f) + A.B.f(A.B.f(A.B.f(A.B.f(Long.hashCode(this.f43616a) * 31, 31, this.f43617b), 31, this.f43618c), 31, this.f43619d), 31, this.f43620e);
    }
}
