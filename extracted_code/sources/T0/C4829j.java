package t0;

import A.AbstractC0032a;

/* renamed from: t0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4829j implements InterfaceC4824e {

    /* renamed from: a, reason: collision with root package name */
    public final float f54989a;

    /* renamed from: b, reason: collision with root package name */
    public final float f54990b;

    public C4829j(float f6, float f10) {
        this.f54989a = f6;
        this.f54990b = f10;
    }

    @Override // t0.InterfaceC4824e
    public final long a(long j10, long j11, q1.t tVar) {
        float f6 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f10 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        q1.t tVar2 = q1.t.f54259a;
        float f11 = this.f54989a;
        if (tVar != tVar2) {
            f11 *= -1;
        }
        float f12 = 1;
        float f13 = (f11 + f12) * f6;
        float f14 = (f12 + this.f54990b) * f10;
        return (Math.round(f14) & 4294967295L) | (Math.round(f13) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4829j)) {
            return false;
        }
        C4829j c4829j = (C4829j) obj;
        return Float.compare(this.f54989a, c4829j.f54989a) == 0 && Float.compare(this.f54990b, c4829j.f54990b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f54990b) + (Float.hashCode(this.f54989a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f54989a);
        sb2.append(", verticalBias=");
        return AbstractC0032a.g(sb2, this.f54990b, ')');
    }
}
