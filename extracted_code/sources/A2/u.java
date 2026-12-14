package A2;

import P4.y;
import com.adjust.sdk.Constants;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f597a;

    /* renamed from: b, reason: collision with root package name */
    public final int f598b;

    /* renamed from: c, reason: collision with root package name */
    public final float f599c;

    /* renamed from: d, reason: collision with root package name */
    public final float f600d;

    /* renamed from: e, reason: collision with root package name */
    public final float f601e;

    /* renamed from: f, reason: collision with root package name */
    public final int f602f;

    /* renamed from: g, reason: collision with root package name */
    public final int f603g;

    /* renamed from: h, reason: collision with root package name */
    public final int f604h;

    /* renamed from: i, reason: collision with root package name */
    public final s f605i;

    /* renamed from: j, reason: collision with root package name */
    public int f606j;

    /* renamed from: k, reason: collision with root package name */
    public int f607k;

    /* renamed from: l, reason: collision with root package name */
    public int f608l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f609o;

    /* renamed from: p, reason: collision with root package name */
    public int f610p;

    /* renamed from: q, reason: collision with root package name */
    public double f611q;

    public u(int i10, int i11, float f6, float f10, int i12, boolean z5) {
        this.f597a = i10;
        this.f598b = i11;
        this.f599c = f6;
        this.f600d = f10;
        this.f601e = i10 / i12;
        this.f602f = i10 / Constants.MINIMAL_ERROR_STATUS_CODE;
        int i13 = i10 / 65;
        this.f603g = i13;
        this.f604h = i13 * 2;
        this.f605i = z5 ? new r(this) : new t(this);
    }

    public final void a(int i10, int i11) {
        s sVar = this.f605i;
        sVar.f(i11);
        Object m = sVar.m();
        int i12 = this.f598b;
        System.arraycopy(m, i10 * i12, sVar.n(), this.f607k * i12, i12 * i11);
        this.f607k += i11;
    }

    public final int b() {
        y.x(this.f607k >= 0);
        return this.f605i.q() * this.f607k * this.f598b;
    }

    public final int c() {
        return this.f605i.q() * this.f606j * this.f598b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        float f6;
        int i10;
        double d7;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j10;
        long j11;
        int i18 = this.f607k;
        float f10 = this.f599c;
        float f11 = this.f600d;
        double d8 = f10 / f11;
        float f12 = this.f601e * f11;
        int i19 = this.f597a;
        int i20 = 1;
        s sVar = this.f605i;
        int i21 = this.f598b;
        if (d8 > 1.0000100135803223d || d8 < 0.9999899864196777d) {
            int i22 = this.f606j;
            int i23 = this.f604h;
            if (i22 >= i23) {
                int i24 = 0;
                while (true) {
                    int i25 = this.f609o;
                    if (i25 > 0) {
                        int min = Math.min(i23, i25);
                        a(i24, min);
                        this.f609o -= min;
                        i24 += min;
                        f6 = f12;
                        d7 = d8;
                        i13 = i20;
                        i11 = i23;
                    } else {
                        int i26 = i19 > 4000 ? i19 / 4000 : i20;
                        int i27 = this.f603g;
                        int i28 = this.f602f;
                        if (i21 == i20 && i26 == i20) {
                            i10 = sVar.e(i24, i28, i27);
                            f6 = f12;
                        } else {
                            sVar.d(i24, i26);
                            f6 = f12;
                            int j12 = sVar.j(i28 / i26, i27 / i26);
                            if (i26 != i20) {
                                int i29 = j12 * i26;
                                int i30 = i26 * 4;
                                int i31 = i29 - i30;
                                int i32 = i29 + i30;
                                if (i31 >= i28) {
                                    i28 = i31;
                                }
                                if (i32 <= i27) {
                                    i27 = i32;
                                }
                                if (i21 == i20) {
                                    i10 = sVar.e(i24, i28, i27);
                                } else {
                                    sVar.d(i24, i20);
                                    i10 = sVar.j(i28, i27);
                                }
                            } else {
                                i10 = j12;
                            }
                        }
                        int i33 = sVar.g() ? this.f610p : i10;
                        sVar.l();
                        this.f610p = i10;
                        if (d8 > 1.0d) {
                            if (d8 >= 2.0d) {
                                i14 = i20;
                                double d10 = (i33 / (d8 - 1.0d)) + this.f611q;
                                i15 = (int) Math.round(d10);
                                d7 = d8;
                                this.f611q = d10 - i15;
                                sVar = sVar;
                            } else {
                                d7 = d8;
                                i14 = i20;
                                double d11 = (((2.0d - d7) * i33) / (d7 - 1.0d)) + this.f611q;
                                int round = (int) Math.round(d11);
                                this.f609o = round;
                                this.f611q = d11 - round;
                                i15 = i33;
                            }
                            sVar.f(i15);
                            int i34 = i23;
                            int i35 = i15;
                            sVar.h(i35, this.f598b, this.f607k, i24, i24 + i33);
                            this.f607k += i35;
                            i24 = i33 + i35 + i24;
                            i11 = i34;
                            i13 = i14;
                        } else {
                            d7 = d8;
                            int i36 = i20;
                            int i37 = i23;
                            if (d7 < 0.5d) {
                                i11 = i37;
                                double d12 = ((i33 * d7) / (1.0d - d7)) + this.f611q;
                                int round2 = (int) Math.round(d12);
                                this.f611q = d12 - round2;
                                i12 = round2;
                            } else {
                                i11 = i37;
                                double d13 = ((((d7 * 2.0d) - 1.0d) * i33) / (1.0d - d7)) + this.f611q;
                                int round3 = (int) Math.round(d13);
                                this.f609o = round3;
                                this.f611q = d13 - round3;
                                i12 = i33;
                            }
                            int i38 = i33 + i12;
                            sVar.f(i38);
                            i13 = i36;
                            System.arraycopy(sVar.m(), i24 * i21, sVar.n(), this.f607k * i21, i33 * i21);
                            int i39 = i24;
                            sVar.h(i12, this.f598b, this.f607k + i33, i33 + i24, i39);
                            this.f607k += i38;
                            i24 = i39 + i12;
                        }
                    }
                    if (i24 + i11 > i22) {
                        break;
                    }
                    i23 = i11;
                    f12 = f6;
                    i20 = i13;
                    d8 = d7;
                }
                int i40 = this.f606j - i24;
                System.arraycopy(sVar.m(), i24 * i21, sVar.m(), 0, i40 * i21);
                this.f606j = i40;
                if (f6 != 1.0f || this.f607k == i18) {
                }
                long j13 = (long) (i19 / f6);
                long j14 = i19;
                while (j13 != 0 && j14 != 0 && j13 % 2 == 0 && j14 % 2 == 0) {
                    j13 /= 2;
                    j14 /= 2;
                }
                int i41 = this.f607k - i18;
                sVar.p(i41);
                System.arraycopy(sVar.n(), i18 * i21, sVar.o(), this.f608l * i21, i41 * i21);
                this.f607k = i18;
                this.f608l += i41;
                int i42 = 0;
                while (true) {
                    i16 = this.f608l - 1;
                    if (i42 >= i16) {
                        break;
                    }
                    while (true) {
                        i17 = this.m + 1;
                        j10 = i17;
                        long j15 = j10 * j13;
                        j11 = this.n;
                        if (j15 <= j11 * j14) {
                            break;
                        }
                        int i43 = i13;
                        sVar.f(i43);
                        sVar.k(i42, j14, j13);
                        this.n += i43;
                        this.f607k += i43;
                    }
                    int i44 = i13;
                    this.m = i17;
                    if (j10 == j14) {
                        this.m = 0;
                        y.x(j11 == j13 ? i44 : 0);
                        this.n = 0;
                    }
                    i42++;
                    i13 = i44;
                }
                if (i16 == 0) {
                    return;
                }
                System.arraycopy(sVar.o(), i16 * i21, sVar.o(), 0, (this.f608l - i16) * i21);
                this.f608l -= i16;
                return;
            }
        } else {
            a(0, this.f606j);
            this.f606j = 0;
        }
        f6 = f12;
        i13 = 1;
        if (f6 != 1.0f) {
        }
    }
}
