package e0;

import A0.C0076u;

/* renamed from: e0.b1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3094b1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f43533a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43534b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43535c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43536d;

    public C3094b1(long j10, long j11, long j12, long j13) {
        this.f43533a = j10;
        this.f43534b = j11;
        this.f43535c = j12;
        this.f43536d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3094b1)) {
            return false;
        }
        C3094b1 c3094b1 = (C3094b1) obj;
        return C0076u.c(this.f43533a, c3094b1.f43533a) && C0076u.c(this.f43534b, c3094b1.f43534b) && C0076u.c(this.f43535c, c3094b1.f43535c) && C0076u.c(this.f43536d, c3094b1.f43536d);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43536d) + A.B.f(A.B.f(Long.hashCode(this.f43533a) * 31, 31, this.f43534b), 31, this.f43535c);
    }
}
