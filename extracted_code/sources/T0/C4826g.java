package t0;

/* renamed from: t0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4826g implements InterfaceC4824e {

    /* renamed from: a, reason: collision with root package name */
    public final float f54986a;

    public C4826g(float f6) {
        this.f54986a = f6;
    }

    @Override // t0.InterfaceC4824e
    public final long a(long j10, long j11, q1.t tVar) {
        long j12 = ((((int) (j11 >> 32)) - ((int) (j10 >> 32))) << 32) | ((((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) & 4294967295L);
        float f6 = 1;
        float f10 = (this.f54986a + f6) * (((int) (j12 >> 32)) / 2.0f);
        float f11 = (f6 - 1.0f) * (((int) (j12 & 4294967295L)) / 2.0f);
        return (Math.round(f11) & 4294967295L) | (Math.round(f10) << 32);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4826g) && Float.compare(this.f54986a, ((C4826g) obj).f54986a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f54986a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f54986a + ", verticalBias=-1.0)";
    }
}
