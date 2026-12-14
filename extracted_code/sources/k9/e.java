package k9;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50571a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f50572b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PaymentState f50573c;

    public /* synthetic */ e(b bVar, PaymentState paymentState, int i10) {
        this.f50571a = i10;
        this.f50572b = bVar;
        this.f50573c = paymentState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f50571a;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(androidx.compose.foundation.layout.c.f20740a, 24);
                    C0475s a2 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s, 6);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, e10);
                    InterfaceC0877l.f14859d0.getClass();
                    Function0 function0 = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(function0);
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
                    final b bVar = this.f50572b;
                    m9.m mVar = bVar.f50555b;
                    C4557b c4557b = mVar.f51739a;
                    c3507s.W(-1802516314);
                    c4557b.invoke(c3507s, 0);
                    c3507s.p(false);
                    m9.k kVar = mVar.f51742d;
                    Function2 function2 = kVar != null ? kVar.f51733a : null;
                    if (function2 == null) {
                        c3507s.W(-43365413);
                    } else {
                        c3507s.W(-1802514202);
                        function2.invoke(c3507s, 0);
                    }
                    c3507s.p(false);
                    if (bVar.f50561h) {
                        c3507s.W(-43318664);
                        boolean h6 = c3507s.h(bVar);
                        Object K5 = c3507s.K();
                        if (h6 || K5 == C3498n.f45850a) {
                            final int i11 = 1;
                            K5 = new Function0() { // from class: k9.g
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (i11) {
                                        case 0:
                                            j jVar = bVar.f50554a;
                                            jVar.a("stored_card_new_card", new a(jVar, null, 1));
                                            break;
                                        default:
                                            j jVar2 = bVar.f50554a;
                                            jVar2.a("stored_card_new_card", new a(jVar2, null, 1));
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            c3507s.g0(K5);
                        }
                        bVar.c(this.f50573c, (Function0) K5, c3507s, PaymentState.$stable);
                    } else {
                        c3507s.W(-55883708);
                    }
                    c3507s.p(false);
                    c3507s.p(true);
                    Function2 function22 = mVar.f51743e;
                    if (function22 == null) {
                        c3507s.W(1086583933);
                        c3507s.p(false);
                    } else {
                        c3507s.W(1086583934);
                        AbstractC2205j0.f(bVar.f50557d, c3507s, DesignTokens.$stable);
                        function22.invoke(c3507s, 0);
                        c3507s.p(false);
                    }
                } else {
                    c3507s.Q();
                }
                break;
            default:
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 3) != 2)) {
                    final b bVar2 = this.f50572b;
                    boolean h10 = c3507s2.h(bVar2);
                    Object K9 = c3507s2.K();
                    if (h10 || K9 == C3498n.f45850a) {
                        final int i12 = 0;
                        K9 = new Function0() { // from class: k9.g
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i12) {
                                    case 0:
                                        j jVar = bVar2.f50554a;
                                        jVar.a("stored_card_new_card", new a(jVar, null, 1));
                                        break;
                                    default:
                                        j jVar2 = bVar2.f50554a;
                                        jVar2.a("stored_card_new_card", new a(jVar2, null, 1));
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        c3507s2.g0(K9);
                    }
                    bVar2.c(this.f50573c, (Function0) K9, c3507s2, PaymentState.$stable);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
