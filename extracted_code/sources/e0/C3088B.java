package e0;

import A0.C0076u;

/* renamed from: e0.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3088B {

    /* renamed from: a, reason: collision with root package name */
    public final long f43126a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43127b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43128c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43129d;

    public C3088B(long j10, long j11, long j12, long j13) {
        this.f43126a = j10;
        this.f43127b = j11;
        this.f43128c = j12;
        this.f43129d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3088B)) {
            return false;
        }
        C3088B c3088b = (C3088B) obj;
        return C0076u.c(this.f43126a, c3088b.f43126a) && C0076u.c(this.f43127b, c3088b.f43127b) && C0076u.c(this.f43128c, c3088b.f43128c) && C0076u.c(this.f43129d, c3088b.f43129d);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43129d) + A.B.f(A.B.f(Long.hashCode(this.f43126a) * 31, 31, this.f43127b), 31, this.f43128c);
    }
}
