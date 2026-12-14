package t0;

import A.AbstractC0032a;

/* renamed from: t0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4825f implements InterfaceC4823d {

    /* renamed from: a, reason: collision with root package name */
    public final float f54985a;

    public C4825f(float f6) {
        this.f54985a = f6;
    }

    @Override // t0.InterfaceC4823d
    public final int a(int i10, int i11, q1.t tVar) {
        return Math.round((1 + this.f54985a) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4825f) && Float.compare(this.f54985a, ((C4825f) obj).f54985a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54985a);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("Horizontal(bias="), this.f54985a, ')');
    }
}
