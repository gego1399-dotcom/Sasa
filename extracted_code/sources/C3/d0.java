package c3;

import android.util.SparseArray;
import androidx.appcompat.widget.C1243n0;
import androidx.media3.common.DrmInitData;
import g3.C3352a;
import java.io.EOFException;
import java.util.Objects;
import z2.C5387m;
import z2.InterfaceC5383i;

/* loaded from: classes.dex */
public class d0 implements k3.F {

    /* renamed from: A, reason: collision with root package name */
    public androidx.media3.common.b f23408A;

    /* renamed from: B, reason: collision with root package name */
    public androidx.media3.common.b f23409B;

    /* renamed from: C, reason: collision with root package name */
    public long f23410C;

    /* renamed from: E, reason: collision with root package name */
    public boolean f23412E;

    /* renamed from: F, reason: collision with root package name */
    public long f23413F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f23414G;

    /* renamed from: a, reason: collision with root package name */
    public final a0 f23415a;

    /* renamed from: d, reason: collision with root package name */
    public final O2.i f23418d;

    /* renamed from: e, reason: collision with root package name */
    public final O2.e f23419e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f23420f;

    /* renamed from: g, reason: collision with root package name */
    public androidx.media3.common.b f23421g;

    /* renamed from: h, reason: collision with root package name */
    public Fi.N f23422h;

    /* renamed from: p, reason: collision with root package name */
    public int f23428p;

    /* renamed from: q, reason: collision with root package name */
    public int f23429q;

    /* renamed from: r, reason: collision with root package name */
    public int f23430r;

    /* renamed from: s, reason: collision with root package name */
    public int f23431s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f23434w;

    /* renamed from: z, reason: collision with root package name */
    public boolean f23437z;

    /* renamed from: b, reason: collision with root package name */
    public final S2.f f23416b = new S2.f();

    /* renamed from: i, reason: collision with root package name */
    public int f23423i = 1000;

    /* renamed from: j, reason: collision with root package name */
    public long[] f23424j = new long[1000];

