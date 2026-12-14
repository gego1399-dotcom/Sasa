package e0;

import A0.C0076u;

/* renamed from: e0.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3096c0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f43539a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43540b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43541c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43542d;

    public C3096c0(long j10, long j11, long j12, long j13) {
        this.f43539a = j10;
        this.f43540b = j11;
        this.f43541c = j12;
        this.f43542d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3096c0)) {
            return false;
        }
        C3096c0 c3096c0 = (C3096c0) obj;
        return C0076u.c(this.f43539a, c3096c0.f43539a) && C0076u.c(this.f43540b, c3096c0.f43540b) && C0076u.c(this.f43541c, c3096c0.f43541c) && C0076u.c(this.f43542d, c3096c0.f43542d);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43542d) + A.B.f(A.B.f(Long.hashCode(this.f43539a) * 31, 31, this.f43540b), 31, this.f43541c);
    }
}
