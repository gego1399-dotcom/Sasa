package o1;

/* renamed from: o1.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4471h {

    /* renamed from: a, reason: collision with root package name */
    public final int f53331a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4471h) {
            return this.f53331a == ((C4471h) obj).f53331a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53331a);
    }

    public final String toString() {
        int i10 = this.f53331a;
        return i10 == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i10 == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i10 == 17 ? "LineHeightStyle.Trim.Both" : i10 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