    /* renamed from: k, reason: collision with root package name */
    public long[] f23425k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];

    /* renamed from: l, reason: collision with root package name */
    public int[] f23426l = new int[1000];

    /* renamed from: o, reason: collision with root package name */
    public k3.E[] f23427o = new k3.E[1000];

    /* renamed from: c, reason: collision with root package name */
    public final Ll.g f23417c = new Ll.g(new C1243n0(1));

    /* renamed from: t, reason: collision with root package name */
    public long f23432t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public long f23433v = Long.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    public boolean f23436y = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f23435x = true;

    /* renamed from: D, reason: collision with root package name */
    public boolean f23411D = true;

    public d0(g3.b bVar, O2.i iVar, O2.e eVar) {
        this.f23418d = iVar;
        this.f23419e = eVar;
        this.f23415a = new a0(bVar);
    }

    public final void A(androidx.media3.common.b bVar, io.sentry.internal.debugmeta.b bVar2) {
        androidx.media3.common.b bVar3;
        androidx.media3.common.b bVar4 = this.f23421g;
        boolean z5 = bVar4 == null;
        DrmInitData drmInitData = bVar4 == null ? null : bVar4.f21812r;
        this.f23421g = bVar;
        DrmInitData drmInitData2 = bVar.f21812r;
        O2.i iVar = this.f23418d;
        if (iVar != null) {
            int d7 = iVar.d(bVar);
            C5387m a2 = bVar.a();
            a2.f58914N = d7;
            bVar3 = new androidx.media3.common.b(a2);
        } else {
            bVar3 = bVar;
        }
        bVar2.f49153c = bVar3;
        bVar2.f49152b = this.f23422h;
        if (iVar == null) {
            return;
        }
        if (z5 || !Objects.equals(drmInitData, drmInitData2)) {
            Fi.N n = this.f23422h;
            O2.e eVar = this.f23419e;
            Fi.N c2 = iVar.c(eVar, bVar);
            this.f23422h = c2;
            bVar2.f49152b = c2;
            if (n != null) {
                n.y(eVar);
            }
        }
    }

    public final synchronized long B() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f23431s != this.f23428p ? this.f23424j[u(this.f23431s)] : this.f23410C;
    }

    public final int C(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10, boolean z5) {
        int i11;
        boolean z6 = (i10 & 2) != 0;
        S2.f fVar2 = this.f23416b;
        synchronized (this) {
            try {
                fVar.f6105e = false;
                i11 = -3;
                if (this.f23431s != this.f23428p) {
                    androidx.media3.common.b bVar2 = ((b0) this.f23417c.e(t())).f23395a;
                    if (!z6 && bVar2 == this.f23421g) {
                        int u = u(this.f23431s);
                        if (y(u)) {
                            fVar.f5727a = this.m[u];
                            if (this.f23431s == this.f23428p - 1 && (z5 || this.f23434w)) {
                                fVar.a(536870912);
                            }
                            fVar.f6106f = this.n[u];
                            fVar2.f14934a = this.f23426l[u];
                            fVar2.f14935b = this.f23425k[u];
                            fVar2.f14936c = this.f23427o[u];
                            i11 = -4;
                        } else {
                            fVar.f6105e = true;
                        }
                    }
                    A(bVar2, bVar);
                    i11 = -5;
                } else {
                    if (!z5 && !this.f23434w) {
                        androidx.media3.common.b bVar3 = this.f23409B;
                        if (bVar3 == null || (!z6 && bVar3 == this.f23421g)) {
                        }
                        A(bVar3, bVar);
                        i11 = -5;
                    }
                    fVar.f5727a = 4;
                    fVar.f6106f = Long.MIN_VALUE;
                    i11 = -4;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i11 == -4 && !fVar.b(4)) {
            boolean z10 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z10) {
                    a0 a0Var = this.f23415a;
                    a0.e(a0Var.f23392e, fVar, this.f23416b, a0Var.f23390c);
                } else {
                    a0 a0Var2 = this.f23415a;
                    a0Var2.f23392e = a0.e(a0Var2.f23392e, fVar, this.f23416b, a0Var2.f23390c);
                }
            }
            if (!z10) {
                this.f23431s++;
            }
        }
        return i11;
    }

    public final void D() {
        E(true);
        Fi.N n = this.f23422h;
        if (n != null) {
            n.y(this.f23419e);
            this.f23422h = null;
            this.f23421g = null;
        }
    }

    public final void E(boolean z5) {
        a0 a0Var = this.f23415a;
        E3.d dVar = a0Var.f23391d;
        g3.b bVar = a0Var.f23388a;
        if (((C3352a) dVar.f3794c) != null) {
            bVar.m(dVar);
            dVar.f3794c = null;
            dVar.f3795d = null;
        }
        E3.d dVar2 = a0Var.f23391d;
        int i10 = a0Var.f23389b;
        P4.y.x(((C3352a) dVar2.f3794c) == null);
        dVar2.f3792a = 0L;
        dVar2.f3793b = i10;
        E3.d dVar3 = a0Var.f23391d;
        a0Var.f23392e = dVar3;
        a0Var.f23393f = dVar3;
        a0Var.f23394g = 0L;
        bVar.q();
        this.f23428p = 0;
        this.f23429q = 0;
        this.f23430r = 0;
        this.f23431s = 0;
        this.f23435x = true;
        this.f23432t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.f23433v = Long.MIN_VALUE;
        this.f23434w = false;
        Ll.g gVar = this.f23417c;
        SparseArray sparseArray = (SparseArray) gVar.f9910c;
        for (int i11 = 0; i11 < sparseArray.size(); i11++) {
            ((C1243n0) gVar.f9911d).accept(sparseArray.valueAt(i11));
        }
        gVar.f9909b = -1;
        sparseArray.clear();
        if (z5) {
            this.f23408A = null;
            this.f23409B = null;
            this.f23436y = true;
            this.f23411D = true;
        }
    }

    public final synchronized boolean F(int i10) {
        synchronized (this) {
            this.f23431s = 0;
            a0 a0Var = this.f23415a;
            a0Var.f23392e = a0Var.f23391d;
        }
        int i11 = this.f23429q;
        if (i10 >= i11 && i10 <= this.f23428p + i11) {
            this.f23432t = Long.MIN_VALUE;
            this.f23431s = i10 - i11;
            return true;
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    public final synchronized boolean G(long j10, boolean z5) {
        Throwable th2;
        d0 d0Var;
        long j11;
        int o3;
        try {
            synchronized (this) {
                try {
                    try {
                        this.f23431s = 0;
                        a0 a0Var = this.f23415a;
                        a0Var.f23392e = a0Var.f23391d;
                        int u = u(0);
                        int i10 = this.f23431s;
                        int i11 = this.f23428p;
                        if (!(i10 != i11) || j10 < this.n[u] || (j10 > this.f23433v && !z5)) {
                            return false;
                        }
                        if (this.f23411D) {
                            o3 = i11 - i10;
                            int i12 = 0;
                            while (true) {
                                if (i12 < o3) {
                                    try {
                                        if (this.n[u] >= j10) {
                                            o3 = i12;
                                            break;
                                        }
                                        u++;
                                        if (u == this.f23423i) {
                                            u = 0;
                                        }
                                        i12++;
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        throw th2;
                                    }
                                } else if (!z5) {
                                    o3 = -1;
                                }
                            }
                            d0Var = this;
                            j11 = j10;
                        } else {
                            d0Var = this;
                            j11 = j10;
                            o3 = d0Var.o(u, i11 - i10, j11, true);
                        }
                        if (o3 == -1) {
                            return false;
                        }
                        d0Var.f23432t = j11;
                        d0Var.f23431s += o3;
                        return true;
                    } catch (Throwable th4) {
                        th = th4;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    th2 = th;
                    throw th2;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final synchronized void H(int i10) {
        boolean z5;
        if (i10 >= 0) {
            try {
                if (this.f23431s + i10 <= this.f23428p) {
                    z5 = true;
                    P4.y.k(z5);
                    this.f23431s += i10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z5 = false;
        P4.y.k(z5);
        this.f23431s += i10;
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        androidx.media3.common.b p10 = p(bVar);
        boolean z5 = false;
        this.f23437z = false;
        this.f23408A = bVar;
        synchronized (this) {
            try {
                this.f23436y = false;
                if (!Objects.equals(p10, this.f23409B)) {
                    if (!(((SparseArray) this.f23417c.f9910c).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.f23417c.f9910c;
                        if (((b0) sparseArray.valueAt(sparseArray.size() - 1)).f23395a.equals(p10)) {
                            SparseArray sparseArray2 = (SparseArray) this.f23417c.f9910c;
                            this.f23409B = ((b0) sparseArray2.valueAt(sparseArray2.size() - 1)).f23395a;
                            boolean z6 = this.f23411D;
                            androidx.media3.common.b bVar2 = this.f23409B;
                            this.f23411D = z6 & z2.E.a(bVar2.n, bVar2.f21807k);
                            this.f23412E = false;
                            z5 = true;
                        }
                    }
                    this.f23409B = p10;
                    boolean z62 = this.f23411D;
                    androidx.media3.common.b bVar22 = this.f23409B;
                    this.f23411D = z62 & z2.E.a(bVar22.n, bVar22.f21807k);
                    this.f23412E = false;
                    z5 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c0 c0Var = this.f23420f;
        if (c0Var == null || !z5) {
            return;
        }
        c0Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x010a, code lost:
    
        if (((c3.b0) r10.valueAt(r10.size() - 1)).f23395a.equals(r9.f23409B) == false) goto L75;
     */
    @Override // k3.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(long r10, int r12, int r13, int r14, k3.E r15) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.d0.d(long, int, int, int, k3.E):void");
    }

    @Override // k3.F
    public final void f(C2.y yVar, int i10, int i11) {
        while (true) {
            a0 a0Var = this.f23415a;
            if (i10 <= 0) {
                a0Var.getClass();
                return;
            }
            int b7 = a0Var.b(i10);
            E3.d dVar = a0Var.f23393f;
            C3352a c3352a = (C3352a) dVar.f3794c;
            yVar.k(((int) (a0Var.f23394g - dVar.f3792a)) + c3352a.f45135b, b7, c3352a.f45134a);
            i10 -= b7;
            long j10 = a0Var.f23394g + b7;
            a0Var.f23394g = j10;
            E3.d dVar2 = a0Var.f23393f;
            if (j10 == dVar2.f3793b) {
                a0Var.f23393f = (E3.d) dVar2.f3795d;
            }
        }
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        a0 a0Var = this.f23415a;
        int b7 = a0Var.b(i10);
        E3.d dVar = a0Var.f23393f;
        C3352a c3352a = (C3352a) dVar.f3794c;
        int read = interfaceC5383i.read(c3352a.f45134a, ((int) (a0Var.f23394g - dVar.f3792a)) + c3352a.f45135b, b7);
        if (read == -1) {
            if (z5) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = a0Var.f23394g + read;
        a0Var.f23394g = j10;
        E3.d dVar2 = a0Var.f23393f;
        if (j10 == dVar2.f3793b) {
            a0Var.f23393f = (E3.d) dVar2.f3795d;
        }
        return read;
    }

    public final int h(long j10) {
        int i10 = this.f23428p;
        int u = u(i10 - 1);
        while (i10 > this.f23431s && this.n[u] >= j10) {
            i10--;
            u--;
            if (u == -1) {
                u = this.f23423i - 1;
            }
        }
        return i10;
    }

    public final long i(int i10) {
        this.u = Math.max(this.u, s(i10));
        this.f23428p -= i10;
        int i11 = this.f23429q + i10;
        this.f23429q = i11;
        int i12 = this.f23430r + i10;
        this.f23430r = i12;
        int i13 = this.f23423i;
        if (i12 >= i13) {
            this.f23430r = i12 - i13;
        }
        int i14 = this.f23431s - i10;
        this.f23431s = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f23431s = 0;
        }
        Ll.g gVar = this.f23417c;
        SparseArray sparseArray = (SparseArray) gVar.f9910c;
        while (i15 < sparseArray.size() - 1) {
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            ((C1243n0) gVar.f9911d).accept(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = gVar.f9909b;
            if (i17 > 0) {
                gVar.f9909b = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f23428p != 0) {
            return this.f23425k[this.f23430r];
        }
        int i18 = this.f23430r;
        if (i18 == 0) {
            i18 = this.f23423i;
        }
        return this.f23425k[i18 - 1] + this.f23426l[r7];
    }

    public final void j(long j10, boolean z5, boolean z6) {
        Throwable th2;
        a0 a0Var = this.f23415a;
        synchronized (this) {
            try {
                try {
                    int i10 = this.f23428p;
                    long j11 = -1;
                    if (i10 != 0) {
                        long[] jArr = this.n;
                        int i11 = this.f23430r;
                        if (j10 >= jArr[i11]) {
                            if (z6) {
                                try {
                                    int i12 = this.f23431s;
                                    if (i12 != i10) {
                                        i10 = i12 + 1;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                            int o3 = o(i11, i10, j10, z5);
                            if (o3 != -1) {
                                j11 = i(o3);
                            }
                            a0Var.a(j11);
                        }
                    }
                    a0Var.a(j11);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    public final void k() {
        long i10;
        a0 a0Var = this.f23415a;
        synchronized (this) {
            int i11 = this.f23428p;
            i10 = i11 == 0 ? -1L : i(i11);
        }
        a0Var.a(i10);
    }

    public final void l(long j10) {
        if (this.f23428p == 0) {
            return;
        }
        P4.y.k(j10 > r());
        n(this.f23429q + h(j10));
    }

    public final long m(int i10) {
        int i11 = this.f23429q;
        int i12 = this.f23428p;
        int i13 = (i11 + i12) - i10;
        boolean z5 = false;
        P4.y.k(i13 >= 0 && i13 <= i12 - this.f23431s);
        int i14 = this.f23428p - i13;
        this.f23428p = i14;
        this.f23433v = Math.max(this.u, s(i14));
        if (i13 == 0 && this.f23434w) {
            z5 = true;
        }
        this.f23434w = z5;
        Ll.g gVar = this.f23417c;
        SparseArray sparseArray = (SparseArray) gVar.f9910c;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            ((C1243n0) gVar.f9911d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        gVar.f9909b = sparseArray.size() > 0 ? Math.min(gVar.f9909b, sparseArray.size() - 1) : -1;
        int i15 = this.f23428p;
        if (i15 == 0) {
            return 0L;
        }
        return this.f23425k[u(i15 - 1)] + this.f23426l[r9];
    }

    public final void n(int i10) {
        long m = m(i10);
        a0 a0Var = this.f23415a;
        int i11 = a0Var.f23389b;
        g3.b bVar = a0Var.f23388a;
        P4.y.k(m <= a0Var.f23394g);
        a0Var.f23394g = m;
        if (m != 0) {
            E3.d dVar = a0Var.f23391d;
            if (m != dVar.f3792a) {
                while (a0Var.f23394g > dVar.f3793b) {
                    dVar = (E3.d) dVar.f3795d;
                }
                E3.d dVar2 = (E3.d) dVar.f3795d;
                dVar2.getClass();
                if (((C3352a) dVar2.f3794c) != null) {
                    bVar.m(dVar2);
                    dVar2.f3794c = null;
                    dVar2.f3795d = null;
                }
                E3.d dVar3 = new E3.d(dVar.f3793b, i11);
                dVar.f3795d = dVar3;
                if (a0Var.f23394g == dVar.f3793b) {
                    dVar = dVar3;
                }
                a0Var.f23393f = dVar;
                if (a0Var.f23392e == dVar2) {
                    a0Var.f23392e = dVar3;
                    return;
                }
                return;
            }
        }
        E3.d dVar4 = a0Var.f23391d;
        if (((C3352a) dVar4.f3794c) != null) {
            bVar.m(dVar4);
            dVar4.f3794c = null;
            dVar4.f3795d = null;
        }
        E3.d dVar5 = new E3.d(a0Var.f23394g, i11);
        a0Var.f23391d = dVar5;
        a0Var.f23392e = dVar5;
        a0Var.f23393f = dVar5;
    }

    public final int o(int i10, int i11, long j10, boolean z5) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z5 || (this.m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f23423i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public androidx.media3.common.b p(androidx.media3.common.b bVar) {
        if (this.f23413F == 0 || bVar.f21813s == Long.MAX_VALUE) {
            return bVar;
        }
        C5387m a2 = bVar.a();
        a2.f58930r = bVar.f21813s + this.f23413F;
        return new androidx.media3.common.b(a2);
    }

    public final synchronized long q() {
        return this.f23433v;
    }

    public final synchronized long r() {
        return Math.max(this.u, s(this.f23431s));
    }

    public final long s(int i10) {
        long j10 = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int u = u(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            j10 = Math.max(j10, this.n[u]);
            if ((this.m[u] & 1) != 0) {
                return j10;
            }
            u--;
            if (u == -1) {
                u = this.f23423i - 1;
            }
        }
        return j10;
    }

    public final int t() {
        return this.f23429q + this.f23431s;
    }

    public final int u(int i10) {
        int i11 = this.f23430r + i10;
        int i12 = this.f23423i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public final synchronized int v(long j10, boolean z5) {
        try {
            try {
                int u = u(this.f23431s);
                int i10 = this.f23431s;
                int i11 = this.f23428p;
                if (!(i10 != i11) || j10 < this.n[u]) {
                    return 0;
                }
                if (j10 > this.f23433v && z5) {
                    return i11 - i10;
                }
                int o3 = o(u, i11 - i10, j10, true);
                if (o3 == -1) {
                    return 0;
                }
                return o3;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final synchronized androidx.media3.common.b w() {
        return this.f23436y ? null : this.f23409B;
    }

    public final synchronized boolean x(boolean z5) {
        androidx.media3.common.b bVar;
        boolean z6 = false;
        if (this.f23431s != this.f23428p) {
            if (((b0) this.f23417c.e(t())).f23395a != this.f23421g) {
                return true;
            }
            return y(u(this.f23431s));
        }
        if (z5 || this.f23434w || ((bVar = this.f23409B) != null && bVar != this.f23421g)) {
            z6 = true;
        }
        return z6;
    }

    public final boolean y(int i10) {
        Fi.N n = this.f23422h;
        if (n == null || n.v() == 4) {
            return true;
        }
        if ((this.m[i10] & 1073741824) != 0) {
            return false;
        }
        this.f23422h.getClass();
        return false;
    }

    public final void z() {
        Fi.N n = this.f23422h;
        if (n == null || n.v() != 1) {
            return;
        }
        O2.c t9 = this.f23422h.t();
        t9.getClass();
        throw t9;
    }
}
