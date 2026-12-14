package q1;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f54251a;

    public static final float a(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f54251a == ((l) obj).f54251a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54251a);
    }

    public final String toString() {
        long j10 = this.f54251a;
        if (j10 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) i.b(b(j10))) + " x " + ((Object) i.b(a(j10)));
    }
}
