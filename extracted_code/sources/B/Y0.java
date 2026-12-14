package B;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Y0 implements T0 {

    /* renamed from: a, reason: collision with root package name */
    public final y.y f1090a;

    /* renamed from: b, reason: collision with root package name */
    public final y.z f1091b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1092c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0171y f1093d;

    /* renamed from: e, reason: collision with root package name */
    public int[] f1094e = S0.f1070a;

    /* renamed from: f, reason: collision with root package name */
    public float[] f1095f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractC0159s f1096g;

    /* renamed from: h, reason: collision with root package name */
    public AbstractC0159s f1097h;

    /* renamed from: i, reason: collision with root package name */
    public AbstractC0159s f1098i;

    /* renamed from: j, reason: collision with root package name */
    public AbstractC0159s f1099j;

    /* renamed from: k, reason: collision with root package name */
    public float[] f1100k;

    /* renamed from: l, reason: collision with root package name */
    public float[] f1101l;
    public A.s0 m;

    public Y0(y.y yVar, y.z zVar, int i10, InterfaceC0171y interfaceC0171y) {
        this.f1090a = yVar;
        this.f1091b = zVar;
        this.f1092c = i10;
        this.f1093d = interfaceC0171y;
        float[] fArr = S0.f1071b;
        this.f1095f = fArr;
        this.f1100k = fArr;
        this.f1101l = fArr;
        this.m = S0.f1072c;
    }

    public final int c(int i10) {
        int i11;
        y.y yVar = this.f1090a;
        int i12 = yVar.f57932b;
        if (i12 <= 0) {
            pj.c.h("");
            throw null;
        }
        int i13 = i12 - 1;
        int i14 = 0;
        while (true) {
            if (i14 <= i13) {
                i11 = (i14 + i13) >>> 1;
                int i15 = yVar.f57931a[i11];
                if (i15 >= i10) {
                    if (i15 <= i10) {
                        break;
                    }
                    i13 = i11 - 1;
                } else {
                    i14 = i11 + 1;
                }
            } else {
                i11 = -(i14 + 1);
                break;
            }
        }
        return i11 < -1 ? -(i11 + 2) : i11;
    }

    public final float d(int i10, int i11, boolean z5) {
        InterfaceC0171y interfaceC0171y;
        float f6;
        y.y yVar = this.f1090a;
        if (i10 >= yVar.f57932b - 1) {
            f6 = i11;
        } else {
            int a2 = yVar.a(i10);
            int a10 = yVar.a(i10 + 1);
            if (i11 == a2) {
                f6 = a2;
            } else {
                int i12 = a10 - a2;
                X0 x02 = (X0) this.f1091b.b(a2);
                if (x02 == null || (interfaceC0171y = x02.f1087b) == null) {
                    interfaceC0171y = this.f1093d;
                }
                float f10 = i12;
                float a11 = interfaceC0171y.a((i11 - a2) / f10);
                if (z5) {
                    return a11;
                }
                f6 = (f10 * a11) + a2;
            }
        }
        return f6 / 1000;
    }

    public final void e(AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        float[] fArr;
        boolean z5 = this.m != S0.f1072c;
        AbstractC0159s abstractC0159s4 = this.f1096g;
        y.z zVar = this.f1091b;
        y.y yVar = this.f1090a;
        if (abstractC0159s4 == null) {
            this.f1096g = abstractC0159s.c();
            this.f1097h = abstractC0159s3.c();
            int i10 = yVar.f57932b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = yVar.a(i11) / 1000;
            }
            this.f1095f = fArr2;
            int i12 = yVar.f57932b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr[i13] = 0;
            }
            this.f1094e = iArr;
        }
        if (z5) {
            if (this.m != S0.f1072c && Intrinsics.areEqual(this.f1098i, abstractC0159s) && Intrinsics.areEqual(this.f1099j, abstractC0159s2)) {
                return;
            }
            this.f1098i = abstractC0159s;
            this.f1099j = abstractC0159s2;
            int b7 = abstractC0159s.b() + (abstractC0159s.b() % 2);
            this.f1100k = new float[b7];
            this.f1101l = new float[b7];
            int i14 = yVar.f57932b;
            float[][] fArr3 = new float[i14][];
            for (int i15 = 0; i15 < i14; i15++) {
                int a2 = yVar.a(i15);
                X0 x02 = (X0) zVar.b(a2);
                if (a2 == 0 && x02 == null) {
                    fArr = new float[b7];
                    for (int i16 = 0; i16 < b7; i16++) {
                        fArr[i16] = abstractC0159s.a(i16);
                    }
                } else if (a2 == this.f1092c && x02 == null) {
                    fArr = new float[b7];
                    for (int i17 = 0; i17 < b7; i17++) {
                        fArr[i17] = abstractC0159s2.a(i17);
                    }
                } else {
                    Intrinsics.checkNotNull(x02);
                    AbstractC0159s abstractC0159s5 = x02.f1086a;
                    float[] fArr4 = new float[b7];
                    for (int i18 = 0; i18 < b7; i18++) {
                        fArr4[i18] = abstractC0159s5.a(i18);
                    }
                    fArr = fArr4;
                }
                fArr3[i15] = fArr;
            }
            this.m = new A.s0(this.f1094e, this.f1095f, fArr3);
        }
    }

    @Override // B.T0
    public final int g() {
        return 0;
    }

    @Override // B.T0
    public final int l() {
        return this.f1092c;
    }

    @Override // B.R0
    public final AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        int[] iArr = S0.f1070a;
        int i10 = 0;
        long j11 = (j10 / 1000000) - 0;
        long j12 = this.f1092c;
        if (j11 < 0) {
            j11 = 0;
        }
        long j13 = j11 > j12 ? j12 : j11;
        if (j13 < 0) {
            return abstractC0159s3;
        }
        e(abstractC0159s, abstractC0159s2, abstractC0159s3);
        AbstractC0159s abstractC0159s4 = this.f1097h;
        Intrinsics.checkNotNull(abstractC0159s4);
        if (this.m != S0.f1072c) {
            int i11 = (int) j13;
            float d7 = d(c(i11), i11, false);
            float[] fArr = this.f1101l;
            C0161t[][] c0161tArr = (C0161t[][]) this.m.f200b;
            float f6 = c0161tArr[0][0].f1266a;
            float f10 = c0161tArr[c0161tArr.length - 1][0].f1267b;
            if (d7 < f6) {
                d7 = f6;
            }
            if (d7 <= f10) {
                f10 = d7;
            }
            int length = fArr.length;
            boolean z5 = false;
            for (C0161t[] c0161tArr2 : c0161tArr) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < length - 1) {
                    C0161t c0161t = c0161tArr2[i13];
                    if (f10 <= c0161t.f1267b) {
                        if (c0161t.f1279p) {
                            fArr[i12] = c0161t.f1280q;
                            fArr[i12 + 1] = c0161t.f1281r;
                        } else {
                            c0161t.c(f10);
                            fArr[i12] = c0161t.a();
                            fArr[i12 + 1] = c0161t.b();
                        }
                        z5 = true;
                    }
                    i12 += 2;
                    i13++;
                }
                if (z5) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i10 < length2) {
                abstractC0159s4.e(fArr[i10], i10);
                i10++;
            }
        } else {
            AbstractC0159s s6 = s((j13 - 1) * 1000000, abstractC0159s, abstractC0159s2, abstractC0159s3);
            AbstractC0159s s10 = s(j13 * 1000000, abstractC0159s, abstractC0159s2, abstractC0159s3);
            int b7 = s6.b();
            while (i10 < b7) {
                abstractC0159s4.e((s6.a(i10) - s10.a(i10)) * 1000.0f, i10);
                i10++;
            }
        }
        return abstractC0159s4;
    }

    @Override // B.R0
    public final AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        AbstractC0159s abstractC0159s4;
        AbstractC0159s abstractC0159s5;
        float f6;
        C0161t[][] c0161tArr;
        boolean z5;
        AbstractC0159s abstractC0159s6 = abstractC0159s;
        AbstractC0159s abstractC0159s7 = abstractC0159s2;
        int[] iArr = S0.f1070a;
        int i10 = 0;
        long j11 = (j10 / 1000000) - 0;
        int i11 = this.f1092c;
        long j12 = i11;
        if (j11 < 0) {
            j11 = 0;
        }
        if (j11 <= j12) {
            j12 = j11;
        }
        int i12 = (int) j12;
        y.z zVar = this.f1091b;
        X0 x02 = (X0) zVar.b(i12);
        if (x02 != null) {
            return x02.f1086a;
        }
        if (i12 >= i11) {
            return abstractC0159s7;
        }
        if (i12 <= 0) {
            return abstractC0159s6;
        }
        e(abstractC0159s6, abstractC0159s7, abstractC0159s3);
        AbstractC0159s abstractC0159s8 = this.f1096g;
        Intrinsics.checkNotNull(abstractC0159s8);
        boolean z6 = true;
        if (this.m == S0.f1072c) {
            int c2 = c(i12);
            float d7 = d(c2, i12, true);
            y.y yVar = this.f1090a;
            X0 x03 = (X0) zVar.b(yVar.a(c2));
            if (x03 != null && (abstractC0159s5 = x03.f1086a) != null) {
                abstractC0159s6 = abstractC0159s5;
            }
            X0 x04 = (X0) zVar.b(yVar.a(c2 + 1));
            if (x04 != null && (abstractC0159s4 = x04.f1086a) != null) {
                abstractC0159s7 = abstractC0159s4;
            }
            int b7 = abstractC0159s8.b();
            for (int i13 = 0; i13 < b7; i13++) {
                abstractC0159s8.e((abstractC0159s7.a(i13) * d7) + ((1 - d7) * abstractC0159s6.a(i13)), i13);
            }
            return abstractC0159s8;
        }
        float d8 = d(c(i12), i12, false);
        float[] fArr = this.f1100k;
        C0161t[][] c0161tArr2 = (C0161t[][]) this.m.f200b;
        int length = c0161tArr2.length - 1;
        float f10 = c0161tArr2[0][0].f1266a;
        float f11 = c0161tArr2[length][0].f1267b;
        int length2 = fArr.length;
        if (d8 < f10 || d8 > f11) {
            if (d8 > f11) {
                f10 = f11;
            } else {
                length = 0;
            }
            float f12 = d8 - f10;
            int i14 = 0;
            int i15 = 0;
            while (i14 < length2 - 1) {
                C0161t c0161t = c0161tArr2[length][i15];
                boolean z10 = c0161t.f1279p;
                float f13 = c0161t.f1281r;
                float f14 = c0161t.f1280q;
                if (z10) {
                    float f15 = c0161t.f1266a;
                    float f16 = c0161t.f1276k;
                    f6 = f12;
                    float f17 = c0161t.f1268c;
                    c0161tArr = c0161tArr2;
                    fArr[i14] = (f6 * f14) + AbstractC0032a.a(c0161t.f1270e, f17, (f10 - f15) * f16, f17);
                    float f18 = (f10 - f15) * f16;
                    float f19 = c0161t.f1269d;
                    fArr[i14 + 1] = (f6 * f13) + AbstractC0032a.a(c0161t.f1271f, f19, f18, f19);
                } else {
                    f6 = f12;
                    c0161tArr = c0161tArr2;
                    c0161t.c(f10);
                    fArr[i14] = (c0161t.a() * f6) + (c0161t.n * c0161t.f1273h) + f14;
                    fArr[i14 + 1] = (c0161t.b() * f6) + (c0161t.f1278o * c0161t.f1274i) + f13;
                }
                i14 += 2;
                i15++;
                f12 = f6;
                c0161tArr2 = c0161tArr;
            }
        } else {
            int length3 = c0161tArr2.length;
            int i16 = 0;
            boolean z11 = false;
            while (i16 < length3) {
                int i17 = i10;
                int i18 = i17;
                while (i17 < length2 - 1) {
                    C0161t c0161t2 = c0161tArr2[i16][i18];
                    if (d8 <= c0161t2.f1267b) {
                        if (c0161t2.f1279p) {
                            float f20 = c0161t2.f1266a;
                            float f21 = c0161t2.f1276k;
                            float f22 = c0161t2.f1268c;
                            z5 = z6;
                            fArr[i17] = AbstractC0032a.a(c0161t2.f1270e, f22, (d8 - f20) * f21, f22);
                            float f23 = c0161t2.f1269d;
                            fArr[i17 + 1] = AbstractC0032a.a(c0161t2.f1271f, f23, (d8 - f20) * f21, f23);
                        } else {
                            z5 = z6;
                            c0161t2.c(d8);
                            fArr[i17] = (c0161t2.n * c0161t2.f1273h) + c0161t2.f1280q;
                            fArr[i17 + 1] = (c0161t2.f1278o * c0161t2.f1274i) + c0161t2.f1281r;
                        }
                        z11 = z5;
                    } else {
                        z5 = z6;
                    }
                    i17 += 2;
                    i18++;
                    z6 = z5;
                }
                boolean z12 = z6;
                if (z11) {
                    break;
                }
                i16++;
                z6 = z12;
                i10 = 0;
            }
        }
        int length4 = fArr.length;
        for (int i19 = 0; i19 < length4; i19++) {
            abstractC0159s8.e(fArr[i19], i19);
        }
        return abstractC0159s8;
    }
}
