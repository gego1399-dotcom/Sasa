package W2;

import C2.P;
import I2.W;
import I2.v0;
import android.net.Uri;
import android.os.Handler;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import c3.d0;
import c3.e0;
import c3.n0;
import hd.l0;
import hd.q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.SocketFactory;
import z2.S;

/* loaded from: classes3.dex */
public final class t implements InterfaceC1548A {

    /* renamed from: a, reason: collision with root package name */
    public final g3.b f17421a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f17422b = P.q(null);

    /* renamed from: c, reason: collision with root package name */
    public final L2.h f17423c;

    /* renamed from: d, reason: collision with root package name */
    public final n f17424d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f17425e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f17426f;

    /* renamed from: g, reason: collision with root package name */
    public final o f17427g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC1027d f17428h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1581z f17429i;

    /* renamed from: j, reason: collision with root package name */
    public l0 f17430j;

    /* renamed from: k, reason: collision with root package name */
    public IOException f17431k;

    /* renamed from: l, reason: collision with root package name */
    public v f17432l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f17433o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17434p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17435q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17436r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17437s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17438t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17439v;

    public t(g3.b bVar, InterfaceC1027d interfaceC1027d, Uri uri, o oVar, String str, SocketFactory socketFactory) {
        this.f17421a = bVar;
        this.f17428h = interfaceC1027d;
        this.f17427g = oVar;
        L2.h hVar = new L2.h(1, this);
        this.f17423c = hVar;
        this.f17424d = new n(hVar, hVar, str, uri, socketFactory);
        this.f17425e = new ArrayList();
        this.f17426f = new ArrayList();
        this.n = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.f17433o = -9223372036854775807L;
    }

