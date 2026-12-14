package S3;

import P4.y;
import k3.o;

/* loaded from: classes3.dex */
public final class f implements bl.g {

    /* renamed from: a, reason: collision with root package name */
    public final long f14989a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14990b;

    public f(int i10, int i11, long j10) {
        switch (i11) {
            case 2:
                y.k(j10 >= 0);
                this.f14990b = i10;
                this.f14989a = j10;
                break;
            default:
                this.f14990b = i10;
                this.f14989a = j10;
                break;
        }
    }

    public static f a(o oVar, C2.y yVar) {
        oVar.b(0, 8, yVar.f2399a);
        yVar.M(0);
        return new f(yVar.m(), 0, yVar.q());
    }

    @Override // bl.g
    public bl.d b() {
        long j10 = bl.d.f23228c.f23230a;
        long j11 = this.f14989a;
        if (j11 < j10 || j11 > bl.d.f23229d.f23230a) {
            return null;
        }
        return bl.f.b(this.f14990b, j11);
    }

    public f(long j10, int i10) {
        this.f14989a = j10;
        this.f14990b = i10;
    }
}
