package t0;

import A.AbstractC0032a;

/* renamed from: t0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4828i {

    /* renamed from: a, reason: collision with root package name */
    public final float f54988a;

    public C4828i(float f6) {
        this.f54988a = f6;
    }

    public final int a(int i10, int i11) {
        return Math.round((1 + this.f54988a) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4828i) && Float.compare(this.f54988a, ((C4828i) obj).f54988a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54988a);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("Vertical(bias="), this.f54988a, ')');
    }
}
