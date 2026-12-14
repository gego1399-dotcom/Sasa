package I;

import A0.C0076u;
import B.C0154p;
import D.C0249w;
import F.C0358t;
import P.x0;
import T0.AbstractC0931u0;
import T0.G0;
import a0.AbstractC1052F;
import a0.C1067V;
import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import h1.AbstractC3530i;
import h1.C3531j;
import h1.InterfaceC3529h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class r0 implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6888a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6889b;

    public /* synthetic */ r0(int i10, Object obj) {
        this.f6888a = i10;
        this.f6889b = obj;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long a2;
        long a10;
        int i10 = this.f6888a;
        U.t tVar = U.t.f15964a;
        h0.W w6 = C3498n.f45850a;
        Object obj4 = this.f6889b;
        switch (i10) {
            case 0:
                ((Number) obj3).intValue();
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                c3507s.W(-1608161351);
                Function1 function1 = (Function1) obj4;
                boolean f6 = c3507s.f(function1);
                Object K5 = c3507s.K();
                if (f6 || K5 == w6) {
                    K5 = new C0477u(function1);
                    c3507s.g0(K5);
                }
                C0477u c0477u = (C0477u) K5;
                c3507s.p(false);
                return c0477u;
            case 1:
                ((Number) obj3).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(-1415685722);
                p0 p0Var = (p0) obj4;
                boolean f10 = c3507s2.f(p0Var);
                Object K9 = c3507s2.K();
                if (f10 || K9 == w6) {
                    K9 = new S(p0Var);
                    c3507s2.g0(K9);
                }
                S s6 = (S) K9;
                c3507s2.p(false);
                return s6;
            case 2:
                ((Number) obj3).intValue();
                C3507s c3507s3 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s3.W(1582736677);
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s3.j(AbstractC0931u0.f15469h);
                InterfaceC3529h interfaceC3529h = (InterfaceC3529h) c3507s3.j(AbstractC0931u0.f15472k);
                q1.t tVar2 = (q1.t) c3507s3.j(AbstractC0931u0.n);
                d1.M m = (d1.M) obj4;
                boolean f11 = c3507s3.f(m) | c3507s3.d(tVar2.ordinal());
                Object K10 = c3507s3.K();
                if (f11 || K10 == w6) {
                    K10 = d1.D.h(m, tVar2);
                    c3507s3.g0(K10);
                }
                d1.M m6 = (d1.M) K10;
                boolean f12 = c3507s3.f(interfaceC3529h) | c3507s3.f(m6);
                Object K11 = c3507s3.K();
                if (f12 || K11 == w6) {
                    d1.E e10 = m6.f41649a;
                    AbstractC3530i abstractC3530i = e10.f41609f;
                    h1.s sVar = e10.f41606c;
                    if (sVar == null) {
                        sVar = h1.s.f46066f;
                    }
                    h1.o oVar = e10.f41607d;
                    int i11 = oVar != null ? oVar.f46059a : 0;
                    h1.p pVar = e10.f41608e;
                    K11 = ((C3531j) interfaceC3529h).b(abstractC3530i, sVar, i11, pVar != null ? pVar.f46060a : 65535);
                    c3507s3.g0(K11);
                }
                O0 o02 = (O0) K11;
                Object K12 = c3507s3.K();
                Object obj5 = K12;
                if (K12 == w6) {
                    Object value = o02.getValue();
                    x0 x0Var = new x0();
                    x0Var.f11985a = tVar2;
                    x0Var.f11986b = interfaceC4633e;
                    x0Var.f11987c = interfaceC3529h;
                    x0Var.f11988d = m;
                    x0Var.f11989e = value;
                    a10 = P.m0.a(m, interfaceC4633e, interfaceC3529h, P.m0.f11871a, 1);
                    x0Var.f11990f = a10;
                    c3507s3.g0(x0Var);
                    obj5 = x0Var;
                }
                x0 x0Var2 = (x0) obj5;
                Object value2 = o02.getValue();
                if (tVar2 != x0Var2.f11985a || !Intrinsics.areEqual(interfaceC4633e, x0Var2.f11986b) || !Intrinsics.areEqual(interfaceC3529h, x0Var2.f11987c) || !Intrinsics.areEqual(m6, x0Var2.f11988d) || !Intrinsics.areEqual(value2, x0Var2.f11989e)) {
                    x0Var2.f11985a = tVar2;
                    x0Var2.f11986b = interfaceC4633e;
                    x0Var2.f11987c = interfaceC3529h;
                    x0Var2.f11988d = m6;
                    x0Var2.f11989e = value2;
                    a2 = P.m0.a(m6, interfaceC4633e, interfaceC3529h, P.m0.f11871a, 1);
                    x0Var2.f11990f = a2;
                }
                boolean h6 = c3507s3.h(x0Var2);
                Object K13 = c3507s3.K();
                if (h6 || K13 == w6) {
                    K13 = new C0358t(7, x0Var2);
                    c3507s3.g0(K13);
                }
                InterfaceC4837r b7 = androidx.compose.ui.layout.a.b((Kj.n) K13);
                c3507s3.p(false);
                return b7;
            case 3:
                long j10 = ((C0076u) obj).f328a;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ((C3507s) interfaceC3500o).e(j10) ? 4 : 2;
                }
                C3507s c3507s4 = (C3507s) interfaceC3500o;
                if (c3507s4.N(intValue & 1, (intValue & 19) != 18)) {
                    U.o.b(((S.d) obj4).f14621c, j10, c3507s4, (intValue << 3) & 112);
                } else {
                    c3507s4.Q();
                }
                return Unit.INSTANCE;
            case 4:
                long j11 = ((C0076u) obj).f328a;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Number) obj3).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o2;
                if (c3507s5.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    tVar.a((Drawable) obj4, c3507s5, 48);
                } else {
                    c3507s5.Q();
                }
                return Unit.INSTANCE;
            case 5:
                long j12 = ((C0076u) obj).f328a;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                int intValue3 = ((Number) obj3).intValue();
                C3507s c3507s6 = (C3507s) interfaceC3500o3;
                if (c3507s6.N(intValue3 & 1, (intValue3 & 17) != 16)) {
                    tVar.b(((RemoteAction) obj4).getIcon(), c3507s6, 48);
                } else {
                    c3507s6.Q();
                }
                return Unit.INSTANCE;
            default:
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) obj;
                ((Number) obj3).intValue();
                C1067V c1067v = (C1067V) obj4;
                C3507s c3507s7 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s7.W(1980580247);
                InterfaceC4633e interfaceC4633e2 = (InterfaceC4633e) c3507s7.j(AbstractC0931u0.f15469h);
                Object K14 = c3507s7.K();
                if (K14 == w6) {
                    K14 = androidx.compose.runtime.d.j(new q1.r(0L));
                    c3507s7.g0(K14);
                }
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K14;
                boolean h10 = c3507s7.h(c1067v);
                Object K15 = c3507s7.K();
                if (h10 || K15 == w6) {
                    K15 = new U.l(9, c1067v, interfaceC3475b0);
                    c3507s7.g0(K15);
                }
                Function0 function0 = (Function0) K15;
                boolean f13 = c3507s7.f(interfaceC4633e2);
                Object K16 = c3507s7.K();
                if (f13 || K16 == w6) {
                    K16 = new a0.a0(interfaceC4633e2, interfaceC3475b0, 0);
                    c3507s7.g0(K16);
                }
                C0154p c0154p = AbstractC1052F.f19434a;
                InterfaceC4837r a11 = AbstractC4820a.a(interfaceC4837r, G0.f15252a, new C0249w(function0, (Function1) K16));
                c3507s7.p(false);
                return a11;
        }
    }
}
