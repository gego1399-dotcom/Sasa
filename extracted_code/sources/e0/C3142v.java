package e0;

import A0.C0076u;

/* renamed from: e0.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3142v {

    /* renamed from: a, reason: collision with root package name */
    public final long f43768a;

    /* renamed from: b, reason: collision with root package name */
    public final long f43769b;

    /* renamed from: c, reason: collision with root package name */
    public final long f43770c;

    /* renamed from: d, reason: collision with root package name */
    public final long f43771d;

    public C3142v(long j10, long j11, long j12, long j13) {
        this.f43768a = j10;
        this.f43769b = j11;
        this.f43770c = j12;
        this.f43771d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3142v)) {
            return false;
        }
        C3142v c3142v = (C3142v) obj;
        return C0076u.c(this.f43768a, c3142v.f43768a) && C0076u.c(this.f43769b, c3142v.f43769b) && C0076u.c(this.f43770c, c3142v.f43770c) && C0076u.c(this.f43771d, c3142v.f43771d);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f43771d) + A.B.f(A.B.f(Long.hashCode(this.f43768a) * 31, 31, this.f43769b), 31, this.f43770c);
    }
}
