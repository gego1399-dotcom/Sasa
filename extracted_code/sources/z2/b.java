package Z2;

import A2.k;
import F2.F;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import I2.W;
import I2.v0;
import O2.e;
import O2.i;
import R6.p;
import a3.C1120b;
import a3.C1121c;
import a4.C1123a;
import androidx.media3.common.StreamKey;
import c3.C1570n;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import c3.e0;
import c3.f0;
import c3.g0;
import c3.n0;
import d3.C2858i;
import f3.t;
import g3.q;
import hd.J;
import hd.l0;
import io.sentry.util.g;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import x5.f;
import z2.C5387m;
import z2.E;
import z2.S;

/* loaded from: classes3.dex */
public final class b implements InterfaceC1548A, f0 {

    /* renamed from: a, reason: collision with root package name */
    public final p f19119a;

    /* renamed from: b, reason: collision with root package name */
    public final F f19120b;

    /* renamed from: c, reason: collision with root package name */
    public final q f19121c;

    /* renamed from: d, reason: collision with root package name */
    public final i f19122d;

    /* renamed from: e, reason: collision with root package name */
    public final e f19123e;

    /* renamed from: f, reason: collision with root package name */
    public final f f19124f;

    /* renamed from: g, reason: collision with root package name */
    public final e f19125g;

    /* renamed from: h, reason: collision with root package name */
    public final g3.b f19126h;

    /* renamed from: i, reason: collision with root package name */
    public final n0 f19127i;

    /* renamed from: j, reason: collision with root package name */
    public final C1123a f19128j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC1581z f19129k;

    /* renamed from: l, reason: collision with root package name */
    public C1121c f19130l;
    public C2858i[] m;
    public C1570n n;

    public b(C1121c c1121c, p pVar, F f6, C1123a c1123a, i iVar, e eVar, f fVar, e eVar2, q qVar, g3.b bVar) {
        this.f19130l = c1121c;
        this.f19119a = pVar;
        this.f19120b = f6;
        this.f19121c = qVar;
        this.f19122d = iVar;
        this.f19123e = eVar;
        this.f19124f = fVar;
        this.f19125g = eVar2;
        this.f19126h = bVar;
        this.f19128j = c1123a;
        S[] sArr = new S[c1121c.f19764f.length];
        int i10 = 0;
        while (true) {
            C1120b[] c1120bArr = c1121c.f19764f;
            if (i10 >= c1120bArr.length) {
                this.f19127i = new n0(sArr);
                this.m = new C2858i[0];
                c1123a.getClass();
                hd.F f10 = J.f46228b;
                l0 l0Var = l0.f46302e;
                this.n = new C1570n(l0Var, l0Var);
                return;
            }
            androidx.media3.common.b[] bVarArr = c1120bArr[i10].f19754j;
            androidx.media3.common.b[] bVarArr2 = new androidx.media3.common.b[bVarArr.length];
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                androidx.media3.common.b bVar2 = bVarArr[i11];
                C5387m a2 = bVar2.a();
                a2.f58914N = iVar.d(bVar2);
                androidx.media3.common.b bVar3 = new androidx.media3.common.b(a2);
                if (pVar.f13780b && ((g) pVar.f13782d).j(bVar3)) {
                    C5387m a10 = bVar3.a();
                    a10.m = E.p("application/x-media3-cues");
                    a10.f58911K = ((g) pVar.f13782d).e(bVar3);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(bVar3.n);
                    String str = bVar3.f21807k;
                    sb2.append(str != null ? " ".concat(str) : "");
                    a10.f58924j = sb2.toString();
                    a10.f58930r = Long.MAX_VALUE;
                    bVar3 = new androidx.media3.common.b(a10);
                }
                bVarArr2[i11] = bVar3;
            }
            sArr[i10] = new S(Integer.toString(i10), bVarArr2);
            i10++;
        }
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        for (C2858i c2858i : this.m) {
            if (c2858i.f41778a == 2) {
                return c2858i.f41782e.b(j10, v0Var);
            }
        }
        return j10;
    }

    @Override // c3.g0
    public final boolean c(W w6) {
        return this.n.c(w6);
    }

    @Override // c3.g0
    public final long d() {
        return this.n.d();
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        for (C2858i c2858i : this.m) {
            c2858i.C(j10);
        }
        return j10;
    }

    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            t tVar = (t) arrayList.get(i10);
            int b7 = this.f19127i.b(tVar.n());
            for (int i11 = 0; i11 < tVar.length(); i11++) {
                arrayList2.add(new StreamKey(0, b7, tVar.f(i11)));
            }
        }
        return arrayList2;
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        return -9223372036854775807L;
    }

    @Override // c3.InterfaceC1548A
    public final long i(t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        ArrayList arrayList;
        int i10;
        t tVar;
        t[] tVarArr2 = tVarArr;
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        while (i11 < tVarArr2.length) {
            e0 e0Var = e0VarArr[i11];
            if (e0Var != null) {
                C2858i c2858i = (C2858i) e0Var;
                t tVar2 = tVarArr2[i11];
                if (tVar2 == null || !zArr[i11]) {
                    c2858i.B(null);
                    e0VarArr[i11] = null;
                } else {
                    ((a) c2858i.f41782e).f19115e = tVar2;
                    arrayList2.add(c2858i);
                }
            }
            if (e0VarArr[i11] != null || (tVar = tVarArr2[i11]) == null) {
                arrayList = arrayList2;
                i10 = i11;
            } else {
                int b7 = this.f19127i.b(tVar.n());
                C1121c c1121c = this.f19130l;
                p pVar = this.f19119a;
                InterfaceC0375h a2 = ((InterfaceC0374g) pVar.f13781c).a();
                F f6 = this.f19120b;
                if (f6 != null) {
                    a2.o(f6);
                }
                i10 = i11;
                arrayList = arrayList2;
                C2858i c2858i2 = new C2858i(this.f19130l.f19764f[b7].f19745a, null, null, new a(this.f19121c, c1121c, b7, tVar, a2, (g) pVar.f13782d, pVar.f13780b), this, this.f19126h, j10, this.f19122d, this.f19123e, this.f19124f, this.f19125g, false, null);
                arrayList.add(c2858i2);
                e0VarArr[i10] = c2858i2;
                zArr2[i10] = true;
            }
            i11 = i10 + 1;
            arrayList2 = arrayList;
            tVarArr2 = tVarArr;
        }
        ArrayList arrayList3 = arrayList2;
        C2858i[] c2858iArr = new C2858i[arrayList3.size()];
        this.m = c2858iArr;
        arrayList3.toArray(c2858iArr);
        AbstractList b0 = k.b0(arrayList3, new H3.a(5));
        this.f19128j.getClass();
        this.n = new C1570n(arrayList3, b0);
        return j10;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.n.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1581z interfaceC1581z = this.f19129k;
        interfaceC1581z.getClass();
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f19129k = interfaceC1581z;
        interfaceC1581z.o(this);
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        this.f19121c.a();
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        return this.f19127i;
    }

    @Override // c3.g0
    public final long s() {
        return this.n.s();
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        for (C2858i c2858i : this.m) {
            c2858i.u(j10, z5);
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
        this.n.v(j10);
    }
}
