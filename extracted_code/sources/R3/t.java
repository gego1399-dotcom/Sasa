package R3;

import z2.C5387m;

/* loaded from: classes3.dex */
public final class t implements h {

    /* renamed from: a, reason: collision with root package name */
    public final C2.y f13678a;

    /* renamed from: b, reason: collision with root package name */
    public final Lh.d f13679b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13680c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13681d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13682e;

    /* renamed from: f, reason: collision with root package name */
    public k3.F f13683f;

    /* renamed from: g, reason: collision with root package name */
    public String f13684g;

    /* renamed from: h, reason: collision with root package name */
    public int f13685h;

    /* renamed from: i, reason: collision with root package name */
    public int f13686i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13687j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13688k;

    /* renamed from: l, reason: collision with root package name */
    public long f13689l;
    public int m;
    public long n;

    public t() {
        this(null, 0, "video/mp2p");
    }

    @Override // R3.h
    public final void a(C2.y yVar) {
        this.f13683f.getClass();
        while (yVar.a() > 0) {
            int i10 = this.f13685h;
            C2.y yVar2 = this.f13678a;
            if (i10 == 0) {
                byte[] bArr = yVar.f2399a;
                int i11 = yVar.f2400b;
                int i12 = yVar.f2401c;
                while (true) {
                    if (i11 >= i12) {
                        yVar.M(i12);
                        break;
                    }
                    byte b7 = bArr[i11];
                    boolean z5 = (b7 & 255) == 255;
                    boolean z6 = this.f13688k && (b7 & 224) == 224;
                    this.f13688k = z5;
                    if (z6) {
                        yVar.M(i11 + 1);
                        this.f13688k = false;
                        yVar2.f2399a[1] = bArr[i11];
                        this.f13686i = 2;
                        this.f13685h = 1;
                        break;
                    }
                    i11++;
                }
            } else if (i10 == 1) {
                int min = Math.min(yVar.a(), 4 - this.f13686i);
                yVar.k(this.f13686i, min, yVar2.f2399a);
                int i13 = this.f13686i + min;
                this.f13686i = i13;
                if (i13 >= 4) {
                    yVar2.M(0);
                    int m = yVar2.m();
                    Lh.d dVar = this.f13679b;
                    if (dVar.a(m)) {
                        this.m = dVar.f9849c;
                        if (!this.f13687j) {
                            this.f13689l = (dVar.f9853g * 1000000) / dVar.f9850d;
                            C5387m c5387m = new C5387m();
                            c5387m.f58915a = this.f13684g;
                            c5387m.f58926l = z2.E.p(this.f13682e);
                            c5387m.m = z2.E.p(dVar.f9848b);
                            c5387m.n = 4096;
                            c5387m.f58905E = dVar.f9851e;
                            c5387m.f58906F = dVar.f9850d;
                            c5387m.f58918d = this.f13680c;
                            c5387m.f58920f = this.f13681d;
                            this.f13683f.b(new androidx.media3.common.b(c5387m));
                            this.f13687j = true;
                        }
                        yVar2.M(0);
                        this.f13683f.c(4, yVar2);
                        this.f13685h = 2;
                    } else {
                        this.f13686i = 0;
                        this.f13685h = 1;
                    }
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                int min2 = Math.min(yVar.a(), this.m - this.f13686i);
                this.f13683f.c(min2, yVar);
                int i14 = this.f13686i + min2;
                this.f13686i = i14;
                if (i14 >= this.m) {
                    P4.y.x(this.n != -9223372036854775807L);
                    this.f13683f.d(this.n, 1, this.m, 0, null);
                    this.n += this.f13689l;
                    this.f13686i = 0;
                    this.f13685h = 0;
                }
            }
        }
    }

    @Override // R3.h
    public final void c() {
        this.f13685h = 0;
        this.f13686i = 0;
        this.f13688k = false;
        this.n = -9223372036854775807L;
    }

    @Override // R3.h
    public final void d(boolean z5) {
    }

    @Override // R3.h
    public final void e(k3.p pVar, F f6) {
        f6.a();
        f6.d();
        this.f13684g = f6.f13472e;
        f6.d();
        this.f13683f = pVar.B(f6.f13471d, 1);
    }

    @Override // R3.h
    public final void f(int i10, long j10) {
        this.n = j10;
    }

    public t(String str, int i10, String str2) {
        this.f13685h = 0;
        C2.y yVar = new C2.y(4);
        this.f13678a = yVar;
        yVar.f2399a[0] = -1;
        this.f13679b = new Lh.d();
        this.n = -9223372036854775807L;
        this.f13680c = str;
        this.f13681d = i10;
        this.f13682e = str2;
    }
}
