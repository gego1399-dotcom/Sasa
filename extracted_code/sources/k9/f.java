package k9;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.foundation.layout.FillElement;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50574a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f50575b;

    public /* synthetic */ f(b bVar, int i10) {
        this.f50574a = i10;
        this.f50575b = bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f50574a) {
            case 0:
                m9.m mVar = this.f50575b.f50555b;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    FillElement fillElement = androidx.compose.foundation.layout.c.f20740a;
                    C0475s a2 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s, 6);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, fillElement);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C3474b.q(c3507s, a2, C0876k.f14849f);
                    C3474b.q(c3507s, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    C4557b c4557b = mVar.f51739a;
                    c3507s.W(1788695641);
                    c4557b.invoke(c3507s, 0);
                    c3507s.p(false);
                    m9.k kVar = mVar.f51742d;
                    Function2 function2 = kVar != null ? kVar.f51733a : null;
                    if (function2 == null) {
                        c3507s.W(-384936568);
                    } else {
                        c3507s.W(1788698009);
                        function2.invoke(c3507s, 0);
                    }
                    c3507s.p(false);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    this.f50575b.Render(c3507s2, 0);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
