package R3;

import fe.C3304a;
import k3.AbstractC4011b;

/* renamed from: R3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782a implements k3.n {

    /* renamed from: a, reason: collision with root package name */
    public final C0783b f13473a = new C0783b("audio/ac3");

    /* renamed from: b, reason: collision with root package name */
    public final C2.y f13474b = new C2.y(2786);

    /* renamed from: c, reason: collision with root package name */
    public boolean f13475c;

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f13475c = false;
        this.f13473a.c();
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        this.f13473a.e(pVar, new F(0, 1));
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
            kVar.l(yVar.f2399a, 0, 6, false);
            yVar.M(0);
            if (yVar.G() != 2935) {
                kVar.f50474f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                kVar.a(i12, false);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int x10 = AbstractC4011b.x(yVar.f2399a);
                if (x10 == -1) {
                    break;
                }
                kVar.a(x10 - 6, false);
            }
        }
        return false;
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        C2.y yVar = this.f13474b;
        int read = oVar.read(yVar.f2399a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        yVar.M(0);
        yVar.L(read);
        boolean z5 = this.f13475c;
        C0783b c0783b = this.f13473a;
        if (!z5) {
            c0783b.f13488o = 0L;
            this.f13475c = true;
        }
        c0783b.a(yVar);
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
