package B;

/* renamed from: B.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0147l0 {

    /* renamed from: a, reason: collision with root package name */
    public float f1228a;

    /* renamed from: b, reason: collision with root package name */
    public double f1229b;

    /* renamed from: c, reason: collision with root package name */
    public float f1230c;

    public final long a(float f6, float f10, long j10) {
        double sin;
        double cos;
        double exp;
        double exp2;
        float f11 = f6 - this.f1228a;
        double d7 = j10 / 1000.0d;
        float f12 = this.f1230c;
        double d8 = f12 * f12;
        double d10 = this.f1229b;
        double d11 = (-f12) * d10;
        if (f12 > 1.0f) {
            double sqrt = Math.sqrt(d8 - 1) * d10;
            double d12 = d11 + sqrt;
            double d13 = d11 - sqrt;
            double d14 = f11;
            double d15 = ((d13 * d14) - f10) / (d13 - d12);
            double d16 = d14 - d15;
            double d17 = d13 * d7;
            double d18 = d7 * d12;
            sin = (Math.exp(d18) * d15) + (Math.exp(d17) * d16);
            exp = Math.exp(d17) * d16 * d13;
            exp2 = Math.exp(d18) * d15 * d12;
        } else {
            if (f12 != 1.0f) {
                double d19 = 1;
                double sqrt2 = Math.sqrt(d19 - d8) * d10;
                double d20 = f11;
                double d21 = (((-d11) * d20) + f10) * (d19 / sqrt2);
                double d22 = sqrt2 * d7;
                double d23 = d7 * d11;
                sin = ((Math.sin(d22) * d21) + (Math.cos(d22) * d20)) * Math.exp(d23);
                cos = (((Math.cos(d22) * sqrt2 * d21) + (Math.sin(d22) * (-sqrt2) * d20)) * Math.exp(d23)) + (d11 * sin);
                float f13 = (float) cos;
                return (Float.floatToRawIntBits(f13) & 4294967295L) | (Float.floatToRawIntBits((float) (sin + this.f1228a)) << 32);
            }
            double d24 = f11;
            double d25 = (d10 * d24) + f10;
            double d26 = (-d10) * d7;
            double d27 = (d7 * d25) + d24;
            sin = Math.exp(d26) * d27;
            exp = Math.exp(d26) * d27 * (-this.f1229b);
            exp2 = Math.exp(d26) * d25;
        }
        cos = exp2 + exp;
        float f132 = (float) cos;
        return (Float.floatToRawIntBits(f132) & 4294967295L) | (Float.floatToRawIntBits((float) (sin + this.f1228a)) << 32);
    }
}
