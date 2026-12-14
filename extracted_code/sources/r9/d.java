package R9;

import I.AbstractC0467j;
import I.C0475s;
import I.b0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import a1.AbstractC1115o;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.auth.AbstractC2093y;
import d1.y;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import vi.C5066c;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13824a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13825b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f13826c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f13830g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f13831h;

    public /* synthetic */ d(List list, Function2 function2, Function1 function1, boolean z5, Function0 function0, AddressEditScreenStyle addressEditScreenStyle, boolean z6) {
        this.f13828e = list;
        this.f13829f = function2;
        this.f13830g = function1;
        this.f13825b = z5;
        this.f13826c = function0;
        this.f13831h = addressEditScreenStyle;
        this.f13827d = z6;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f13824a) {
            case 0:
                W9.p pVar = (W9.p) this.f13828e;
                Y9.c cVar = ((W9.a) this.f13829f).f17799b;
                DesignTokens designTokens = (DesignTokens) this.f13830g;
                O0 o02 = (O0) this.f13831h;
                String unused$var$ = (String) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(unused$var$, "$unused$var$");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    C0475s a2 = I.r.a(AbstractC0467j.g(16), C4822c.m, c3507s, 6);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, C4834o.f54997a);
                    C0876k c0876k = InterfaceC0877l.f14859d0;
                    c0876k.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C0872i d7 = q1.q.d(c0876k, c3507s, a2, c3507s, l10);
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        s.b(hashCode, c3507s, hashCode, d7);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    if (this.f13825b) {
                        c3507s.W(1555959223);
                        Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
                    } else {
                        c3507s.W(1551566647);
                    }
                    c3507s.p(false);
                    if (this.f13827d) {
                        c3507s.W(1556193056);
                        AbstractC2093y.a((String) cVar.f18695b.f18696a.getValue(), ((Boolean) ((H0) cVar.f18694a).getValue()).booleanValue(), this.f13826c, designTokens, (PaymentState) o02.getValue(), "rm_wallet_pay_button", c3507s, (DesignTokens.$stable << 9) | 196608 | (PaymentState.$stable << 12));
                    } else {
                        c3507s.W(1551566647);
                    }
                    c3507s.p(false);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                break;
            default:
                final List list = (List) this.f13828e;
                final Function2 function2 = (Function2) this.f13829f;
                final Function1 function1 = (Function1) this.f13830g;
                final AddressEditScreenStyle addressEditScreenStyle = (AddressEditScreenStyle) this.f13831h;
                b0 innerPadding = (b0) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(innerPadding, "innerPadding");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ((C3507s) interfaceC3500o2).f(innerPadding) ? 4 : 2;
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 19) != 18)) {
                    InterfaceC4837r d8 = androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.c.f20741b, innerPadding);
                    Object K5 = c3507s2.K();
                    W w6 = C3498n.f45850a;
                    if (K5 == w6) {
                        K5 = new y(28);
                        c3507s2.g0(K5);
                    }
                    InterfaceC4837r a10 = androidx.compose.ui.platform.a.a(AbstractC1115o.a(d8, false, (Function1) K5), "edit_address_screen");
                    boolean h6 = c3507s2.h(list) | c3507s2.f(function2) | c3507s2.f(function1);
                    final boolean z5 = this.f13825b;
                    boolean g8 = h6 | c3507s2.g(z5);
                    final Function0 function0 = this.f13826c;
                    boolean f6 = g8 | c3507s2.f(function0) | c3507s2.h(addressEditScreenStyle);
                    final boolean z6 = this.f13827d;
                    boolean g9 = f6 | c3507s2.g(z6);
                    Object K9 = c3507s2.K();
                    if (g9 || K9 == w6) {
                        Function1 function12 = new Function1() { // from class: l7.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                K.h LazyColumn = (K.h) obj4;
                                Intrinsics.d(LazyColumn, "$this$LazyColumn");
                                List list2 = list;
                                LazyColumn.f8679a.b(list2.size(), new C5066c((Function1) null, new I7.d(3, list2), new C4557b(true, 2039820996, new j(list2, function2, function1, z5, function0, addressEditScreenStyle, z6))));
                                return Unit.INSTANCE;
                            }
                        };
                        c3507s2.g0(function12);
                        K9 = function12;
                    }
                    Qb.a.a(a10, null, null, null, null, null, true, null, (Function1) K9, c3507s2, 12582912, 382);
                } else {
                    c3507s2.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ d(boolean z5, W9.p pVar, boolean z6, W9.a aVar, Function0 function0, DesignTokens designTokens, InterfaceC3475b0 interfaceC3475b0) {
        this.f13825b = z5;
        this.f13828e = pVar;
        this.f13827d = z6;
        this.f13829f = aVar;
        this.f13826c = function0;
        this.f13830g = designTokens;
        this.f13831h = interfaceC3475b0;
    }
}
