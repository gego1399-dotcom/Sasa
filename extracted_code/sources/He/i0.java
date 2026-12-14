package He;

import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes.dex */
public final class i0 {
    public static final h0 Companion = new h0();

    /* renamed from: a, reason: collision with root package name */
    public final long f6467a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6468b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6469c;

    public /* synthetic */ i0(int i10, long j10, long j11, long j12) {
        if (1 != (i10 & 1)) {
            AbstractC5155i0.j(i10, 1, g0.f6444a.getDescriptor());
            throw null;
        }
        this.f6467a = j10;
        this.f6468b = (i10 & 2) == 0 ? 1000 * j10 : j11;
        if ((i10 & 4) == 0) {
            this.f6469c = j10 / 1000;
        } else {
            this.f6469c = j12;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i0) && this.f6467a == ((i0) obj).f6467a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6467a);
    }

    public final String toString() {
        return Rh.C.r(new StringBuilder("Time(ms="), this.f6467a, ')');
    }

    public i0(long j10) {
        this.f6467a = j10;
        long j11 = 1000;
        this.f6468b = j10 * j11;
        this.f6469c = j10 / j11;
    }
}
