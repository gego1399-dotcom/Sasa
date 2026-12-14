package g2;

import A.i0;

/* renamed from: g2.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3351d {

    /* renamed from: a, reason: collision with root package name */
    public double f45124a;

    /* renamed from: b, reason: collision with root package name */
    public double f45125b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f45126c;

    /* renamed from: d, reason: collision with root package name */
    public double f45127d;

    /* renamed from: e, reason: collision with root package name */
    public double f45128e;

    /* renamed from: f, reason: collision with root package name */
    public double f45129f;

    /* renamed from: g, reason: collision with root package name */
    public double f45130g;

    /* renamed from: h, reason: collision with root package name */
    public double f45131h;

    /* renamed from: i, reason: collision with root package name */
    public double f45132i;

    /* renamed from: j, reason: collision with root package name */
    public final i0 f45133j;

    public C3351d() {
        this.f45124a = Math.sqrt(1500.0d);
        this.f45125b = 0.5d;
        this.f45126c = false;
        this.f45132i = Double.MAX_VALUE;
        this.f45133j = new i0();
    }

    public final i0 a(double d7, double d8, long j10) {
        double sin;
        double cos;
        if (!this.f45126c) {
            if (this.f45132i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d10 = this.f45125b;
            if (d10 > 1.0d) {
                double d11 = this.f45124a;
                this.f45129f = (Math.sqrt((d10 * d10) - 1.0d) * d11) + ((-d10) * d11);
                double d12 = this.f45125b;
                double d13 = this.f45124a;
                this.f45130g = ((-d12) * d13) - (Math.sqrt((d12 * d12) - 1.0d) * d13);
            } else if (d10 >= 0.0d && d10 < 1.0d) {
                this.f45131h = Math.sqrt(1.0d - (d10 * d10)) * this.f45124a;
            }
            this.f45126c = true;
        }
        double d14 = j10 / 1000.0d;
        double d15 = d7 - this.f45132i;
        double d16 = this.f45125b;
        if (d16 > 1.0d) {
            double d17 = this.f45130g;
            double d18 = ((d17 * d15) - d8) / (d17 - this.f45129f);
            double d19 = d15 - d18;
            sin = (Math.pow(2.718281828459045d, this.f45129f * d14) * d18) + (Math.pow(2.718281828459045d, d17 * d14) * d19);
            double d20 = this.f45130g;
            double pow = Math.pow(2.718281828459045d, d20 * d14) * d19 * d20;
            double d21 = this.f45129f;
            cos = (Math.pow(2.718281828459045d, d21 * d14) * d18 * d21) + pow;
        } else if (d16 == 1.0d) {
            double d22 = this.f45124a;
            double d23 = (d22 * d15) + d8;
            double d24 = (d23 * d14) + d15;
            double pow2 = Math.pow(2.718281828459045d, (-d22) * d14) * d24;
            double pow3 = Math.pow(2.718281828459045d, (-this.f45124a) * d14) * d24;
            double d25 = -this.f45124a;
            cos = (Math.pow(2.718281828459045d, d25 * d14) * d23) + (pow3 * d25);
            sin = pow2;
        } else {
            double d26 = 1.0d / this.f45131h;
            double d27 = this.f45124a;
            double d28 = ((d16 * d27 * d15) + d8) * d26;
            sin = ((Math.sin(this.f45131h * d14) * d28) + (Math.cos(this.f45131h * d14) * d15)) * Math.pow(2.718281828459045d, (-d16) * d27 * d14);
            double d29 = this.f45124a;
            double d30 = this.f45125b;
            double d31 = (-d29) * sin * d30;
            double pow4 = Math.pow(2.718281828459045d, (-d30) * d29 * d14);
            double d32 = this.f45131h;
            double sin2 = Math.sin(d32 * d14) * (-d32) * d15;
            double d33 = this.f45131h;
            cos = (((Math.cos(d33 * d14) * d28 * d33) + sin2) * pow4) + d31;
        }
        float f6 = (float) (sin + this.f45132i);
        i0 i0Var = this.f45133j;
        i0Var.f141a = f6;
        i0Var.f142b = (float) cos;
        return i0Var;
    }

    public C3351d(float f6) {
        this.f45124a = Math.sqrt(1500.0d);
        this.f45125b = 0.5d;
        this.f45126c = false;
        this.f45133j = new i0();
        this.f45132i = f6;
    }
}
