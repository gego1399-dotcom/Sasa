package P;

import T0.AbstractC0931u0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.O0;
import h1.AbstractC3530i;
import h1.C3531j;
import h1.InterfaceC3529h;
import q1.InterfaceC4633e;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class P implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11684a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11685b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1.M f11686c;

    public P(int i10, int i11, d1.M m) {
        this.f11684a = i10;
        this.f11685b = i11;
        this.f11686c = m;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(408240218);
        int i10 = this.f11684a;
        int i11 = this.f11685b;
        W.y(i10, i11);
        C4834o c4834o = C4834o.f54997a;
        if (i10 == 1 && i11 == Integer.MAX_VALUE) {
            c3507s.p(false);
            return c4834o;
        }
        InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
        InterfaceC3529h interfaceC3529h = (InterfaceC3529h) c3507s.j(AbstractC0931u0.f15472k);
        q1.t tVar = (q1.t) c3507s.j(AbstractC0931u0.n);
        d1.M m = this.f11686c;
        boolean f6 = c3507s.f(m) | c3507s.d(tVar.ordinal());
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            K5 = d1.D.h(m, tVar);
            c3507s.g0(K5);
        }
        d1.M m6 = (d1.M) K5;
        boolean f10 = c3507s.f(interfaceC3529h) | c3507s.f(m6);
        Object K9 = c3507s.K();
        if (f10 || K9 == w6) {
            d1.E e10 = m6.f41649a;
            AbstractC3530i abstractC3530i = e10.f41609f;
            h1.s sVar = e10.f41606c;
            if (sVar == null) {
                sVar = h1.s.f46066f;
            }
            h1.o oVar = e10.f41607d;
            int i12 = oVar != null ? oVar.f46059a : 0;
            h1.p pVar = e10.f41608e;
            K9 = ((C3531j) interfaceC3529h).b(abstractC3530i, sVar, i12, pVar != null ? pVar.f46060a : 65535);
            c3507s.g0(K9);
        }
        O0 o02 = (O0) K9;
        boolean f11 = c3507s.f(o02.getValue()) | c3507s.f(interfaceC4633e) | c3507s.f(interfaceC3529h) | c3507s.f(m) | c3507s.d(tVar.ordinal());
        Object K10 = c3507s.K();
        if (f11 || K10 == w6) {
            K10 = Integer.valueOf((int) (m0.a(m6, interfaceC4633e, interfaceC3529h, m0.f11871a, 1) & 4294967295L));
            c3507s.g0(K10);
        }
        int intValue = ((Number) K10).intValue();
        boolean f12 = c3507s.f(o02.getValue()) | c3507s.f(interfaceC4633e) | c3507s.f(interfaceC3529h) | c3507s.f(m) | c3507s.d(tVar.ordinal());
        Object K11 = c3507s.K();
        if (f12 || K11 == w6) {
            StringBuilder sb2 = new StringBuilder();
            String str = m0.f11871a;
            sb2.append(str);
            sb2.append('\n');
            sb2.append(str);
            K11 = Integer.valueOf((int) (m0.a(m6, interfaceC4633e, interfaceC3529h, sb2.toString(), 2) & 4294967295L));
            c3507s.g0(K11);
        }
        int intValue2 = ((Number) K11).intValue() - intValue;
        Integer valueOf = i10 == 1 ? null : Integer.valueOf(((i10 - 1) * intValue2) + intValue);
        Integer valueOf2 = i11 != Integer.MAX_VALUE ? Integer.valueOf(((i11 - 1) * intValue2) + intValue) : null;
        InterfaceC4837r c2 = androidx.compose.foundation.layout.c.c(c4834o, valueOf != null ? interfaceC4633e.a0(valueOf.intValue()) : Float.NaN, valueOf2 != null ? interfaceC4633e.a0(valueOf2.intValue()) : Float.NaN);
        c3507s.p(false);
        return c2;
    }
}
