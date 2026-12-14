package c3;

import a4.C1123a;
import hd.C3587t;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import z2.C5373B;
import z2.C5391q;
import z2.C5392s;
import z2.C5393t;
import z2.C5394u;
import z2.C5396w;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class N extends AbstractC1568l {

    /* renamed from: s, reason: collision with root package name */
    public static final C5398y f23289s;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC1557a[] f23290k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f23291l;
    public final z2.Q[] m;
    public final ArrayList n;

    /* renamed from: o, reason: collision with root package name */
    public final C1123a f23292o;

    /* renamed from: p, reason: collision with root package name */
    public int f23293p;

    /* renamed from: q, reason: collision with root package name */
    public long[][] f23294q;

    /* renamed from: r, reason: collision with root package name */
    public L f23295r;

    static {
        C5391q c5391q = new C5391q();
        hd.F f6 = hd.J.f46228b;
        hd.l0 l0Var = hd.l0.f46302e;
        List list = Collections.EMPTY_LIST;
        hd.l0 l0Var2 = hd.l0.f46302e;
        C5393t c5393t = new C5393t();
        f23289s = new C5398y("MergingMediaSource", new C5392s(c5391q), null, new C5394u(c5393t), C5373B.f58735B, C5396w.f58970a);
    }

    public N(AbstractC1557a... abstractC1557aArr) {
        C1123a c1123a = new C1123a(13);
        this.f23290k = abstractC1557aArr;
        this.f23292o = c1123a;
        this.n = new ArrayList(Arrays.asList(abstractC1557aArr));
        this.f23293p = -1;
        this.f23291l = new ArrayList(abstractC1557aArr.length);
        for (int i10 = 0; i10 < abstractC1557aArr.length; i10++) {
            this.f23291l.add(new ArrayList());
        }
        this.m = new z2.Q[abstractC1557aArr.length];
        this.f23294q = new long[0][];
        new HashMap();
        Vb.c.i(8, "expectedKeys");
        Vb.c.i(2, "expectedValuesPerKey");
        new hd.h0(C3587t.b(8)).f46290f = new hd.g0();
    }

    @Override // c3.AbstractC1568l
    public final void A(Object obj, AbstractC1557a abstractC1557a, z2.Q q5) {
        Integer num = (Integer) obj;
        if (this.f23295r != null) {
            return;
        }
        if (this.f23293p == -1) {
            this.f23293p = q5.h();
        } else if (q5.h() != this.f23293p) {
            this.f23295r = new L();
            return;
        }
        int length = this.f23294q.length;
        z2.Q[] qArr = this.m;
        if (length == 0) {
            this.f23294q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f23293p, qArr.length);
        }
        ArrayList arrayList = this.n;
        arrayList.remove(abstractC1557a);
        qArr[num.intValue()] = q5;
        if (arrayList.isEmpty()) {
            n(qArr[0]);
        }
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        AbstractC1557a[] abstractC1557aArr = this.f23290k;
        int length = abstractC1557aArr.length;
        InterfaceC1548A[] interfaceC1548AArr = new InterfaceC1548A[length];
        z2.Q[] qArr = this.m;
        int b7 = qArr[0].b(c1550c.f23255a);
        for (int i10 = 0; i10 < length; i10++) {
            C1550C a2 = c1550c.a(qArr[i10].l(b7));
            interfaceC1548AArr[i10] = abstractC1557aArr[i10].b(a2, bVar, j10 - this.f23294q[b7][i10]);
            ((List) this.f23291l.get(i10)).add(new M(a2, interfaceC1548AArr[i10]));
        }
        return new K(this.f23292o, this.f23294q[b7], interfaceC1548AArr);
    }

    @Override // c3.AbstractC1557a
    public final C5398y i() {
        AbstractC1557a[] abstractC1557aArr = this.f23290k;
        return abstractC1557aArr.length > 0 ? abstractC1557aArr[0].i() : f23289s;
    }

    @Override // c3.AbstractC1568l, c3.AbstractC1557a
    public final void k() {
        L l10 = this.f23295r;
        if (l10 != null) {
            throw l10;
        }
        super.k();
    }

    @Override // c3.AbstractC1557a
    public final void m(F2.F f6) {
        this.f23479j = f6;
        this.f23478i = C2.P.q(null);
        int i10 = 0;
        while (true) {
            AbstractC1557a[] abstractC1557aArr = this.f23290k;
            if (i10 >= abstractC1557aArr.length) {
                return;
            }
            B(Integer.valueOf(i10), abstractC1557aArr[i10]);
            i10++;
        }
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        K k10 = (K) interfaceC1548A;
        int i10 = 0;
        while (true) {
            AbstractC1557a[] abstractC1557aArr = this.f23290k;
            if (i10 >= abstractC1557aArr.length) {
                return;
            }
            List list = (List) this.f23291l.get(i10);
            InterfaceC1548A[] interfaceC1548AArr = k10.f23277a;
            boolean[] zArr = k10.f23278b;
            InterfaceC1548A interfaceC1548A2 = zArr[i10] ? ((l0) interfaceC1548AArr[i10]).f23480a : interfaceC1548AArr[i10];
            int i11 = 0;
            while (true) {
                if (i11 >= list.size()) {
                    break;
                }
                if (((M) list.get(i11)).f23288b.equals(interfaceC1548A2)) {
                    list.remove(i11);
                    break;
                }
                i11++;
            }
            AbstractC1557a abstractC1557a = abstractC1557aArr[i10];
            InterfaceC1548A[] interfaceC1548AArr2 = k10.f23277a;
            abstractC1557a.q(zArr[i10] ? ((l0) interfaceC1548AArr2[i10]).f23480a : interfaceC1548AArr2[i10]);
            i10++;
        }
    }

    @Override // c3.AbstractC1568l, c3.AbstractC1557a
    public final void s() {
        super.s();
        Arrays.fill(this.m, (Object) null);
        this.f23293p = -1;
        this.f23295r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f23290k);
    }

    @Override // c3.AbstractC1557a
    public final void w(C5398y c5398y) {
        this.f23290k[0].w(c5398y);
    }

    @Override // c3.AbstractC1568l
    public final C1550C x(Object obj, C1550C c1550c) {
        int intValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.f23291l;
        List list = (List) arrayList.get(intValue);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((M) list.get(i10)).f23287a.equals(c1550c)) {
                return ((M) ((List) arrayList.get(0)).get(i10)).f23287a;
            }
        }
        return null;
    }
}
