package R3;

import C2.M;
import android.util.SparseArray;
import fe.C3304a;
import io.sentry.SentryOptions;

/* loaded from: classes.dex */
public final class A implements k3.n {

    /* renamed from: e, reason: collision with root package name */
    public boolean f13435e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13436f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13437g;

    /* renamed from: h, reason: collision with root package name */
    public long f13438h;

    /* renamed from: i, reason: collision with root package name */
    public x f13439i;

    /* renamed from: j, reason: collision with root package name */
    public k3.p f13440j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13441k;

    /* renamed from: a, reason: collision with root package name */
    public final M f13431a = new M(0);

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13433c = new C2.y(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray f13432b = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final y f13434d = new y(0);

    @Override // k3.n
    public final void a(long j10, long j11) {
        long j12;
        SparseArray sparseArray = this.f13432b;
        M m = this.f13431a;
        synchronized (m) {
            j12 = m.f2287b;
        }
        boolean z5 = j12 == -9223372036854775807L;
        if (!z5) {
            long d7 = m.d();
            z5 = (d7 == -9223372036854775807L || d7 == 0 || d7 == j11) ? false : true;
        }
        if (z5) {
            m.f(j11);
        }
        x xVar = this.f13439i;
        if (xVar != null) {
            xVar.f(j11);
        }
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            ((z) sparseArray.valueAt(i10)).b();
        }
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        this.f13440j = pVar;
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        byte[] bArr = new byte[14];
        k3.k kVar = (k3.k) oVar;
        kVar.l(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            kVar.a(bArr[13] & 7, false);
            kVar.l(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        h hVar;
        long j10;
        long j11;
        this.f13440j.getClass();
        long length = oVar.getLength();
        y yVar = this.f13434d;
        if (length != -1 && !yVar.f13732d) {
            M m = yVar.f13730b;
            C2.y yVar2 = yVar.f13731c;
            if (!yVar.f13734f) {
                long length2 = oVar.getLength();
                int min = (int) Math.min(20000L, length2);
                long j12 = length2 - min;
                if (oVar.getPosition() != j12) {
                    c3304a.f44676a = j12;
                    return 1;
                }
                yVar2.J(min);
                oVar.p();
                oVar.b(0, min, yVar2.f2399a);
                int i10 = yVar2.f2400b;
                int i11 = yVar2.f2401c - 4;
                while (true) {
                    if (i11 < i10) {
                        j11 = -9223372036854775807L;
                        break;
                    }
                    if (y.b(i11, yVar2.f2399a) == 442) {
                        yVar2.M(i11 + 4);
                        long c2 = y.c(yVar2);
                        if (c2 != -9223372036854775807L) {
                            j11 = c2;
                            break;
                        }
                    }
                    i11--;
                }
                yVar.f13736h = j11;
                yVar.f13734f = true;
                return 0;
            }
            if (yVar.f13736h == -9223372036854775807L) {
                yVar.a(oVar);
                return 0;
            }
            if (yVar.f13733e) {
                long j13 = yVar.f13735g;
                if (j13 == -9223372036854775807L) {
                    yVar.a(oVar);
                    return 0;
                }
                yVar.f13737i = m.c(yVar.f13736h) - m.b(j13);
                yVar.a(oVar);
                return 0;
            }
            int min2 = (int) Math.min(20000L, oVar.getLength());
            long j14 = 0;
            if (oVar.getPosition() != j14) {
                c3304a.f44676a = j14;
                return 1;
            }
            yVar2.J(min2);
            oVar.p();
            oVar.b(0, min2, yVar2.f2399a);
            int i12 = yVar2.f2400b;
            int i13 = yVar2.f2401c;
            while (true) {
                if (i12 >= i13 - 3) {
                    j10 = -9223372036854775807L;
                    break;
                }
                if (y.b(i12, yVar2.f2399a) == 442) {
                    yVar2.M(i12 + 4);
                    long c4 = y.c(yVar2);
                    if (c4 != -9223372036854775807L) {
                        j10 = c4;
                        break;
                    }
                }
                i12++;
            }
            yVar.f13735g = j10;
            yVar.f13733e = true;
            return 0;
        }
        if (!this.f13441k) {
            this.f13441k = true;
            long j15 = yVar.f13737i;
            if (j15 != -9223372036854775807L) {
                x xVar = new x(yVar.f13730b, j15, length);
                this.f13439i = xVar;
                this.f13440j.q(xVar.b());
            } else {
                this.f13440j.q(new k3.r(j15));
            }
        }
        x xVar2 = this.f13439i;
        if (xVar2 != null && xVar2.d()) {
            return this.f13439i.c(oVar, c3304a);
        }
        oVar.p();
        long u = length != -1 ? length - oVar.u() : -1L;
        if (u != -1 && u < 4) {
            return -1;
        }
        C2.y yVar3 = this.f13433c;
        if (!oVar.l(yVar3.f2399a, 0, 4, true)) {
            return -1;
        }
        yVar3.M(0);
        int m6 = yVar3.m();
        if (m6 == 441) {
            return -1;
        }
        if (m6 == 442) {
            oVar.b(0, 10, yVar3.f2399a);
            yVar3.M(9);
            oVar.z((yVar3.z() & 7) + 14);
            return 0;
        }
        if (m6 == 443) {
            oVar.b(0, 2, yVar3.f2399a);
            yVar3.M(0);
            oVar.z(yVar3.G() + 6);
            return 0;
        }
        if (((m6 & (-256)) >> 8) != 1) {
            oVar.z(1);
            return 0;
        }
        int i14 = m6 & 255;
        SparseArray sparseArray = this.f13432b;
        z zVar = (z) sparseArray.get(i14);
        if (!this.f13435e) {
            if (zVar == null) {
                if (i14 == 189) {
                    hVar = new C0783b("video/mp2p");
                    this.f13436f = true;
                    this.f13438h = oVar.getPosition();
                } else if ((m6 & 224) == 192) {
                    hVar = new t();
                    this.f13436f = true;
                    this.f13438h = oVar.getPosition();
                } else if ((m6 & 240) == 224) {
                    hVar = new j();
                    this.f13437g = true;
                    this.f13438h = oVar.getPosition();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    hVar.e(this.f13440j, new F(i14, 256));
                    zVar = new z(hVar, this.f13431a);
                    sparseArray.put(i14, zVar);
                }
            }
            if (oVar.getPosition() > ((this.f13436f && this.f13437g) ? this.f13438h + 8192 : SentryOptions.MAX_EVENT_SIZE_BYTES)) {
                this.f13435e = true;
                this.f13440j.y();
            }
        }
        oVar.b(0, 2, yVar3.f2399a);
        yVar3.M(0);
        int G5 = yVar3.G() + 6;
        if (zVar == null) {
            oVar.z(G5);
            return 0;
        }
        yVar3.J(G5);
        oVar.readFully(yVar3.f2399a, 0, G5);
        yVar3.M(6);
        zVar.a(yVar3);
        yVar3.L(yVar3.f2399a.length);
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
