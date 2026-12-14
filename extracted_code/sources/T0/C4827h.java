package t0;

import A.AbstractC0032a;

/* renamed from: t0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4827h implements InterfaceC4823d {

    /* renamed from: a, reason: collision with root package name */
    public final float f54987a;

    public C4827h(float f6) {
        this.f54987a = f6;
    }

    @Override // t0.InterfaceC4823d
    public final int a(int i10, int i11, q1.t tVar) {
        float f6 = (i11 - i10) / 2.0f;
        q1.t tVar2 = q1.t.f54259a;
        float f10 = this.f54987a;
        if (tVar != tVar2) {
            f10 *= -1;
        }
        return Math.round((1 + f10) * f6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4827h) && Float.compare(this.f54987a, ((C4827h) obj).f54987a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54987a);
    }

    public final String toString() {
        return AbstractC0032a.g(new StringBuilder("Horizontal(bias="), this.f54987a, ')');
    }
}
