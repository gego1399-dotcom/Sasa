package R3;

import C2.AbstractC0209b;
import C2.P;
import java.util.Arrays;
import java.util.Collections;
import k3.AbstractC4010a;
import z2.C5387m;

/* renamed from: R3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786e implements h {

    /* renamed from: x, reason: collision with root package name */
    public static final byte[] f13501x = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13502a;

    /* renamed from: d, reason: collision with root package name */
    public final String f13505d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13506e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13507f;

    /* renamed from: g, reason: collision with root package name */
    public String f13508g;

    /* renamed from: h, reason: collision with root package name */
    public k3.F f13509h;

    /* renamed from: i, reason: collision with root package name */
    public k3.F f13510i;
    public boolean m;
    public boolean n;

    /* renamed from: q, reason: collision with root package name */
    public int f13516q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13517r;

    /* renamed from: t, reason: collision with root package name */
    public int f13519t;

    /* renamed from: v, reason: collision with root package name */
    public k3.F f13520v;

    /* renamed from: w, reason: collision with root package name */
    public long f13521w;

    /* renamed from: b, reason: collision with root package name */
    public final C2.x f13503b = new C2.x(7, new byte[7]);

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13504c = new C2.y(Arrays.copyOf(f13501x, 10));

    /* renamed from: o, reason: collision with root package name */
    public int f13514o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f13515p = -1;

    /* renamed from: s, reason: collision with root package name */
    public long f13518s = -9223372036854775807L;
    public long u = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    public int f13511j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f13512k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f13513l = 256;

    public C0786e(String str, int i10, String str2, boolean z5) {
        this.f13502a = z5;
        this.f13505d = str;
        this.f13506e = i10;
        this.f13507f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @Override // R3.h
    public final void a(C2.y yVar) {
        int i10;
        int i11;
        byte b7;
        char c2;
        ?? r42;
        int i12;
        char c4;
        int i13;
        char c10;
        int i14;
        this.f13509h.getClass();
        String str = P.f2293a;
        while (yVar.a() > 0) {
            int i15 = this.f13511j;
            char c11 = 65535;
            C2.y yVar2 = this.f13504c;
            int i16 = 3;
            C2.x xVar = this.f13503b;
            int i17 = 0;
            int i18 = 4;
            int i19 = 1;
            if (i15 == 0) {
                byte[] bArr = yVar.f2399a;
                int i20 = yVar.f2400b;
                int i21 = yVar.f2401c;
                while (true) {
                    if (i20 >= i21) {
                        yVar.M(i20);
                        break;
                    }
                    i10 = i20 + 1;
                    i11 = i16;
                    b7 = bArr[i20];
                    int i22 = b7 & 255;
                    if (this.f13513l != 512 || (((65280 | ((((byte) i22) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        c2 = c11;
                        r42 = i19;
                    } else {
                        if (this.n) {
                            break;
                        }
                        int i23 = i20 - 1;
                        yVar.M(i20);
                        byte[] bArr2 = (byte[]) xVar.f2391b;
                        if (yVar.a() >= i19) {
                            yVar.k(i17, i19, bArr2);
                            xVar.q(i18);
                            int i24 = xVar.i(i19);
                            int i25 = this.f13514o;
                            if (i25 == -1 || i24 == i25) {
                                if (this.f13515p != -1) {
                                    byte[] bArr3 = (byte[]) xVar.f2391b;
                                    if (yVar.a() < i19) {
                                        break;
                                    }
                                    yVar.k(i17, i19, bArr3);
                                    xVar.q(2);
                                    i14 = 4;
                                    if (xVar.i(4) == this.f13515p) {
                                        yVar.M(i10);
                                    }
                                } else {
                                    i14 = 4;
                                }
                                byte[] bArr4 = (byte[]) xVar.f2391b;
                                if (yVar.a() >= i14) {
                                    yVar.k(i17, i14, bArr4);
                                    xVar.q(14);
                                    int i26 = xVar.i(13);
                                    if (i26 >= 7) {
                                        byte[] bArr5 = yVar.f2399a;
                                        int i27 = yVar.f2401c;
                                        int i28 = i23 + i26;
                                        if (i28 < i27) {
                                            byte b8 = bArr5[i28];
                                            c2 = 65535;
                                            if (b8 != -1) {
                                                if (b8 == 73) {
                                                    int i29 = i28 + 1;
                                                    if (i29 != i27) {
                                                        if (bArr5[i29] == 68) {
                                                            int i30 = i28 + 2;
                                                            if (i30 != i27) {
                                                                if (bArr5[i30] == 51) {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i31 = i28 + 1;
                                                if (i31 != i27) {
                                                    byte b10 = bArr5[i31];
                                                    if ((((65280 | ((b10 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b10 & 8) >> 3) == i24) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                c2 = 65535;
                            }
                            r42 = true;
                        }
                        c2 = 65535;
                        r42 = true;
                    }
                    int i32 = this.f13513l;
                    int i33 = i22 | i32;
                    if (i33 == 329) {
                        i12 = 3;
                        c4 = 256;
                        i13 = 0;
                        c10 = 2;
                        this.f13513l = 768;
                    } else if (i33 == 511) {
                        i12 = 3;
                        c4 = 256;
                        i13 = 0;
                        c10 = 2;
                        this.f13513l = 512;
                    } else if (i33 == 836) {
                        i12 = 3;
                        c4 = 256;
                        i13 = 0;
                        c10 = 2;
                        this.f13513l = 1024;
                    } else {
                        if (i33 == 1075) {
                            this.f13511j = 2;
                            this.f13512k = 3;
                            this.f13519t = 0;
                            yVar2.M(0);
                            yVar.M(i10);
                            break;
                        }
                        c4 = 256;
                        if (i32 != 256) {
                            this.f13513l = 256;
                            i12 = 3;
                            i13 = 0;
                            c10 = 2;
                            i19 = r42;
                            c11 = c2;
                            i18 = 4;
                            i17 = i13;
                            i16 = i12;
                        } else {
                            i12 = 3;
                            i13 = 0;
                            c10 = 2;
                        }
                    }
                    i20 = i10;
                    i19 = r42;
                    c11 = c2;
                    i18 = 4;
                    i17 = i13;
                    i16 = i12;
                }
                this.f13516q = (b7 & 8) >> 3;
                this.m = (b7 & 1) == 0;
                if (this.n) {
                    this.f13511j = i11;
                    this.f13512k = 0;
                } else {
                    this.f13511j = 1;
                    this.f13512k = 0;
                }
                yVar.M(i10);
            } else if (i15 != 1) {
                if (i15 == 2) {
                    byte[] bArr6 = yVar2.f2399a;
                    int min = Math.min(yVar.a(), 10 - this.f13512k);
                    yVar.k(this.f13512k, min, bArr6);
                    int i34 = this.f13512k + min;
                    this.f13512k = i34;
                    if (i34 == 10) {
                        this.f13510i.c(10, yVar2);
                        yVar2.M(6);
                        k3.F f6 = this.f13510i;
                        int y6 = yVar2.y() + 10;
                        this.f13511j = 4;
                        this.f13512k = 10;
                        this.f13520v = f6;
                        this.f13521w = 0L;
                        this.f13519t = y6;
                    }
                } else if (i15 == 3) {
                    int i35 = this.m ? 7 : 5;
                    byte[] bArr7 = (byte[]) xVar.f2391b;
                    int min2 = Math.min(yVar.a(), i35 - this.f13512k);
                    yVar.k(this.f13512k, min2, bArr7);
                    int i36 = this.f13512k + min2;
                    this.f13512k = i36;
                    if (i36 == i35) {
                        xVar.q(0);
                        if (this.f13517r) {
                            xVar.t(10);
                        } else {
                            int i37 = xVar.i(2) + 1;
                            if (i37 != 2) {
                                AbstractC0209b.g("AdtsReader", "Detected audio object type: " + i37 + ", but assuming AAC LC.");
                                i37 = 2;
                            }
                            xVar.t(5);
                            byte[] b11 = AbstractC4010a.b(i37, this.f13515p, xVar.i(3));
                            E3.g f10 = AbstractC4010a.f(new C2.x(2, b11), false);
                            C5387m c5387m = new C5387m();
                            c5387m.f58915a = this.f13508g;
                            c5387m.f58926l = z2.E.p(this.f13507f);
                            c5387m.m = z2.E.p("audio/mp4a-latm");
                            c5387m.f58924j = (String) f10.f3801c;
                            c5387m.f58905E = f10.f3800b;
                            c5387m.f58906F = f10.f3799a;
                            c5387m.f58928p = Collections.singletonList(b11);
                            c5387m.f58918d = this.f13505d;
                            c5387m.f58920f = this.f13506e;
                            androidx.media3.common.b bVar = new androidx.media3.common.b(c5387m);
                            this.f13518s = 1024000000 / bVar.f21787G;
                            this.f13509h.b(bVar);
                            this.f13517r = true;
                        }
                        xVar.t(4);
                        int i38 = xVar.i(13);
                        int i39 = i38 - 7;
                        if (this.m) {
                            i39 = i38 - 9;
                        }
                        k3.F f11 = this.f13509h;
                        long j10 = this.f13518s;
                        this.f13511j = 4;
                        this.f13512k = 0;
                        this.f13520v = f11;
                        this.f13521w = j10;
                        this.f13519t = i39;
                    }
                } else {
                    if (i15 != 4) {
                        throw new IllegalStateException();
                    }
                    int min3 = Math.min(yVar.a(), this.f13519t - this.f13512k);
                    this.f13520v.c(min3, yVar);
                    int i40 = this.f13512k + min3;
                    this.f13512k = i40;
                    if (i40 == this.f13519t) {
                        P4.y.x(this.u != -9223372036854775807L);
                        this.f13520v.d(this.u, 1, this.f13519t, 0, null);
                        this.u += this.f13521w;
                        this.f13511j = 0;
                        this.f13512k = 0;
                        this.f13513l = 256;
                    }
                }
            } else if (yVar.a() != 0) {
                ((byte[]) xVar.f2391b)[0] = yVar.f2399a[yVar.f2400b];
                xVar.q(2);
                int i41 = xVar.i(4);
                int i42 = this.f13515p;
                if (i42 == -1 || i41 == i42) {
                    if (!this.n) {
                        this.n = true;
                        this.f13514o = this.f13516q;
                        this.f13515p = i41;
                    }
                    this.f13511j = 3;
                    this.f13512k = 0;
                } else {
                    this.n = false;
                    this.f13511j = 0;
                    this.f13512k = 0;
                    this.f13513l = 256;
                }
            }
        }
    }

    @Override // R3.h
    public final void c() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.f13511j = 0;
        this.f13512k = 0;
        this.f13513l = 256;
    }

    @Override // R3.h
    public final void d(boolean z5) {
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        this.f13508g = f6.b();
        k3.F B10 = pVar.B(f6.c(), 1);
        this.f13509h = B10;
        this.f13520v = B10;
        if (!this.f13502a) {
            this.f13510i = new k3.m();
            return;
        }
        f6.a();
        k3.F B11 = pVar.B(f6.c(), 5);
        this.f13510i = B11;
        C5387m c5387m = new C5387m();
        c5387m.f58915a = f6.b();
        c5387m.f58926l = z2.E.p(this.f13507f);
        c5387m.m = z2.E.p("application/id3");
        A.B.A(c5387m, B11);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.u = j10;
    }
}
