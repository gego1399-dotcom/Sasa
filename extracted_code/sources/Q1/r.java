package q1;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f54258a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f54258a == ((r) obj).f54258a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54258a);
    }

    public final String toString() {
        return b(this.f54258a);
    }
}