    public static void a(t tVar) {
        ArrayList arrayList = tVar.f17425e;
        tVar.f17434p = true;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            tVar.f17434p &= ((s) arrayList.get(i10)).f17418d;
        }
    }

    public static void e(t tVar) {
        ArrayList arrayList = tVar.f17425e;
        if (tVar.f17436r || tVar.f17437s) {
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((s) arrayList.get(i11)).f17417c.w() == null) {
                return;
            }
        }
        tVar.f17437s = true;
        hd.J D10 = hd.J.D(arrayList);
        Vb.c.i(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i12 = 0;
        while (i10 < D10.size()) {
            d0 d0Var = ((s) D10.get(i10)).f17417c;
            String num = Integer.toString(i10);
            androidx.media3.common.b w6 = d0Var.w();
            w6.getClass();
            S s6 = new S(num, w6);
            int i13 = i12 + 1;
            int f6 = hd.B.f(objArr.length, i13);
            if (f6 > objArr.length) {
                objArr = Arrays.copyOf(objArr, f6);
            }
            objArr[i12] = s6;
            i10++;
            i12 = i13;
        }
        tVar.f17430j = hd.J.y(i12, objArr);
        InterfaceC1581z interfaceC1581z = tVar.f17429i;
        interfaceC1581z.getClass();
        interfaceC1581z.o(tVar);
    }

    public static void j(t tVar) {
        ArrayList arrayList = tVar.f17426f;
        ArrayList arrayList2 = tVar.f17425e;
        tVar.f17439v = true;
        n nVar = tVar.f17424d;
        nVar.getClass();
        try {
            nVar.close();
            A a2 = new A(new Ve.a(nVar));
            nVar.f17390i = a2;
            a2.a(nVar.c(nVar.f17389h));
            nVar.f17392k = null;
            nVar.f17396q = false;
            nVar.n = null;
        } catch (IOException e10) {
            nVar.f17383b.c(new v(e10));
        }
        InterfaceC1027d g8 = tVar.f17428h.g();
        if (g8 == null) {
            tVar.f17432l = new v("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            s sVar = (s) arrayList2.get(i10);
            boolean z5 = sVar.f17418d;
            r rVar = sVar.f17415a;
            if (z5) {
                arrayList3.add(sVar);
            } else {
                s sVar2 = new s(tVar, rVar.f17411a, i10, g8);
                arrayList3.add(sVar2);
                r rVar2 = sVar2.f17415a;
                sVar2.f17416b.f(rVar2.f17412b, tVar.f17423c, 0);
                if (arrayList.contains(rVar)) {
                    arrayList4.add(rVar2);
                }
            }
        }
        hd.J D10 = hd.J.D(arrayList2);
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        arrayList.clear();
        arrayList.addAll(arrayList4);
        for (int i11 = 0; i11 < D10.size(); i11++) {
            ((s) D10.get(i11)).a();
        }
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        return j10;
    }

    @Override // c3.g0
    public final boolean c(W w6) {
        return isLoading();
    }

    @Override // c3.g0
    public final long d() {
        return s();
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        if (s() == 0 && !this.f17439v) {
            this.f17433o = j10;
            return j10;
        }
        u(j10, false);
        this.m = j10;
        if (m()) {
            n nVar = this.f17424d;
            int i10 = nVar.f17394o;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                this.n = j10;
                nVar.d(j10);
                return j10;
            }
        } else {
            ArrayList arrayList = this.f17425e;
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    break;
                }
                if (((s) arrayList.get(i11)).f17417c.G(j10, this.f17434p)) {
                    i11++;
                } else {
                    this.n = j10;
                    if (this.f17434p) {
                        for (int i12 = 0; i12 < this.f17425e.size(); i12++) {
                            s sVar = (s) this.f17425e.get(i12);
                            P4.y.x(sVar.f17418d);
                            sVar.f17418d = false;
                            a(sVar.f17420f);
                            sVar.f17416b.f(sVar.f17415a.f17412b, sVar.f17420f.f17423c, 0);
                        }
                        if (this.f17439v) {
                            this.f17424d.e(P.e0(j10));
                        } else {
                            this.f17424d.d(j10);
                        }
                    } else {
                        this.f17424d.d(j10);
                    }
                    for (int i13 = 0; i13 < this.f17425e.size(); i13++) {
                        s sVar2 = (s) this.f17425e.get(i13);
                        if (!sVar2.f17418d) {
                            C1030g c1030g = sVar2.f17415a.f17412b.f17337h;
                            c1030g.getClass();
                            synchronized (c1030g.f17346e) {
                                c1030g.f17352k = true;
                            }
                            sVar2.f17417c.E(false);
                            sVar2.f17417c.f23432t = j10;
                        }
                    }
                }
            }
        }
        return j10;
    }

    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        hd.F f6 = hd.J.f46228b;
        return l0.f46302e;
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        if (!this.f17435q) {
            return -9223372036854775807L;
        }
        this.f17435q = false;
        return 0L;
    }

    @Override // c3.InterfaceC1548A
    public final long i(f3.t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        ArrayList arrayList;
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            if (e0VarArr[i10] != null && (tVarArr[i10] == null || !zArr[i10])) {
                e0VarArr[i10] = null;
            }
        }
        ArrayList arrayList2 = this.f17426f;
        arrayList2.clear();
        int i11 = 0;
        while (true) {
            int length = tVarArr.length;
            arrayList = this.f17425e;
            if (i11 >= length) {
                break;
            }
            f3.t tVar = tVarArr[i11];
            if (tVar != null) {
                S n = tVar.n();
                l0 l0Var = this.f17430j;
                l0Var.getClass();
                int indexOf = l0Var.indexOf(n);
                s sVar = (s) arrayList.get(indexOf);
                sVar.getClass();
                arrayList2.add(sVar.f17415a);
                if (this.f17430j.contains(n) && e0VarArr[i11] == null) {
                    e0VarArr[i11] = new C3.h(indexOf, 6, this);
                    zArr2[i11] = true;
                }
            }
            i11++;
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            s sVar2 = (s) arrayList.get(i12);
            if (!arrayList2.contains(sVar2.f17415a)) {
                sVar2.a();
            }
        }
        this.f17438t = true;
        if (j10 != 0) {
            this.m = j10;
            this.n = j10;
            this.f17433o = j10;
        }
        n();
        return j10;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        if (this.f17434p) {
            return false;
        }
        int i10 = this.f17424d.f17394o;
        return i10 == 2 || i10 == 1;
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        n nVar = this.f17424d;
        this.f17429i = interfaceC1581z;
        try {
            nVar.getClass();
            try {
                nVar.f17390i.a(nVar.c(nVar.f17389h));
                E6.m mVar = nVar.f17388g;
                mVar.m(mVar.i(4, nVar.f17392k, q0.f46321g, nVar.f17389h));
            } catch (IOException e10) {
                P.h(nVar.f17390i);
                throw e10;
            }
        } catch (IOException e11) {
            this.f17431k = e11;
            P.h(nVar);
        }
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        IOException iOException = this.f17431k;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final boolean m() {
        return this.n != -9223372036854775807L;
    }

    public final void n() {
        ArrayList arrayList;
        boolean z5 = true;
        int i10 = 0;
        while (true) {
            arrayList = this.f17426f;
            if (i10 >= arrayList.size()) {
                break;
            }
            z5 &= ((r) arrayList.get(i10)).f17413c != null;
            i10++;
        }
        if (z5 && this.f17438t) {
            n nVar = this.f17424d;
            nVar.f17386e.addAll(arrayList);
            nVar.b();
        }
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        P4.y.x(this.f17437s);
        l0 l0Var = this.f17430j;
        l0Var.getClass();
        return new n0((S[]) l0Var.toArray(new S[0]));
    }

    @Override // c3.g0
    public final long s() {
        if (!this.f17434p) {
            ArrayList arrayList = this.f17425e;
            if (!arrayList.isEmpty()) {
                long j10 = this.m;
                if (j10 != -9223372036854775807L) {
                    return j10;
                }
                boolean z5 = true;
                long j11 = Long.MAX_VALUE;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    s sVar = (s) arrayList.get(i10);
                    if (!sVar.f17418d) {
                        j11 = Math.min(j11, sVar.f17417c.q());
                        z5 = false;
                    }
                }
                if (z5 || j11 == Long.MIN_VALUE) {
                    return 0L;
                }
                return j11;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        if (m()) {
            return;
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17425e;
            if (i10 >= arrayList.size()) {
                return;
            }
            s sVar = (s) arrayList.get(i10);
            if (!sVar.f17418d) {
                sVar.f17417c.j(j10, z5, true);
            }
            i10++;
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
    }
}
