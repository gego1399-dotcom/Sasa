package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class C implements B {

    /* renamed from: a, reason: collision with root package name */
    public final float f968a;

    /* renamed from: b, reason: collision with root package name */
    public final C0147l0 f969b;

    public C(float f6, float f10, float f11) {
        this.f968a = f11;
        C0147l0 c0147l0 = new C0147l0();
        c0147l0.f1228a = 1.0f;
        c0147l0.f1229b = Math.sqrt(50.0d);
        c0147l0.f1230c = 1.0f;
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            X.a("Damping ratio must be non-negative");
        }
        c0147l0.f1230c = f6;
        double d7 = c0147l0.f1229b;
        if (((float) (d7 * d7)) <= BitmapDescriptorFactory.HUE_RED) {
            X.a("Spring stiffness constant must be positive.");
        }
        c0147l0.f1229b = Math.sqrt(f10);
        this.f969b = c0147l0;
    }

    @Override // B.B
    public final float b(float f6, float f10, float f11) {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // B.B
    public final float c(long j10, float f6, float f10, float f11) {
        C0147l0 c0147l0 = this.f969b;
        c0147l0.f1228a = f10;
        return Float.intBitsToFloat((int) (c0147l0.a(f6, f11, j10 / 1000000) >> 32));
    }

    @Override // B.B
    public final float d(long j10, float f6, float f10, float f11) {
        C0147l0 c0147l0 = this.f969b;
        c0147l0.f1228a = f10;
        return Float.intBitsToFloat((int) (c0147l0.a(f6, f11, j10 / 1000000) & 4294967295L));
    }

    @Override // B.B
    public final long e(float f6, float f10, float f11) {
        double d7;
        int i10;
        long j10;
        C0147l0 c0147l0 = this.f969b;
        double d8 = c0147l0.f1229b;
        float f12 = (float) (d8 * d8);
        float f13 = c0147l0.f1230c;
        float f14 = this.f968a;
        float f15 = (f6 - f10) / f14;
        float f16 = f11 / f14;
        if (f13 == BitmapDescriptorFactory.HUE_RED) {
            j10 = 9223372036854L;
        } else {
            double d10 = f12;
            double d11 = f13;
            double d12 = f16;
            double d13 = f15;
            double d14 = 1.0f;
            double sqrt = d11 * 2.0d * Math.sqrt(d10);
            double d15 = (sqrt * sqrt) - (d10 * 4.0d);
            double sqrt2 = d15 < 0.0d ? 0.0d : Math.sqrt(d15);
            double d16 = -sqrt;
            double d17 = (d16 + sqrt2) * 0.5d;
            double sqrt3 = (d15 < 0.0d ? Math.sqrt(Math.abs(d15)) : 0.0d) * 0.5d;
            double d18 = (d16 - sqrt2) * 0.5d;
            if (d13 == 0.0d && d12 == 0.0d) {
                j10 = 0;
            } else {
                if (d13 < 0.0d) {
                    d12 = -d12;
                }
                double abs = Math.abs(d13);
                double d19 = Double.MAX_VALUE;
                if (d11 > 1.0d) {
                    double d20 = (d17 * abs) - d12;
                    double d21 = d17 - d18;
                    double d22 = d20 / d21;
                    double d23 = abs - d22;
                    d7 = Math.log(Math.abs(d14 / d23)) / d17;
                    double log = Math.log(Math.abs(d14 / d22)) / d18;
                    if ((Double.doubleToRawLongBits(d7) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        d7 = log;
                    } else if ((Double.doubleToRawLongBits(log) & Long.MAX_VALUE) < 9218868437227405312L) {
                        d7 = Math.max(d7, log);
                    }
                    double d24 = d23 * d17;
                    double log2 = Math.log(d24 / ((-d22) * d18)) / (d18 - d17);
                    if (Double.isNaN(log2) || log2 <= 0.0d) {
                        d14 = -d14;
                    } else {
                        if (log2 > 0.0d) {
                            if ((-((Math.exp(log2 * d18) * d22) + (Math.exp(d17 * log2) * d23))) < d14) {
                                d14 = -d14;
                                d7 = (d22 <= 0.0d || d23 >= 0.0d) ? d7 : 0.0d;
                            }
                        }
                        d7 = Math.log((-((d22 * d18) * d18)) / (d24 * d17)) / d21;
                    }
                    double d25 = d22 * d18;
                    if (Math.abs((Math.exp(d18 * d7) * d25) + (Math.exp(d17 * d7) * d24)) >= 1.0E-4d) {
                        int i11 = 0;
                        while (d19 > 0.001d && i11 < 100) {
                            i11++;
                            double d26 = d17 * d7;
                            double d27 = d18 * d7;
                            double exp = d7 - ((((Math.exp(d27) * d22) + (Math.exp(d26) * d23)) + d14) / ((Math.exp(d27) * d25) + (Math.exp(d26) * d24)));
                            d19 = Math.abs(d7 - exp);
                            d7 = exp;
                        }
                    }
                } else if (d11 < 1.0d) {
                    double d28 = (d12 - (d17 * abs)) / sqrt3;
                    d7 = Math.log(d14 / Math.sqrt((d28 * d28) + (abs * abs))) / d17;
                } else {
                    double d29 = d17 * abs;
                    double d30 = d12 - d29;
                    double log3 = Math.log(Math.abs(d14 / abs)) / d17;
                    double log4 = Math.log(Math.abs(d14 / d30));
                    double d31 = log4;
                    for (int i12 = 0; i12 < 6; i12++) {
                        d31 = log4 - Math.log(Math.abs(d31 / d17));
                    }
                    double d32 = d31 / d17;
                    if ((Double.doubleToRawLongBits(log3) & Long.MAX_VALUE) >= 9218868437227405312L) {
                        log3 = d32;
                    } else if ((Double.doubleToRawLongBits(d32) & Long.MAX_VALUE) < 9218868437227405312L) {
                        log3 = Math.max(log3, d32);
                    }
                    double d33 = (-(d29 + d30)) / (d17 * d30);
                    double d34 = d17 * d33;
                    double exp2 = (Math.exp(d34) * d30 * d33) + (Math.exp(d34) * abs);
                    if (!Double.isNaN(d33) && d33 > 0.0d) {
                        if (d33 <= 0.0d || (-exp2) >= d14) {
                            log3 = (-(2.0d / d17)) - (abs / d30);
                            d7 = log3;
                            i10 = 0;
                            while (d19 > 0.001d && i10 < 100) {
                                i10++;
                                double d35 = d17 * d7;
                                double exp3 = d7 - (((Math.exp(d35) * ((d30 * d7) + abs)) + d14) / (Math.exp(d35) * (((1 + d35) * d30) + d29)));
                                d19 = Math.abs(d7 - exp3);
                                d7 = exp3;
                            }
                        } else if (d30 < 0.0d && abs > 0.0d) {
                            log3 = 0.0d;
                        }
                    }
                    d14 = -d14;
                    d7 = log3;
                    i10 = 0;
                    while (d19 > 0.001d) {
                        i10++;
                        double d352 = d17 * d7;
                        double exp32 = d7 - (((Math.exp(d352) * ((d30 * d7) + abs)) + d14) / (Math.exp(d352) * (((1 + d352) * d30) + d29)));
                        d19 = Math.abs(d7 - exp32);
                        d7 = exp32;
                    }
                }
                j10 = (long) (d7 * 1000.0d);
            }
        }
        return j10 * 1000000;
    }
}
