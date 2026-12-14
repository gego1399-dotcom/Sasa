package q1;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: b, reason: collision with root package name */
    public static final x[] f54263b = {new x(0), new x(4294967296L), new x(8589934592L)};

    /* renamed from: c, reason: collision with root package name */
    public static final long f54264c = w.l(Float.NaN, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f54265a;

    public /* synthetic */ v(long j10) {
        this.f54265a = j10;
    }

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static final long b(long j10) {
        return f54263b[(int) ((j10 & 1095216660480L) >>> 32)].f54266a;
    }

    public static final float c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static String d(long j10) {
        long b7 = b(j10);
        if (x.a(b7, 0L)) {
            return "Unspecified";
        }
        if (x.a(b7, 4294967296L)) {
            return c(j10) + ".sp";
        }
        if (!x.a(b7, 8589934592L)) {
            return "Invalid";
        }
        return c(j10) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f54265a == ((v) obj).f54265a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54265a);
    }

    public final String toString() {
        return d(this.f54265a);
    }
}
