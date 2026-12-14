package R3;

import C2.AbstractC0209b;
import C2.M;

/* loaded from: classes3.dex */
public final class w implements G {

    /* renamed from: a, reason: collision with root package name */
    public final h f13713a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.x f13714b = new C2.x(10, new byte[10]);

    /* renamed from: c, reason: collision with root package name */
    public int f13715c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f13716d;

    /* renamed from: e, reason: collision with root package name */
    public M f13717e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13718f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13719g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13720h;

    /* renamed from: i, reason: collision with root package name */
    public int f13721i;

    /* renamed from: j, reason: collision with root package name */
    public int f13722j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13723k;

    /* renamed from: l, reason: collision with root package name */
    public long f13724l;

    public w(h hVar) {
        this.f13713a = hVar;
    }

    @Override // R3.G
    public final void a(int i10, C2.y yVar) {
        this.f13717e.getClass();
        int i11 = i10 & 1;
        int i12 = -1;
        int i13 = 2;
        h hVar = this.f13713a;
        if (i11 != 0) {
            int i14 = this.f13715c;
            if (i14 != 0 && i14 != 1) {
                if (i14 == 2) {
                    AbstractC0209b.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i14 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f13722j != -1) {
                        AbstractC0209b.g("PesReader", "Unexpected start indicator: expected " + this.f13722j + " more bytes");
                    }
                    hVar.d(yVar.f2401c == 0);
                }
            }
            this.f13715c = 1;
            this.f13716d = 0;
        }
        int i15 = i10;
        while (yVar.a() > 0) {
            int i16 = this.f13715c;
            if (i16 != 0) {
                C2.x xVar = this.f13714b;
                if (i16 != 1) {
                    if (i16 == i13) {
                        if (e(yVar, (byte[]) xVar.f2391b, Math.min(10, this.f13721i)) && e(yVar, null, this.f13721i)) {
                            xVar.q(0);
                            this.f13724l = -9223372036854775807L;
                            if (this.f13718f) {
                                xVar.t(4);
                                xVar.t(1);
                                xVar.t(1);
                                long i17 = (xVar.i(15) << 15) | (xVar.i(3) << 30) | xVar.i(15);
                                xVar.t(1);
                                if (!this.f13720h && this.f13719g) {
                                    xVar.t(4);
                                    xVar.t(1);
                                    xVar.t(1);
                                    xVar.t(1);
                                    this.f13717e.b((xVar.i(3) << 30) | (xVar.i(15) << 15) | xVar.i(15));
                                    this.f13720h = true;
                                }
                                this.f13724l = this.f13717e.b(i17);
                            }
                            i15 |= this.f13723k ? 4 : 0;
                            hVar.f(i15, this.f13724l);
                            this.f13715c = 3;
                            this.f13716d = 0;
                        }
                    } else {
                        if (i16 != 3) {
                            throw new IllegalStateException();
                        }
                        int a2 = yVar.a();
                        int i18 = this.f13722j;
                        int i19 = i18 == i12 ? 0 : a2 - i18;
                        if (i19 > 0) {
                            a2 -= i19;
                            yVar.L(yVar.f2400b + a2);
                        }
                        hVar.a(yVar);
                        int i20 = this.f13722j;
                        if (i20 != i12) {
                            int i21 = i20 - a2;
                            this.f13722j = i21;
                            if (i21 == 0) {
                                hVar.d(false);
                                this.f13715c = 1;
                                this.f13716d = 0;
                            }
                        }
                    }
                } else if (e(yVar, (byte[]) xVar.f2391b, 9)) {
                    this.f13715c = f() ? 2 : 0;
                    this.f13716d = 0;
                }
            } else {
                yVar.N(yVar.a());
            }
            i12 = -1;
            i13 = 2;
        }
    }

    @Override // R3.G
    public final void b(M m, k3.p pVar, F f6) {
        this.f13717e = m;
        this.f13713a.e(pVar, f6);
    }

    @Override // R3.G
    public final void c() {
        this.f13715c = 0;
        this.f13716d = 0;
        this.f13720h = false;
        this.f13713a.c();
    }

    public final boolean d(boolean z5) {
        return this.f13715c == 3 && this.f13722j == -1 && !(z5 && (this.f13713a instanceof j)) && (!z5 || f());
    }

    public final boolean e(C2.y yVar, byte[] bArr, int i10) {
        int min = Math.min(yVar.a(), i10 - this.f13716d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            yVar.N(min);
        } else {
            yVar.k(this.f13716d, min, bArr);
        }
        int i11 = this.f13716d + min;
        this.f13716d = i11;
        return i11 == i10;
    }

    public final boolean f() {
        C2.x xVar = this.f13714b;
        xVar.q(0);
        int i10 = xVar.i(24);
        if (i10 != 1) {
            A.B.s(i10, "Unexpected start code prefix: ", "PesReader");
            this.f13722j = -1;
            return false;
        }
        xVar.t(8);
        int i11 = xVar.i(16);
        xVar.t(5);
        this.f13723k = xVar.h();
        xVar.t(2);
        this.f13718f = xVar.h();
        this.f13719g = xVar.h();
        xVar.t(6);
        int i12 = xVar.i(8);
        this.f13721i = i12;
        if (i11 == 0) {
            this.f13722j = -1;
        } else {
            int i13 = (i11 - 3) - i12;
            this.f13722j = i13;
            if (i13 < 0) {
                AbstractC0209b.g("PesReader", "Found negative packet payload size: " + this.f13722j);
                this.f13722j = -1;
            }
        }
        return true;
    }
}
