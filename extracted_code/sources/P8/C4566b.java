package p8;

import A.B;
import A0.C0076u;
import j0.f;

/* renamed from: p8.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4566b {

    /* renamed from: a, reason: collision with root package name */
    public final long f53860a;

    /* renamed from: b, reason: collision with root package name */
    public final long f53861b;

    /* renamed from: c, reason: collision with root package name */
    public final long f53862c;

    /* renamed from: d, reason: collision with root package name */
    public final long f53863d;

    /* renamed from: e, reason: collision with root package name */
    public final long f53864e;

    public C4566b(long j10, long j11, long j12, long j13, long j14) {
        this.f53860a = j10;
        this.f53861b = j11;
        this.f53862c = j12;
        this.f53863d = j13;
        this.f53864e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4566b)) {
            return false;
        }
        C4566b c4566b = (C4566b) obj;
        return C0076u.c(this.f53860a, c4566b.f53860a) && C0076u.c(this.f53861b, c4566b.f53861b) && C0076u.c(this.f53862c, c4566b.f53862c) && C0076u.c(this.f53863d, c4566b.f53863d) && C0076u.c(this.f53864e, c4566b.f53864e);
    }

    public final int hashCode() {
        int i10 = C0076u.f327i;
        return Long.hashCode(this.f53864e) + B.f(B.f(B.f(Long.hashCode(this.f53860a) * 31, 31, this.f53861b), 31, this.f53862c), 31, this.f53863d);
    }

    public final String toString() {
        String i10 = C0076u.i(this.f53860a);
        String i11 = C0076u.i(this.f53861b);
        String i12 = C0076u.i(this.f53862c);
        String i13 = C0076u.i(this.f53863d);
        String i14 = C0076u.i(this.f53864e);
        StringBuilder p10 = f.p("ComponentColors(border=", i10, ", primary=", i11, ", action=");
        B.z(p10, i12, ", background=", i13, ", success=");
        return B.q(p10, i14, ")");
    }
}
