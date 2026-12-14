package R3;

import C2.M;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import fe.C3304a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class D implements k3.n {

    /* renamed from: a, reason: collision with root package name */
    public final int f13448a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13449b;

    /* renamed from: c, reason: collision with root package name */
    public final List f13450c;

    /* renamed from: d, reason: collision with root package name */
    public final C2.y f13451d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseIntArray f13452e;

    /* renamed from: f, reason: collision with root package name */
    public final O1.j f13453f;

    /* renamed from: g, reason: collision with root package name */
    public final H3.k f13454g;

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f13455h;

    /* renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f13456i;

    /* renamed from: j, reason: collision with root package name */
    public final SparseBooleanArray f13457j;

    /* renamed from: k, reason: collision with root package name */
    public final y f13458k;

    /* renamed from: l, reason: collision with root package name */
    public x f13459l;
    public k3.p m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13460o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13461p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13462q;

    /* renamed from: r, reason: collision with root package name */
    public G f13463r;

    /* renamed from: s, reason: collision with root package name */
    public int f13464s;

    /* renamed from: t, reason: collision with root package name */
    public int f13465t;

    public D(int i10, int i11, H3.k kVar, M m, O1.j jVar) {
        this.f13453f = jVar;
        this.f13448a = i10;
        this.f13449b = i11;
        this.f13454g = kVar;
        if (i10 == 1 || i10 == 2) {
            this.f13450c = Collections.singletonList(m);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f13450c = arrayList;
            arrayList.add(m);
        }
        this.f13451d = new C2.y(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f13456i = sparseBooleanArray;
        this.f13457j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f13455h = sparseArray;
        this.f13452e = new SparseIntArray();
        this.f13458k = new y(1);
        this.m = k3.p.f50485F0;
        this.f13465t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i12 = 0; i12 < size; i12++) {
            sparseArray.put(sparseArray2.keyAt(i12), (G) sparseArray2.valueAt(i12));
        }
        Ae.d dVar = new Ae.d();
        dVar.f804b = this;
        dVar.f803a = new C2.x(4, new byte[4]);
        sparseArray.put(0, new C(dVar));
        this.f13463r = null;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        x xVar;
        long j12;
        SparseArray sparseArray = this.f13455h;
        List list = this.f13450c;
        P4.y.x(this.f13448a != 2);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            M m = (M) list.get(i10);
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
        }
        if (j11 != 0 && (xVar = this.f13459l) != null) {
            xVar.f(j11);
        }
        this.f13451d.J(0);
        this.f13452e.clear();
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            ((G) sparseArray.valueAt(i11)).c();
        }
        this.f13464s = 0;
    }

    @Override // k3.n
    public final void b(k3.p pVar) {
        if ((this.f13449b & 1) == 0) {
            pVar = new A2.d(pVar, this.f13454g);
        }
        this.m = pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(k3.o r7) {
        /*
            r6 = this;
            C2.y r0 = r6.f13451d
            byte[] r0 = r0.f2399a
            k3.k r7 = (k3.k) r7
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.l(r0, r1, r2, r1)
            r2 = r1
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L29
            r3 = r1
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r2 = r2 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.k(r2, r1)
            r7 = 1
            return r7
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.D.c(k3.o):boolean");
    }

    @Override // k3.n
    public final int d(k3.o oVar, C3304a c3304a) {
        int i10;
        long j10;
        long j11;
        long length = oVar.getLength();
        int i11 = this.f13448a;
        boolean z5 = i11 == 2;
        if (this.f13460o) {
            y yVar = this.f13458k;
            if (length != -1 && !z5 && !yVar.f13732d) {
                int i12 = this.f13465t;
                M m = yVar.f13730b;
                C2.y yVar2 = yVar.f13731c;
                if (i12 <= 0) {
                    yVar.a(oVar);
                    return 0;
                }
                if (!yVar.f13734f) {
                    long length2 = oVar.getLength();
                    int min = (int) Math.min(112800, length2);
                    long j12 = length2 - min;
                    if (oVar.getPosition() != j12) {
                        c3304a.f44676a = j12;
                        return 1;
                    }
                    yVar2.J(min);
                    oVar.p();
                    oVar.b(0, min, yVar2.f2399a);
                    int i13 = yVar2.f2400b;
                    int i14 = yVar2.f2401c;
                    int i15 = i14 - 188;
                    while (true) {
                        if (i15 < i13) {
                            j11 = -9223372036854775807L;
                            break;
                        }
                        if (Mj.a.H(yVar2.f2399a, i13, i14, i15)) {
                            long M8 = Mj.a.M(yVar2, i15, i12);
                            if (M8 != -9223372036854775807L) {
                                j11 = M8;
                                break;
                            }
                        }
                        i15--;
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
                int min2 = (int) Math.min(112800, oVar.getLength());
                long j14 = 0;
                if (oVar.getPosition() != j14) {
                    c3304a.f44676a = j14;
                    return 1;
                }
                yVar2.J(min2);
                oVar.p();
                oVar.b(0, min2, yVar2.f2399a);
                int i16 = yVar2.f2400b;
                int i17 = yVar2.f2401c;
                while (true) {
                    if (i16 >= i17) {
                        j10 = -9223372036854775807L;
                        break;
                    }
                    if (yVar2.f2399a[i16] == 71) {
                        j10 = Mj.a.M(yVar2, i16, i12);
                        if (j10 != -9223372036854775807L) {
                            break;
                        }
                    }
                    i16++;
                }
                yVar.f13735g = j10;
                yVar.f13733e = true;
                return 0;
            }
            if (!this.f13461p) {
                this.f13461p = true;
                long j15 = yVar.f13737i;
                if (j15 != -9223372036854775807L) {
                    x xVar = new x(yVar.f13730b, j15, length, this.f13465t);
                    this.f13459l = xVar;
                    this.m.q(xVar.b());
                } else {
                    this.m.q(new k3.r(j15));
                }
            }
            if (this.f13462q) {
                this.f13462q = false;
                a(0L, 0L);
                if (oVar.getPosition() != 0) {
                    c3304a.f44676a = 0L;
                    return 1;
                }
            }
            x xVar2 = this.f13459l;
            if (xVar2 != null && xVar2.d()) {
                return this.f13459l.c(oVar, c3304a);
            }
        }
        C2.y yVar3 = this.f13451d;
        byte[] bArr = yVar3.f2399a;
        if (9400 - yVar3.f2400b < 188) {
            int a2 = yVar3.a();
            if (a2 > 0) {
                System.arraycopy(bArr, yVar3.f2400b, bArr, 0, a2);
            }
            yVar3.K(a2, bArr);
        }
        while (true) {
            int a10 = yVar3.a();
            SparseArray sparseArray = this.f13455h;
            if (a10 >= 188) {
                int i18 = yVar3.f2400b;
                int i19 = yVar3.f2401c;
                int y6 = Mj.a.y(i18, i19, yVar3.f2399a);
                yVar3.M(y6);
                int i20 = y6 + 188;
                if (i20 > i19) {
                    int i21 = (y6 - i18) + this.f13464s;
                    this.f13464s = i21;
                    if (i11 == 2 && i21 > 376) {
                        throw z2.F.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                    i10 = 0;
                } else {
                    i10 = 0;
                    this.f13464s = 0;
                }
                int i22 = yVar3.f2401c;
                if (i20 > i22) {
                    return i10;
                }
                int m6 = yVar3.m();
                if ((8388608 & m6) != 0) {
                    yVar3.M(i20);
                    return i10;
                }
                int i23 = (4194304 & m6) != 0 ? 1 : 0;
                int i24 = (2096896 & m6) >> 8;
                boolean z6 = (m6 & 32) != 0;
                G g8 = (m6 & 16) != 0 ? (G) sparseArray.get(i24) : null;
                if (g8 == null) {
                    yVar3.M(i20);
                    return 0;
                }
                if (i11 != 2) {
                    int i25 = m6 & 15;
                    SparseIntArray sparseIntArray = this.f13452e;
                    int i26 = sparseIntArray.get(i24, i25 - 1);
                    sparseIntArray.put(i24, i25);
                    if (i26 == i25) {
                        yVar3.M(i20);
                        return 0;
                    }
                    if (i25 != ((i26 + 1) & 15)) {
                        g8.c();
                    }
                }
                if (z6) {
                    int z10 = yVar3.z();
                    i23 |= (yVar3.z() & 64) != 0 ? 2 : 0;
                    yVar3.N(z10 - 1);
                }
                boolean z11 = this.f13460o;
                if (i11 == 2 || z11 || !this.f13457j.get(i24, false)) {
                    yVar3.L(i20);
                    g8.a(i23, yVar3);
                    yVar3.L(i22);
                }
                if (i11 != 2 && !z11 && this.f13460o && length != -1) {
                    this.f13462q = true;
                }
                yVar3.M(i20);
                return 0;
            }
            int i27 = yVar3.f2401c;
            int read = oVar.read(bArr, i27, 9400 - i27);
            if (read == -1) {
                for (int i28 = 0; i28 < sparseArray.size(); i28++) {
                    G g9 = (G) sparseArray.valueAt(i28);
                    if (g9 instanceof w) {
                        w wVar = (w) g9;
                        if (wVar.d(z5)) {
                            wVar.a(1, new C2.y());
                        }
                    }
                }
                return -1;
            }
            yVar3.L(i27 + read);
        }
    }

    @Override // k3.n
    public final void release() {
    }
}
