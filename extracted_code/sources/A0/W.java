package A0;

/* loaded from: classes3.dex */
public final class W {

    /* renamed from: b, reason: collision with root package name */
    public static final long f283b = M.h(0.5f, 0.5f);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f284c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f285a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final float c(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static String d(long j10) {
        return "TransformOrigin(packedValue=" + j10 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof W) {
            return this.f285a == ((W) obj).f285a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f285a);
    }

    public final String toString() {
        return d(this.f285a);
    }
}
