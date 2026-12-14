package D9;

import F.C0351p;
import F.D0;
import F.F0;
import F.I;
import G0.C0397f;
import G8.o;
import M0.w;
import Rj.InterfaceC0851g;
import S0.AbstractC0880o;
import V7.C0998c;
import W7.k;
import W7.l;
import W7.x;
import W9.m;
import W9.p;
import W9.q;
import a0.C1067V;
import aa.C1138d;
import com.checkout.components.card.CardComponent;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.ComponentResult;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.CustomerInfo;
import d1.C2836g;
import d9.C2876h;
import dl.J;
import e0.AbstractC3106f1;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import p0.C4557b;
import t0.InterfaceC4837r;
import w9.AbstractC5096g;
import w9.C5092c;
import y4.C5316i;
import z0.C5364b;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3449a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3450b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3451c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3452d;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i10) {
        this.f3449a = i10;
        this.f3450b = obj;
        this.f3451c = obj2;
        this.f3452d = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PaymentMethodComponent paymentMethodComponent;
        switch (this.f3449a) {
            case 0:
                ((Integer) obj2).getClass();
                Zl.b.d((p) this.f3450b, (Function0) this.f3451c, (Function0) this.f3452d, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 1:
                I i10 = (I) this.f3450b;
                v vVar = (v) this.f3451c;
                N0.d dVar = (N0.d) this.f3452d;
                w wVar = (w) obj;
                C5364b c5364b = (C5364b) obj2;
                long J10 = AbstractC0880o.f(i10).J(0L);
                if (!C5364b.b(J10, vVar.f50901a)) {
                    i10.f4544x = C5364b.f(i10.f4544x, C5364b.e(J10, vVar.f50901a));
                }
                vVar.f50901a = J10;
                kotlin.jvm.internal.j.l(dVar, wVar, i10.f4544x);
                fl.i iVar = i10.u;
                if (iVar != null) {
                    iVar.n(new C0351p(c5364b.f58658a));
                }
                return Unit.INSTANCE;
            case 2:
                t tVar = (t) this.f3450b;
                F0 f02 = (F0) this.f3451c;
                D0 d02 = (D0) this.f3452d;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long h6 = f02.h(f02.d(floatValue - tVar.f50899a));
                F0 f03 = d02.f4505a;
                tVar.f50899a += f02.d(f02.g(f03.c(f03.f4525k, h6, 1)));
                return Unit.INSTANCE;
            case 3:
                I9.i iVar2 = (I9.i) this.f3450b;
                DiComponent diComponent = (DiComponent) this.f3452d;
                Function0 function0 = (Function0) this.f3451c;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    boolean h10 = c3507s.h(iVar2);
                    Object K5 = c3507s.K();
                    W w6 = C3498n.f45850a;
                    if (h10 || K5 == w6) {
                        D.I i11 = new D.I(0, iVar2, I9.i.class, "navigateToCard", "navigateToCard()V", 0, 27);
                        c3507s.g0(i11);
                        K5 = i11;
                    }
                    InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K5;
                    boolean h11 = c3507s.h(iVar2);
                    Object K9 = c3507s.K();
                    if (h11 || K9 == w6) {
                        D.I i12 = new D.I(0, iVar2, I9.i.class, "navigateToCard", "navigateToCard()V", 0, 28);
                        c3507s.g0(i12);
                        K9 = i12;
                    }
                    C5316i.a(diComponent, (Function0) ((InterfaceC0851g) K9), function0, (Function0) interfaceC0851g, c3507s, 0);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            case 4:
                ((Integer) obj2).getClass();
                P.W.h((InterfaceC4837r) this.f3450b, (C1067V) this.f3451c, (C4557b) this.f3452d, (InterfaceC3500o) obj, C3474b.t(385));
                return Unit.INSTANCE;
            case 5:
                k kVar = (k) this.f3450b;
                o oVar = (o) this.f3452d;
                Function0 function02 = (Function0) this.f3451c;
                ComponentResult result = (ComponentResult) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                Intrinsics.d(result, "result");
                if (function02 == null || (paymentMethodComponent = (PaymentMethodComponent) function02.invoke()) == null) {
                    Object obj3 = kVar.f17649B.get(PaymentMethodName.INSTANCE.getCard());
                    Intrinsics.b(obj3, "null cannot be cast to non-null type com.checkout.components.card.CardComponent");
                    paymentMethodComponent = (CardComponent) obj3;
                }
                PaymentMethodComponent paymentMethodComponent2 = paymentMethodComponent;
                if (result instanceof ComponentResult.Success) {
                    J.x(kVar.f17659L, null, null, new C0998c((ComponentResult.Success) result, kVar, booleanValue, paymentMethodComponent2, oVar, (Continuation) null), 3);
                } else {
                    if (!(result instanceof ComponentResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kVar.u(PaymentState.Default.INSTANCE, PaymentMethodName.INSTANCE.getCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
                    Function2 function2 = oVar.f5630e;
                    if (function2 != null) {
                        function2.invoke(paymentMethodComponent2, ((ComponentResult.Error) result).getError());
                    }
                }
                return Unit.INSTANCE;
            case 6:
                x xVar = (x) this.f3450b;
                CheckoutRememberMe checkoutRememberMe = (CheckoutRememberMe) this.f3451c;
                CustomerInfo customerInfo = (CustomerInfo) this.f3452d;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C3507s c3507s2 = (C3507s) interfaceC3500o2;
                if (c3507s2.N(intValue2 & 1, (intValue2 & 3) != 2)) {
                    checkoutRememberMe.StoredCardExplicitConsentView(customerInfo, !((Boolean) androidx.compose.runtime.d.b(xVar.f17746r, c3507s2, 0).getValue()).booleanValue(), c3507s2, CustomerInfo.$stable | (CheckoutRememberMe.$stable << 6));
                } else {
                    c3507s2.Q();
                }
                return Unit.INSTANCE;
            case 7:
                x xVar2 = (x) this.f3450b;
                p8.e eVar = (p8.e) this.f3451c;
                C4557b c4557b = (C4557b) this.f3452d;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o3;
                if (c3507s3.N(intValue3 & 1, (intValue3 & 3) != 2)) {
                    if (((l) androidx.compose.runtime.d.b(xVar2.f17742l, c3507s3, 0).getValue()) == l.f17695c) {
                        c3507s3.W(1564894034);
                        eVar.f53884c.invoke(c3507s3, 0);
                    } else {
                        c3507s3.W(1564895102);
                        c4557b.invoke(c3507s3, 0);
                    }
                    c3507s3.p(false);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
            case 8:
                m mVar = (m) this.f3450b;
                Function0 function03 = (Function0) this.f3451c;
                Km.f fVar = (Km.f) this.f3452d;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C3507s c3507s4 = (C3507s) interfaceC3500o4;
                if (c3507s4.N(intValue4 & 1, (intValue4 & 3) != 2)) {
                    K0.c.f(mVar.getTitle().f17849b, mVar.getTitle().f17848a, null, null, null, K0.c.C(), null, function03, fVar, false, mVar.getTopAppBarViewStyle(), c3507s4, 805306368, FontFamily.$stable, 92);
                } else {
                    c3507s4.Q();
                }
                return Unit.INSTANCE;
            case 9:
                ((Integer) obj2).getClass();
                im.c.a((c9.c) this.f3450b, (C2876h) this.f3451c, (Function1) this.f3452d, (InterfaceC3500o) obj, C3474b.t(391));
                return Unit.INSTANCE;
            case 10:
                ((Integer) obj2).getClass();
                jc.g.a((p) this.f3450b, (C2836g) this.f3451c, (InterfaceC4837r) this.f3452d, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 11:
                ((Integer) obj2).getClass();
                kotlin.jvm.internal.j.e((C1138d) this.f3450b, (Y9.d) this.f3451c, (InterfaceC4837r) this.f3452d, (InterfaceC3500o) obj, C3474b.t(1));
                return Unit.INSTANCE;
            case 12:
                C0397f c0397f = (C0397f) this.f3450b;
                Function0 function04 = (Function0) this.f3451c;
                q qVar = (q) this.f3452d;
                InterfaceC3500o interfaceC3500o5 = (InterfaceC3500o) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C3507s c3507s5 = (C3507s) interfaceC3500o5;
                if (!c3507s5.N(intValue5 & 1, (intValue5 & 3) != 2)) {
                    c3507s5.Q();
                } else if (c0397f == null) {
                    c3507s5.W(1560084618);
                    c3507s5.p(false);
                } else {
                    c3507s5.W(1560084619);
                    AbstractC3106f1.d(function04, null, false, null, p0.h.d(1293427799, new ga.g(qVar, c0397f, 0), c3507s5), c3507s5, 196608, 30);
                    c3507s5.p(false);
                }
                return Unit.INSTANCE;
            case 13:
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.f3450b;
                F0.a aVar = (F0.a) this.f3451c;
                Z9.c cVar = (Z9.c) this.f3452d;
                InterfaceC3500o interfaceC3500o6 = (InterfaceC3500o) obj;
                int intValue6 = ((Integer) obj2).intValue();
                C3507s c3507s6 = (C3507s) interfaceC3500o6;
                if (c3507s6.N(intValue6 & 1, (intValue6 & 3) != 2)) {
                    Mj.a.c((InterfaceC4837r) objectRef.f50892a, aVar, cVar, c3507s6, 0);
                } else {
                    c3507s6.Q();
                }
                return Unit.INSTANCE;
            default:
                DiComponent diComponent2 = (DiComponent) this.f3450b;
                C5092c c5092c = (C5092c) this.f3451c;
                O0 o02 = (O0) this.f3452d;
                InterfaceC3500o interfaceC3500o7 = (InterfaceC3500o) obj;
                int intValue7 = ((Integer) obj2).intValue();
                C3507s c3507s7 = (C3507s) interfaceC3500o7;
                if (c3507s7.N(intValue7 & 1, (intValue7 & 3) != 2)) {
                    int i13 = AbstractC5096g.f56979a[((G9.c) o02.getValue()).f5690b.ordinal()];
                    if (i13 == 1) {
                        c3507s7.W(-1638503699);
                        q1.q.a(diComponent2, c3507s7, 0);
                        c3507s7.p(false);
                    } else {
                        if (i13 != 2) {
                            c3507s7.W(-1638506069);
                            c3507s7.p(false);
                            throw new NoWhenBranchMatchedException();
                        }
                        c3507s7.W(-1638501499);
                        boolean h12 = c3507s7.h(c5092c);
                        Object K10 = c3507s7.K();
                        if (h12 || K10 == C3498n.f45850a) {
                            K10 = new v9.x(0, c5092c, C5092c.class, "goToChallengeView", "goToChallengeView$rememberme_standardRelease()V", 0, 3);
                            c3507s7.g0(K10);
                        }
                        com.bumptech.glide.c.c(diComponent2, (Function0) ((InterfaceC0851g) K10), c3507s7, 0);
                        c3507s7.p(false);
                    }
                } else {
                    c3507s7.Q();
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f3449a = i11;
        this.f3450b = obj;
        this.f3451c = obj2;
        this.f3452d = obj3;
    }

    public /* synthetic */ i(Object obj, Object obj2, Function0 function0, int i10) {
        this.f3449a = i10;
        this.f3450b = obj;
        this.f3452d = obj2;
        this.f3451c = function0;
    }
}
