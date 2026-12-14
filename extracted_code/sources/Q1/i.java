package q1;

/* loaded from: classes3.dex */
public final class i implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final float f54249a;

    public static final boolean a(float f6, float f10) {
        return Float.compare(f6, f10) == 0;
    }

    public static String b(float f6) {
        if (Float.isNaN(f6)) {
            return "Dp.Unspecified";
        }
        return f6 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f54249a, ((i) obj).f54249a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return Float.compare(this.f54249a, ((i) obj).f54249a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54249a);
    }

    public final String toString() {
        return b(this.f54249a);
    }
}
