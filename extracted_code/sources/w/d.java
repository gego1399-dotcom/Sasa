package W;

import A.AbstractC0032a;
import F.J;
import I.AbstractC0471n;
import Q0.M;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class d implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f17207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f17208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4557b f17209c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f17210d;

    public d(InterfaceC4837r interfaceC4837r, InterfaceC3475b0 interfaceC3475b0, C4557b c4557b, c cVar) {
        this.f17207a = interfaceC4837r;
        this.f17208b = interfaceC3475b0;
        this.f17209c = c4557b;
        this.f17210d = cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            Object K5 = c3507s.K();
            InterfaceC3475b0 interfaceC3475b0 = this.f17208b;
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new J(interfaceC3475b0, 7);
                c3507s.g0(K5);
            }
            InterfaceC4837r d7 = androidx.compose.ui.layout.a.d(this.f17207a, (Function1) K5);
            M d8 = AbstractC0471n.d(C4822c.f54971a, true);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, d8, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            this.f17209c.invoke(c3507s, 0);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new G7.b(interfaceC3475b0, 9);
                c3507s.g0(K9);
            }
            this.f17210d.b((Function0) K9, c3507s, 6);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
