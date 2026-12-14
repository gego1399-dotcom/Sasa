package o1;

/* renamed from: o1.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4467d {

    /* renamed from: a, reason: collision with root package name */
    public final int f53323a;

    public static String a(int i10) {
        return i10 == 1 ? "Hyphens.None" : i10 == 2 ? "Hyphens.Auto" : i10 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4467d) {
            return this.f53323a == ((C4467d) obj).f53323a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53323a);
    }

    public final String toString() {
        return a(this.f53323a);
    }
}
