package R3;

import fe.C3304a;
import k3.AbstractC4011b;

/* renamed from: R3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0784c implements k3.n {

    /* renamed from: a, reason: collision with root package name */
    public final C0783b f13489a = new C0783b(0, null, 1, "audio/ac4");

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f13490b = new C2.y(16384);

    /* renamed from: c, reason: collision with root package name */
    public boolean f13491c;

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f13491c = false;
        this.f13489a.c();
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        this.f13489a.e(pVar, new F(0, 1));
        pVar.y();
        pVar.q(new k3.r(-9223372036854775807L));
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        k3.k kVar;
        C2.y yVar = new C2.y(10);
        int i10 = 0;
        while (true) {
            kVar = (k3.k) oVar;
            kVar.l(yVar.f2399a, 0, 10, false);
            yVar.M(0);
            if (yVar.C() != 4801587) {
                break;
            }
            yVar.N(3);
            int y6 = yVar.y();
            i10 += y6 + 10;
            kVar.a(y6, false);
        }
        kVar.f50474f = 0;
        kVar.a(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            kVar.l(yVar.f2399a, 0, 7, false);
            yVar.M(0);
            int G5 = yVar.G();
            if (G5 == 44096 || G5 == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int B10 = AbstractC4011b.B(G5, yVar.f2399a);
                if (B10 == -1) {
                    break;
                }
                kVar.a(B10 - 7, false);
            } else {
                kVar.f50474f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                kVar.a(i12, false);
                i11 = 0;
            }
        }
        return false;
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        C2.y yVar = this.f13490b;
        int read = oVar.read(yVar.f2399a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        yVar.M(0);
        yVar.L(read);
        boolean z5 = this.f13491c;
        C0783b c0783b = this.f13489a;
        if (!z5) {
            c0783b.f13488o = 0L;
            this.f13491c = true;
        }
        c0783b.a(yVar);
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
