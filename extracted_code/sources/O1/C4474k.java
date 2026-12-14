package o1;

/* renamed from: o1.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4474k {

    /* renamed from: a, reason: collision with root package name */
    public final int f53338a;

    public static String a(int i10) {
        return i10 == 1 ? "Left" : i10 == 2 ? "Right" : i10 == 3 ? "Center" : i10 == 4 ? "Justify" : i10 == 5 ? "Start" : i10 == 6 ? "End" : i10 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4474k) {
            return this.f53338a == ((C4474k) obj).f53338a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53338a);
    }

    public final String toString() {
        return a(this.f53338a);
    }
}
