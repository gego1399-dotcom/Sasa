package i1;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f46618a;

    public static String a(int i10) {
        return i10 == -1 ? "Unspecified" : i10 == 0 ? "None" : i10 == 1 ? "Characters" : i10 == 2 ? "Words" : i10 == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f46618a == ((l) obj).f46618a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46618a);
    }

    public final String toString() {
        return a(this.f46618a);
    }
}
