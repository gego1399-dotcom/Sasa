package y0;

/* renamed from: y0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5286d {

    /* renamed from: a, reason: collision with root package name */
    public final int f57983a;

    public static String a(int i10) {
        return i10 == 1 ? "Next" : i10 == 2 ? "Previous" : i10 == 3 ? "Left" : i10 == 4 ? "Right" : i10 == 5 ? "Up" : i10 == 6 ? "Down" : i10 == 7 ? "Enter" : i10 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5286d) {
            return this.f57983a == ((C5286d) obj).f57983a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57983a);
    }

    public final String toString() {
        return a(this.f57983a);
    }
}
