package F;

import A.AbstractC0032a;
import A0.C0070n;
import I.AbstractC0471n;
import I.C0476t;
import P.C0656c0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.AbstractC0990u;
import V3.C0978h;
import V3.C0983m;
import a0.C1067V;
import am.C1213b;
import android.os.Bundle;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.rememberme.model.CardDetails;
import com.checkout.components.rememberme.model.GetWalletResponse;
import com.checkout.components.rememberme.model.PaymentMethod;
import com.checkout.components.rememberme.model.RememberMeScreen$WebViewDialog;
import com.checkout.components.rememberme.model.SaveCardScreen$WebViewDialog;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import d9.AbstractC2870b;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import p9.C4567a;
import q1.C4631c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: F.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0358t implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4725a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4726b;

    public /* synthetic */ C0358t(int i10, Object obj) {
        this.f4725a = i10;
        this.f4726b = obj;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        int i10 = this.f4725a;
        h0.W w6 = C3498n.f45850a;
        TokenizableComponent tokenizableComponent = null;
        boolean z5 = true;
        Object obj5 = this.f4726b;
        switch (i10) {
            case 0:
                ((C0656c0) obj5).f11785b.b(((M0.w) obj2).f10028c);
                Unit unit = Unit.INSTANCE;
                break;
            case 1:
                Z9.c cVar = (Z9.c) obj5;
                C0476t Card = (C0476t) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(Card, "$this$Card");
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 17) != 16)) {
                    C4829j c4829j = C4822c.f54975e;
                    InterfaceC4837r e10 = androidx.compose.foundation.layout.b.e(androidx.compose.foundation.layout.c.f20741b, 2);
                    Q0.M d7 = AbstractC0471n.d(c4829j, false);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, e10);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C3474b.q(c3507s, d7, C0876k.f14849f);
                    C3474b.q(c3507s, l10, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    Mj.a.f(cVar, null, c3507s, 0, 2);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                break;
            case 2:
                List list = (List) obj5;
                I.N FlowRow = (I.N) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(FlowRow, "$this$FlowRow");
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Mj.a.f((Z9.c) it.next(), null, c3507s2, 0, 2);
                    }
                } else {
                    c3507s2.Q();
                }
                break;
            case 3:
                V3.L l11 = (V3.L) obj5;
                C0983m backStackEntry = (C0983m) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                ((Integer) obj3).getClass();
                Intrinsics.d(backStackEntry, "backStackEntry");
                Bundle a2 = backStackEntry.a();
                if (a2 == null) {
                    a2 = new Bundle();
                }
                Map y6 = kotlin.collections.y.y(backStackEntry.f16670b.f16578e);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(y6.size()));
                for (Map.Entry entry : y6.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((C0978h) entry.getValue()).f16659a);
                }
                String str = ((RememberMeScreen$WebViewDialog) X3.d.b(RememberMeScreen$WebViewDialog.Companion.serializer(), a2, linkedHashMap)).f26382b;
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                boolean h6 = c3507s3.h(l11);
                Object K5 = c3507s3.K();
                if (h6 || K5 == w6) {
                    K5 = new I9.a(l11, 1);
                    c3507s3.g0(K5);
                }
                kotlin.jvm.internal.j.b(str, (Function0) K5, c3507s3, 0);
                break;
            case 4:
                AbstractC0990u abstractC0990u = (AbstractC0990u) obj5;
                C0983m backStackEntry2 = (C0983m) obj;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj2;
                ((Integer) obj3).getClass();
                Intrinsics.d(backStackEntry2, "backStackEntry");
                Bundle a10 = backStackEntry2.a();
                if (a10 == null) {
                    a10 = new Bundle();
                }
                Map y10 = kotlin.collections.y.y(backStackEntry2.f16670b.f16578e);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.z.l(y10.size()));
                for (Map.Entry entry2 : y10.entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), ((C0978h) entry2.getValue()).f16659a);
                }
                String str2 = ((SaveCardScreen$WebViewDialog) X3.d.b(SaveCardScreen$WebViewDialog.Companion.serializer(), a10, linkedHashMap2)).f26383b;
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                boolean h10 = c3507s4.h(abstractC0990u);
                Object K9 = c3507s4.K();
                if (h10 || K9 == w6) {
                    K9 = new B.I(10, abstractC0990u);
                    c3507s4.g0(K9);
                }
                kotlin.jvm.internal.j.b(str2, (Function0) K9, c3507s4, 0);
                break;
            case 5:
                C0070n c0070n = (C0070n) obj5;
                K.d item = (K.d) obj;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                Intrinsics.d(item, "$this$item");
                C3507s c3507s5 = (C3507s) interfaceC3500o5;
                if (c3507s5.N(intValue3 & 1, (intValue3 & 17) != 16)) {
                    K0.c.c(Ol.d.G(R.drawable.cko_where_the_world_checks_out, c3507s5, 0), null, androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 32, BitmapDescriptorFactory.HUE_RED, 36, 5), null, null, BitmapDescriptorFactory.HUE_RED, c0070n, c3507s5, 432, 56);
                } else {
                    c3507s5.Q();
                }
                break;
            case 6:
                W9.p pVar = (W9.p) obj5;
                I.j0 Button = (I.j0) obj;
                InterfaceC3500o interfaceC3500o6 = (InterfaceC3500o) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                Intrinsics.d(Button, "$this$Button");
                C3507s c3507s6 = (C3507s) interfaceC3500o6;
                if (c3507s6.N(intValue4 & 1, (intValue4 & 17) != 16)) {
                    Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s6, 0);
                } else {
                    c3507s6.Q();
                }
                break;
            case 7:
                C4631c c4631c = (C4631c) obj3;
                long j10 = ((P.x0) obj5).f11990f;
                long j11 = c4631c.f54243a;
                int j12 = C4631c.j(j11);
                long j13 = c4631c.f54243a;
                Q0.b0 L10 = ((Q0.L) obj2).L(C4631c.a(j11, androidx.room.I.U((int) (j10 >> 32), j12, C4631c.h(j13)), 0, androidx.room.I.U((int) (j10 & 4294967295L), C4631c.i(j13), C4631c.g(j13)), 0, 10));
                break;
            case 8:
                R9.q qVar = (R9.q) obj5;
                String cardId = (String) obj;
                InterfaceC3500o interfaceC3500o7 = (InterfaceC3500o) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                Intrinsics.d(cardId, "cardId");
                if ((intValue5 & 6) == 0) {
                    intValue5 |= ((C3507s) interfaceC3500o7).f(cardId) ? 4 : 2;
                }
                C3507s c3507s7 = (C3507s) interfaceC3500o7;
                if (c3507s7.N(intValue5 & 1, (intValue5 & 19) != 18)) {
                    GetWalletResponse getWalletResponse = (GetWalletResponse) qVar.f13897A.getFlow().getValue();
                    if (getWalletResponse != null) {
                        Iterator it2 = getWalletResponse.com.oppwa.mobile.connect.checkout.uicomponent.paymentmethodselection.PaymentMethodSelectionUiComponentContainer.ARG_PAYMENT_METHODS java.lang.String.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj4 = it2.next();
                                if (Intrinsics.areEqual(((PaymentMethod) obj4).f26371a, cardId)) {
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        PaymentMethod paymentMethod = (PaymentMethod) obj4;
                        if (paymentMethod != null) {
                            C4567a c4567a = qVar.f13916y;
                            CardDetails cardDetails = paymentMethod.cardDetails;
                            tokenizableComponent = c4567a.a(cardId, cardDetails.f26340a, cardDetails.schemeLocal, new R9.c(qVar, 0));
                        }
                    }
                    if (tokenizableComponent == null) {
                        c3507s7.W(-284639180);
                    } else {
                        c3507s7.W(-2087391891);
                        tokenizableComponent.Render(c3507s7, 0);
                    }
                    c3507s7.p(false);
                } else {
                    c3507s7.Q();
                }
                break;
            case 9:
                Y.e eVar = (Y.e) obj5;
                int intValue6 = ((Integer) obj).intValue();
                int intValue7 = ((Integer) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                if (!booleanValue) {
                    intValue6 = eVar.u.o(intValue6);
                }
                if (!booleanValue) {
                    intValue7 = eVar.u.o(intValue7);
                }
                if (eVar.f18524t) {
                    long j14 = eVar.f18522r.f46638b;
                    int i11 = d1.L.f41646c;
                    if (intValue6 != ((int) (j14 >> 32)) || intValue7 != ((int) (j14 & 4294967295L))) {
                        if (Math.min(intValue6, intValue7) >= 0 && Math.max(intValue6, intValue7) <= eVar.f18522r.f46637a.f41673b.length()) {
                            if (booleanValue || intValue6 == intValue7) {
                                C1067V c1067v = eVar.f18525v;
                                c1067v.u(false);
                                c1067v.r(P.O.f11680a);
                            } else {
                                eVar.f18525v.j(true);
                            }
                            eVar.f18523s.f11768v.invoke(new i1.w(eVar.f18522r.f46637a, d1.D.b(intValue6, intValue7), (d1.L) null));
                            break;
                        } else {
                            C1067V c1067v2 = eVar.f18525v;
                            c1067v2.u(false);
                            c1067v2.r(P.O.f11680a);
                        }
                    }
                }
                z5 = false;
                break;
            case 10:
                ((W7.p) obj5).invoke((Throwable) obj);
                break;
            case 11:
                c9.c cVar2 = (c9.c) obj5;
                K.d item2 = (K.d) obj;
                InterfaceC3500o interfaceC3500o8 = (InterfaceC3500o) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                Intrinsics.d(item2, "$this$item");
                C3507s c3507s8 = (C3507s) interfaceC3500o8;
                if (c3507s8.N(intValue8 & 1, (intValue8 & 17) != 16)) {
                    K0.c.c(am.h.a((C1213b) W8.b.f17768j.getValue(), c3507s8, 0), null, androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 32, BitmapDescriptorFactory.HUE_RED, 36, 5), null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(AbstractC2870b.g(cVar2), 5), c3507s8, 432, 56);
                } else {
                    c3507s8.Q();
                }
                break;
            case 12:
                k9.b bVar = (k9.b) obj5;
                String instrumentReference = (String) obj;
                InterfaceC3500o interfaceC3500o9 = (InterfaceC3500o) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                Intrinsics.d(instrumentReference, "instrumentReference");
                if ((intValue9 & 6) == 0) {
                    intValue9 |= ((C3507s) interfaceC3500o9).f(instrumentReference) ? 4 : 2;
                }
                C3507s c3507s9 = (C3507s) interfaceC3500o9;
                if (c3507s9.N(intValue9 & 1, (intValue9 & 19) != 18)) {
                    TokenizableComponent k10 = com.bumptech.glide.c.k(bVar.f50554a, instrumentReference);
                    if (k10 == null) {
                        c3507s9.W(-186880417);
                    } else {
                        c3507s9.W(-1530049054);
                        k10.Render(c3507s9, 0);
                    }
                    c3507s9.p(false);
                } else {
                    c3507s9.Q();
                }
                break;
            default:
                A.M AnimatedVisibility = (A.M) obj;
                ((Integer) obj3).getClass();
                Intrinsics.d(AnimatedVisibility, "$this$AnimatedVisibility");
                Ol.d.b((C4557b) obj5, (InterfaceC3500o) obj2, 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
