package L;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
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
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class H implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9417a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4557b f9418b;

    public /* synthetic */ H(C4557b c4557b, int i10) {
        this.f9417a = i10;
        this.f9418b = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        Integer num = (Integer) obj2;
        switch (this.f9417a) {
            case 0:
                num.getClass();
                s.c(this.f9418b, interfaceC3500o, C3474b.t(7));
                break;
            case 1:
                int intValue = num.intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    this.f9418b.invoke(c3507s, 0);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                num.getClass();
                Zl.b.b(this.f9418b, interfaceC3500o, C3474b.t(7));
                break;
            case 3:
                num.getClass();
                Ol.d.b(this.f9418b, interfaceC3500o, C3474b.t(1));
                break;
            default:
                int intValue2 = num.intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l10 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, C4834o.f54997a);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a2, C0876k.f14849f);
                    C3474b.q(c3507s2, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    this.f9418b.invoke(c3507s2, 0);
                    c3507s2.p(true);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ H(C4557b c4557b, int i10, int i11) {
        this.f9417a = i11;
        this.f9418b = c4557b;
    }
}
