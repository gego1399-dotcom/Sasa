package q1;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final long f54266a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        return a(j10, 0L) ? "Unspecified" : a(j10, 4294967296L) ? "Sp" : a(j10, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f54266a == ((x) obj).f54266a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54266a);
    }

    public final String toString() {
        return b(this.f54266a);
    }
}
