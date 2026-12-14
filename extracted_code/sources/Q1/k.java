package q1;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final long f54250a;

    public static String a(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) i.b(Float.intBitsToFloat((int) (j10 >> 32)))) + ", " + ((Object) i.b(Float.intBitsToFloat((int) (j10 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f54250a == ((k) obj).f54250a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54250a);
    }

    public final String toString() {
        return a(this.f54250a);
    }
}
