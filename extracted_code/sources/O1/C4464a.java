package o1;

/* renamed from: o1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4464a {

    /* renamed from: a, reason: collision with root package name */
    public final float f53319a;

    public final boolean equals(Object obj) {
        if (obj instanceof C4464a) {
            return Float.compare(this.f53319a, ((C4464a) obj).f53319a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53319a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f53319a + ')';
    }
}
