package R3;

import fe.C3304a;

/* renamed from: R3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0785d implements k3.n {

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13494c;

    /* renamed from: d, reason: collision with root package name */
    public final C2.x f13495d;

    /* renamed from: e, reason: collision with root package name */
    public k3.p f13496e;

    /* renamed from: f, reason: collision with root package name */
    public long f13497f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13499h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13500i;

    /* renamed from: a, reason: collision with root package name */
    public final C0786e f13492a = new C0786e(null, 0, "audio/mp4a-latm", true);

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f13493b = new C2.y(2048);

    /* renamed from: g, reason: collision with root package name */
    public long f13498g = -1;

    public C0785d(int i10) {
        C2.y yVar = new C2.y(10);
        this.f13494c = yVar;
        byte[] bArr = yVar.f2399a;
        this.f13495d = new C2.x(bArr.length, bArr);
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f13499h = false;
        this.f13492a.c();
        this.f13497f = j11;
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        this.f13496e = pVar;
        this.f13492a.e(pVar, new F(0, 1));
        pVar.y();
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        int i10 = 0;
        while (true) {
            C2.y yVar = this.f13494c;
            oVar.b(0, 10, yVar.f2399a);
            yVar.M(0);
            if (yVar.C() != 4801587) {
                break;
            }
            yVar.N(3);
            int y6 = yVar.y();
            i10 += y6 + 10;
            oVar.w(y6);
        }
        oVar.p();
        oVar.w(i10);
        if (this.f13498g == -1) {
            this.f13498g = i10;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        do {
            C2.y yVar2 = this.f13494c;
            k3.k kVar = (k3.k) oVar;
            kVar.l(yVar2.f2399a, 0, 2, false);
            yVar2.M(0);
            if ((yVar2.G() & 65526) == 65520) {
                i12++;
                if (i12 >= 4 && i13 > 188) {
                    return true;
                }
                kVar.l(yVar2.f2399a, 0, 4, false);
                C2.x xVar = this.f13495d;
                xVar.q(14);
                int i14 = xVar.i(13);
                if (i14 <= 6) {
                    i11++;
                    kVar.f50474f = 0;
                    kVar.a(i11, false);
                } else {
                    kVar.a(i14 - 6, false);
                    i13 += i14;
                }
            } else {
                i11++;
                kVar.f50474f = 0;
                kVar.a(i11, false);
            }
            i12 = 0;
            i13 = 0;
        } while (i11 - i10 < 8192);
        return false;
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        this.f13496e.getClass();
        oVar.getLength();
        C2.y yVar = this.f13493b;
        int read = oVar.read(yVar.f2399a, 0, 2048);
        boolean z5 = read == -1;
        if (!this.f13500i) {
            this.f13496e.q(new k3.r(-9223372036854775807L));
            this.f13500i = true;
        }
        if (z5) {
            return -1;
        }
        yVar.M(0);
        yVar.L(read);
        boolean z6 = this.f13499h;
        C0786e c0786e = this.f13492a;
        if (!z6) {
            c0786e.u = this.f13497f;
            this.f13499h = true;
        }
        c0786e.a(yVar);
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
