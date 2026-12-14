package Z;

import A0.AbstractC0073q;
import A0.C0076u;
import A0.InterfaceC0074s;
import A0.InterfaceC0077v;
import A0.P;
import I.C0482z;
import P.W;
import Q0.AbstractC0697c;
import Q0.L;
import Q0.N;
import Q0.O;
import Q0.b0;
import Rj.x;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.C;
import S0.D0;
import S0.InterfaceC0883s;
import U.m;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import a1.v;
import a1.z;
import android.os.Trace;
import d1.C2836g;
import d1.C2843n;
import d1.E;
import d1.I;
import d1.J;
import d1.M;
import h1.InterfaceC3529h;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.C4475l;
import q1.AbstractC4630b;
import q1.InterfaceC4633e;
import q1.o;
import t0.AbstractC4836q;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class h extends AbstractC4836q implements C, InterfaceC0883s, D0 {

    /* renamed from: A, reason: collision with root package name */
    public Map f19016A;

    /* renamed from: B, reason: collision with root package name */
    public d f19017B;

    /* renamed from: C, reason: collision with root package name */
    public f f19018C;

    /* renamed from: D, reason: collision with root package name */
    public g f19019D;

    /* renamed from: o, reason: collision with root package name */
    public C2836g f19020o;

    /* renamed from: p, reason: collision with root package name */
    public M f19021p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC3529h f19022q;

    /* renamed from: r, reason: collision with root package name */
    public Function1 f19023r;

    /* renamed from: s, reason: collision with root package name */
    public int f19024s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f19025t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f19026v;

    /* renamed from: w, reason: collision with root package name */
    public List f19027w;

    /* renamed from: x, reason: collision with root package name */
    public Function1 f19028x;

    /* renamed from: y, reason: collision with root package name */
    public InterfaceC0077v f19029y;

    /* renamed from: z, reason: collision with root package name */
    public Function1 f19030z;

    @Override // S0.C
    public final int C(androidx.compose.ui.node.c cVar, L l10, int i10) {
        return W.o(L0(cVar).e(cVar.getLayoutDirection()).h());
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        if (!this.n) {
            return;
        }
        InterfaceC0074s v10 = m.f14674a.f2201b.v();
        d L02 = L0(m);
        J j10 = L02.n;
        if (j10 == null) {
            throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + L02);
        }
        C2843n c2843n = j10.f41636b;
        long j11 = j10.f41637c;
        boolean z5 = true;
        boolean z6 = (((float) ((int) (j11 >> 32))) < c2843n.f41692d || c2843n.f41691c || ((float) ((int) (j11 & 4294967295L))) < c2843n.f41693e) && this.f19024s != 3;
        if (z6) {
            C5365c b7 = o.b(0L, (Float.floatToRawIntBits((int) (j11 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j11 & 4294967295L)) & 4294967295L));
            v10.k();
            InterfaceC0074s.f(v10, b7);
        }
        try {
            E e10 = this.f19021p.f41649a;
            C4475l c4475l = e10.m;
            if (c4475l == null) {
                c4475l = C4475l.f53339b;
            }
            C4475l c4475l2 = c4475l;
            P p10 = e10.n;
            if (p10 == null) {
                p10 = P.f264d;
            }
            P p11 = p10;
            C0.e eVar = e10.f41617p;
            if (eVar == null) {
                eVar = C0.g.f2206a;
            }
            C0.e eVar2 = eVar;
            AbstractC0073q b8 = e10.f41604a.b();
            if (b8 != null) {
                C2843n.j(c2843n, v10, b8, this.f19021p.f41649a.f41604a.getAlpha(), p11, c4475l2, eVar2);
            } else {
                InterfaceC0077v interfaceC0077v = this.f19029y;
                long a2 = interfaceC0077v != null ? interfaceC0077v.a() : C0076u.f326h;
                if (a2 == 16) {
                    a2 = this.f19021p.b() != 16 ? this.f19021p.b() : C0076u.f320b;
                }
                C2843n.i(c2843n, v10, a2, p11, c4475l2, eVar2);
            }
            if (z6) {
                v10.i();
            }
            g gVar = this.f19019D;
            if (!((gVar == null || !gVar.f19014c) ? jc.g.D(this.f19020o) : false)) {
                List list = this.f19027w;
                if (list != null && !list.isEmpty()) {
                    z5 = false;
                }
                if (z5) {
                    return;
                }
            }
            m.a();
        } finally {
        }
    }

    public final d K0() {
        if (this.f19017B == null) {
            this.f19017B = new d(this.f19020o, this.f19021p, this.f19022q, this.f19024s, this.f19025t, this.u, this.f19026v, this.f19027w);
        }
        d dVar = this.f19017B;
        Intrinsics.checkNotNull(dVar);
        return dVar;
    }

    public final d L0(InterfaceC4633e interfaceC4633e) {
        d dVar;
        g gVar = this.f19019D;
        if (gVar != null && gVar.f19014c && (dVar = gVar.f19015d) != null) {
            dVar.d(interfaceC4633e);
            return dVar;
        }
        d K02 = K0();
        K02.d(interfaceC4633e);
        return K02;
    }

    @Override // S0.C
    public final int W(androidx.compose.ui.node.c cVar, L l10, int i10) {
        return L0(cVar).a(i10, cVar.getLayoutDirection());
    }

    @Override // S0.C
    public final N c(O o3, L l10, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            d L02 = L0(o3);
            boolean c2 = L02.c(j10, o3.getLayoutDirection());
            J j11 = L02.n;
            if (j11 == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + L02);
            }
            long j12 = j11.f41637c;
            j11.f41636b.f41689a.a();
            if (c2) {
                AbstractC0880o.e(this, 2).W0();
                Function1 function1 = this.f19023r;
                if (function1 != null) {
                    function1.invoke(j11);
                }
                Map map = this.f19016A;
                if (map == null) {
                    map = new LinkedHashMap(2);
                }
                map.put(AbstractC0697c.f12602a, Integer.valueOf(Math.round(j11.f41638d)));
                map.put(AbstractC0697c.f12603b, Integer.valueOf(Math.round(j11.f41639e)));
                this.f19016A = map;
            }
            Function1 function12 = this.f19028x;
            if (function12 != null) {
                function12.invoke(j11.f41640f);
            }
            int i10 = (int) (j12 >> 32);
            int i11 = (int) (j12 & 4294967295L);
            b0 L10 = l10.L(AbstractC4630b.i(i10, i10, i11, i11));
            Map map2 = this.f19016A;
            Intrinsics.checkNotNull(map2);
            N Q7 = o3.Q(i10, i11, map2, new C0482z(L10, 6));
            Trace.endSection();
            return Q7;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // S0.C
    public final int e0(androidx.compose.ui.node.c cVar, L l10, int i10) {
        return L0(cVar).a(i10, cVar.getLayoutDirection());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Z.f] */
    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        f fVar = this.f19018C;
        f fVar2 = fVar;
        if (fVar == null) {
            final int i10 = 0;
            ?? r02 = new Function1(this) { // from class: Z.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h f19011b;

                {
                    this.f19011b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    J j10;
                    boolean z5;
                    switch (i10) {
                        case 0:
                            List list = (List) obj;
                            h hVar = this.f19011b;
                            J j11 = hVar.K0().n;
                            if (j11 != null) {
                                I i11 = j11.f41635a;
                                C2836g c2836g = i11.f41625a;
                                M m = hVar.f19021p;
                                InterfaceC0077v interfaceC0077v = hVar.f19029y;
                                j10 = new J(new I(c2836g, M.e(m, interfaceC0077v != null ? interfaceC0077v.a() : C0076u.f326h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), i11.f41627c, i11.f41628d, i11.f41629e, i11.f41630f, i11.f41631g, i11.f41632h, i11.f41633i, i11.f41634j), j11.f41636b, j11.f41637c);
                                list.add(j10);
                            } else {
                                j10 = null;
                            }
                            return Boolean.valueOf(j10 != null);
                        case 1:
                            C2836g c2836g2 = (C2836g) obj;
                            h hVar2 = this.f19011b;
                            g gVar = hVar2.f19019D;
                            if (gVar == null) {
                                g gVar2 = new g(hVar2.f19020o, c2836g2);
                                d dVar = new d(c2836g2, hVar2.f19021p, hVar2.f19022q, hVar2.f19024s, hVar2.f19025t, hVar2.u, hVar2.f19026v, CollectionsKt.emptyList());
                                dVar.d(hVar2.K0().f18987j);
                                gVar2.f19015d = dVar;
                                hVar2.f19019D = gVar2;
                            } else if (!Intrinsics.areEqual(c2836g2, gVar.f19013b)) {
                                gVar.f19013b = c2836g2;
                                d dVar2 = gVar.f19015d;
                                if (dVar2 != null) {
                                    M m6 = hVar2.f19021p;
                                    InterfaceC3529h interfaceC3529h = hVar2.f19022q;
                                    int i12 = hVar2.f19024s;
                                    boolean z6 = hVar2.f19025t;
                                    int i13 = hVar2.u;
                                    int i14 = hVar2.f19026v;
                                    List emptyList = CollectionsKt.emptyList();
                                    dVar2.f18978a = c2836g2;
                                    boolean c2 = m6.c(dVar2.f18988k);
                                    dVar2.f18988k = m6;
                                    if (!c2) {
                                        dVar2.f18992q <<= 2;
                                        dVar2.f18989l = null;
                                        dVar2.n = null;
                                        dVar2.f18991p = -1;
                                        dVar2.f18990o = -1;
                                    }
                                    dVar2.f18979b = interfaceC3529h;
                                    dVar2.f18980c = i12;
                                    dVar2.f18981d = z6;
                                    dVar2.f18982e = i13;
                                    dVar2.f18983f = i14;
                                    dVar2.f18984g = emptyList;
                                    dVar2.f18992q = (dVar2.f18992q << 2) | 2;
                                    dVar2.f18989l = null;
                                    dVar2.n = null;
                                    dVar2.f18991p = -1;
                                    dVar2.f18990o = -1;
                                }
                            }
                            AbstractC0882q.k(hVar2);
                            AbstractC0882q.j(hVar2);
                            AbstractC0882q.i(hVar2);
                            return Boolean.TRUE;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            h hVar3 = this.f19011b;
                            g gVar3 = hVar3.f19019D;
                            if (gVar3 == null) {
                                z5 = false;
                            } else {
                                Function1 function1 = hVar3.f19030z;
                                if (function1 != null) {
                                    Intrinsics.checkNotNull(gVar3);
                                    function1.invoke(gVar3);
                                }
                                g gVar4 = hVar3.f19019D;
                                if (gVar4 != null) {
                                    gVar4.f19014c = booleanValue;
                                }
                                AbstractC0882q.k(hVar3);
                                AbstractC0882q.j(hVar3);
                                AbstractC0882q.i(hVar3);
                                z5 = true;
                            }
                            return Boolean.valueOf(z5);
                    }
                }
            };
            this.f19018C = r02;
            fVar2 = r02;
        }
        C2836g c2836g = this.f19020o;
        x[] xVarArr = a1.x.f19737a;
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(v.f19697A, kotlin.collections.o.h(c2836g));
        g gVar = this.f19019D;
        if (gVar != null) {
            C2836g c2836g2 = gVar.f19013b;
            z zVar = v.f19698B;
            x[] xVarArr2 = a1.x.f19737a;
            x xVar = xVarArr2[15];
            zVar.a(interfaceC1098A, c2836g2);
            boolean z5 = gVar.f19014c;
            z zVar2 = v.f19699C;
            x xVar2 = xVarArr2[16];
            zVar2.a(interfaceC1098A, Boolean.valueOf(z5));
        }
        final int i11 = 1;
        c1111k.s(AbstractC1110j.f19642k, new C1101a(null, new Function1(this) { // from class: Z.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h f19011b;

            {
                this.f19011b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                J j10;
                boolean z52;
                switch (i11) {
                    case 0:
                        List list = (List) obj;
                        h hVar = this.f19011b;
                        J j11 = hVar.K0().n;
                        if (j11 != null) {
                            I i112 = j11.f41635a;
                            C2836g c2836g3 = i112.f41625a;
                            M m = hVar.f19021p;
                            InterfaceC0077v interfaceC0077v = hVar.f19029y;
                            j10 = new J(new I(c2836g3, M.e(m, interfaceC0077v != null ? interfaceC0077v.a() : C0076u.f326h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), i112.f41627c, i112.f41628d, i112.f41629e, i112.f41630f, i112.f41631g, i112.f41632h, i112.f41633i, i112.f41634j), j11.f41636b, j11.f41637c);
                            list.add(j10);
                        } else {
                            j10 = null;
                        }
                        return Boolean.valueOf(j10 != null);
                    case 1:
                        C2836g c2836g22 = (C2836g) obj;
                        h hVar2 = this.f19011b;
                        g gVar2 = hVar2.f19019D;
                        if (gVar2 == null) {
                            g gVar22 = new g(hVar2.f19020o, c2836g22);
                            d dVar = new d(c2836g22, hVar2.f19021p, hVar2.f19022q, hVar2.f19024s, hVar2.f19025t, hVar2.u, hVar2.f19026v, CollectionsKt.emptyList());
                            dVar.d(hVar2.K0().f18987j);
                            gVar22.f19015d = dVar;
                            hVar2.f19019D = gVar22;
                        } else if (!Intrinsics.areEqual(c2836g22, gVar2.f19013b)) {
                            gVar2.f19013b = c2836g22;
                            d dVar2 = gVar2.f19015d;
                            if (dVar2 != null) {
                                M m6 = hVar2.f19021p;
                                InterfaceC3529h interfaceC3529h = hVar2.f19022q;
                                int i12 = hVar2.f19024s;
                                boolean z6 = hVar2.f19025t;
                                int i13 = hVar2.u;
                                int i14 = hVar2.f19026v;
                                List emptyList = CollectionsKt.emptyList();
                                dVar2.f18978a = c2836g22;
                                boolean c2 = m6.c(dVar2.f18988k);
                                dVar2.f18988k = m6;
                                if (!c2) {
                                    dVar2.f18992q <<= 2;
                                    dVar2.f18989l = null;
                                    dVar2.n = null;
                                    dVar2.f18991p = -1;
                                    dVar2.f18990o = -1;
                                }
                                dVar2.f18979b = interfaceC3529h;
                                dVar2.f18980c = i12;
                                dVar2.f18981d = z6;
                                dVar2.f18982e = i13;
                                dVar2.f18983f = i14;
                                dVar2.f18984g = emptyList;
                                dVar2.f18992q = (dVar2.f18992q << 2) | 2;
                                dVar2.f18989l = null;
                                dVar2.n = null;
                                dVar2.f18991p = -1;
                                dVar2.f18990o = -1;
                            }
                        }
                        AbstractC0882q.k(hVar2);
                        AbstractC0882q.j(hVar2);
                        AbstractC0882q.i(hVar2);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        h hVar3 = this.f19011b;
                        g gVar3 = hVar3.f19019D;
                        if (gVar3 == null) {
                            z52 = false;
                        } else {
                            Function1 function1 = hVar3.f19030z;
                            if (function1 != null) {
                                Intrinsics.checkNotNull(gVar3);
                                function1.invoke(gVar3);
                            }
                            g gVar4 = hVar3.f19019D;
                            if (gVar4 != null) {
                                gVar4.f19014c = booleanValue;
                            }
                            AbstractC0882q.k(hVar3);
                            AbstractC0882q.j(hVar3);
                            AbstractC0882q.i(hVar3);
                            z52 = true;
                        }
                        return Boolean.valueOf(z52);
                }
            }
        }));
        final int i12 = 2;
        c1111k.s(AbstractC1110j.f19643l, new C1101a(null, new Function1(this) { // from class: Z.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h f19011b;

            {
                this.f19011b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                J j10;
                boolean z52;
                switch (i12) {
                    case 0:
                        List list = (List) obj;
                        h hVar = this.f19011b;
                        J j11 = hVar.K0().n;
                        if (j11 != null) {
                            I i112 = j11.f41635a;
                            C2836g c2836g3 = i112.f41625a;
                            M m = hVar.f19021p;
                            InterfaceC0077v interfaceC0077v = hVar.f19029y;
                            j10 = new J(new I(c2836g3, M.e(m, interfaceC0077v != null ? interfaceC0077v.a() : C0076u.f326h, 0L, null, null, null, 0L, null, 0, 0L, 16777214), i112.f41627c, i112.f41628d, i112.f41629e, i112.f41630f, i112.f41631g, i112.f41632h, i112.f41633i, i112.f41634j), j11.f41636b, j11.f41637c);
                            list.add(j10);
                        } else {
                            j10 = null;
                        }
                        return Boolean.valueOf(j10 != null);
                    case 1:
                        C2836g c2836g22 = (C2836g) obj;
                        h hVar2 = this.f19011b;
                        g gVar2 = hVar2.f19019D;
                        if (gVar2 == null) {
                            g gVar22 = new g(hVar2.f19020o, c2836g22);
                            d dVar = new d(c2836g22, hVar2.f19021p, hVar2.f19022q, hVar2.f19024s, hVar2.f19025t, hVar2.u, hVar2.f19026v, CollectionsKt.emptyList());
                            dVar.d(hVar2.K0().f18987j);
                            gVar22.f19015d = dVar;
                            hVar2.f19019D = gVar22;
                        } else if (!Intrinsics.areEqual(c2836g22, gVar2.f19013b)) {
                            gVar2.f19013b = c2836g22;
                            d dVar2 = gVar2.f19015d;
                            if (dVar2 != null) {
                                M m6 = hVar2.f19021p;
                                InterfaceC3529h interfaceC3529h = hVar2.f19022q;
                                int i122 = hVar2.f19024s;
                                boolean z6 = hVar2.f19025t;
                                int i13 = hVar2.u;
                                int i14 = hVar2.f19026v;
                                List emptyList = CollectionsKt.emptyList();
                                dVar2.f18978a = c2836g22;
                                boolean c2 = m6.c(dVar2.f18988k);
                                dVar2.f18988k = m6;
                                if (!c2) {
                                    dVar2.f18992q <<= 2;
                                    dVar2.f18989l = null;
                                    dVar2.n = null;
                                    dVar2.f18991p = -1;
                                    dVar2.f18990o = -1;
                                }
                                dVar2.f18979b = interfaceC3529h;
                                dVar2.f18980c = i122;
                                dVar2.f18981d = z6;
                                dVar2.f18982e = i13;
                                dVar2.f18983f = i14;
                                dVar2.f18984g = emptyList;
                                dVar2.f18992q = (dVar2.f18992q << 2) | 2;
                                dVar2.f18989l = null;
                                dVar2.n = null;
                                dVar2.f18991p = -1;
                                dVar2.f18990o = -1;
                            }
                        }
                        AbstractC0882q.k(hVar2);
                        AbstractC0882q.j(hVar2);
                        AbstractC0882q.i(hVar2);
                        return Boolean.TRUE;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        h hVar3 = this.f19011b;
                        g gVar3 = hVar3.f19019D;
                        if (gVar3 == null) {
                            z52 = false;
                        } else {
                            Function1 function1 = hVar3.f19030z;
                            if (function1 != null) {
                                Intrinsics.checkNotNull(gVar3);
                                function1.invoke(gVar3);
                            }
                            g gVar4 = hVar3.f19019D;
                            if (gVar4 != null) {
                                gVar4.f19014c = booleanValue;
                            }
                            AbstractC0882q.k(hVar3);
                            AbstractC0882q.j(hVar3);
                            AbstractC0882q.i(hVar3);
                            z52 = true;
                        }
                        return Boolean.valueOf(z52);
                }
            }
        }));
        c1111k.s(AbstractC1110j.m, new C1101a(null, new m(21, this)));
        a1.x.a(interfaceC1098A, fVar2);
    }

    @Override // S0.C
    public final int r(androidx.compose.ui.node.c cVar, L l10, int i10) {
        return W.o(L0(cVar).e(cVar.getLayoutDirection()).g());
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
