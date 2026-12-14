package F3;

import C2.y;
import java.io.EOFException;
import k3.o;
import z2.F;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f4916a;

    /* renamed from: b, reason: collision with root package name */
    public long f4917b;

    /* renamed from: c, reason: collision with root package name */
    public int f4918c;

    /* renamed from: d, reason: collision with root package name */
    public int f4919d;

    /* renamed from: e, reason: collision with root package name */
    public int f4920e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f4921f = new int[255];

    /* renamed from: g, reason: collision with root package name */
    public final y f4922g = new y(255);

    public final boolean a(o oVar, boolean z5) {
        boolean z6;
        boolean z10;
        this.f4916a = 0;
        this.f4917b = 0L;
        this.f4918c = 0;
        this.f4919d = 0;
        this.f4920e = 0;
        y yVar = this.f4922g;
        yVar.J(27);
        try {
            z6 = oVar.l(yVar.f2399a, 0, 27, z5);
        } catch (EOFException e10) {
            if (!z5) {
                throw e10;
            }
            z6 = false;
        }
        if (z6 && yVar.B() == 1332176723) {
            if (yVar.z() == 0) {
                this.f4916a = yVar.z();
                this.f4917b = yVar.p();
                yVar.q();
                yVar.q();
                yVar.q();
                int z11 = yVar.z();
                this.f4918c = z11;
                this.f4919d = z11 + 27;
                yVar.J(z11);
                try {
                    z10 = oVar.l(yVar.f2399a, 0, this.f4918c, z5);
                } catch (EOFException e11) {
                    if (!z5) {
                        throw e11;
                    }
                    z10 = false;
                }
                if (z10) {
                    for (int i10 = 0; i10 < this.f4918c; i10++) {
                        int z12 = yVar.z();
                        this.f4921f[i10] = z12;
                        this.f4920e += z12;
                    }
                    return true;
                }
            } else if (!z5) {
                throw F.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(o oVar, long j10) {
        boolean z5;
        P4.y.k(oVar.getPosition() == oVar.u());
        y yVar = this.f4922g;
        yVar.J(4);
        while (true) {
            if (j10 != -1 && oVar.getPosition() + 4 >= j10) {
                break;
            }
            try {
                z5 = oVar.l(yVar.f2399a, 0, 4, true);
            } catch (EOFException unused) {
                z5 = false;
            }
            if (!z5) {
                break;
            }
            yVar.M(0);
            if (yVar.B() == 1332176723) {
                oVar.p();
                return true;
            }
            oVar.z(1);
        }
        do {
            if (j10 != -1 && oVar.getPosition() >= j10) {
                break;
            }
        } while (oVar.x(1) != -1);
        return false;
    }
}
