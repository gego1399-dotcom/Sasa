package I9;

import A.B;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.rememberme.di.DiComponent;
import com.talabat.R;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import q1.s;
import s9.AbstractC4795d;
import s9.C4793b;
import s9.C4794c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.InterfaceC4837r;
import u8.C4910c;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7660a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7661b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7662c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f7666g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f7667h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f7668i;

    public /* synthetic */ h(K8.b bVar, K8.c cVar, C4430a c4430a, String str, String str2, G8.o oVar, PaymentMethodComponent paymentMethodComponent, Function1 function1) {
        this.f7661b = bVar;
        this.f7662c = cVar;
        this.f7663d = c4430a;
        this.f7664e = str;
        this.f7665f = str2;
        this.f7666g = oVar;
        this.f7667h = paymentMethodComponent;
        this.f7668i = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        switch (this.f7660a) {
            case 0:
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) this.f7661b;
                DiComponent diComponent = (DiComponent) this.f7662c;
                P9.l lVar = (P9.l) this.f7663d;
                Function2 function2 = (Function2) this.f7664e;
                Kj.o oVar = (Kj.o) this.f7666g;
                Function2 function22 = (Function2) this.f7665f;
                Function0 function0 = (Function0) this.f7667h;
                Function0 function02 = (Function0) this.f7668i;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    InterfaceC4837r d7 = androidx.compose.animation.c.a(interfaceC4837r, null, 3).d(androidx.compose.foundation.layout.c.f20741b);
                    C0475s a2 = I.r.a(AbstractC0467j.g(16), C4822c.n, c3507s, 54);
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l10 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
                    C0876k c0876k = InterfaceC0877l.f14859d0;
                    c0876k.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C0872i d8 = q1.q.d(c0876k, c3507s, a2, c3507s, l10);
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        s.b(hashCode, c3507s, hashCode, d8);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    Zl.b.f(diComponent, lVar, function2, oVar, function22, function0, function02, c3507s, 0);
                    B9.c styleProvider = diComponent.styleProvider();
                    Mj.a.h(styleProvider.b(styleProvider.f1696a.a(R.string.cko_remember_me_without_saved_method)), com.checkout.components.rememberme.model.a.INSTANCE, lVar, c3507s, 48);
                    c3507s.p(true);
                } else {
                    c3507s.Q();
                }
                return Unit.INSTANCE;
            default:
                K8.b bVar = (K8.b) this.f7661b;
                K8.c cVar = (K8.c) this.f7662c;
                C4430a c4430a = (C4430a) this.f7663d;
                String str2 = (String) this.f7664e;
                String str3 = (String) this.f7665f;
                G8.o oVar2 = (G8.o) this.f7666g;
                PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) this.f7667h;
                Function1 function1 = (Function1) this.f7668i;
                AbstractC4795d result = (AbstractC4795d) obj;
                String errorStack = (String) obj2;
                Intrinsics.d(result, "result");
                Intrinsics.d(errorStack, "errorStack");
                String str4 = bVar.f9098c.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String();
                if (result instanceof C4794c) {
                    K8.e eVar = K8.e.f9106d;
                    c4430a.getClass();
                    ((C4910c) cVar).i(eVar, new K8.f(str4, str4, str3, null, str2, "succeeded", 72));
                    Function2 function23 = oVar2.f5629d;
                    if (function23 != null) {
                        function23.invoke(paymentMethodComponent, str2);
                    }
                    function1.invoke(q9.g.f54333a);
                } else {
                    if (!(result instanceof C4793b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    K8.e eVar2 = K8.e.f9106d;
                    c4430a.getClass();
                    K8.f fVar = new K8.f(str4, str4, str3, null, str2, "failed", 72);
                    C4910c c4910c = (C4910c) cVar;
                    c4910c.i(eVar2, fVar);
                    CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.PAYMENT_REQUEST_DECLINED;
                    String str5 = ((C4793b) result).f54859a;
                    if (str5 == null || (str = B.m("Payment was declined. Decline reason: ", str5, ".")) == null) {
                        str = "Payment was declined";
                    }
                    CheckoutError.PaymentMethod paymentMethod = new CheckoutError.PaymentMethod(str, checkoutErrorCode, com.checkout.components.interfaces.error.a.e(bVar, str2));
                    K8.c.b(c4910c, paymentMethod, errorStack, 4);
                    Function2 function24 = oVar2.f5630e;
                    if (function24 != null) {
                        function24.invoke(paymentMethodComponent, paymentMethod);
                    }
                    function1.invoke(new q9.f(str5));
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ h(InterfaceC4837r interfaceC4837r, DiComponent diComponent, P9.l lVar, Function2 function2, Kj.o oVar, Function2 function22, Function0 function0, Function0 function02) {
        this.f7661b = interfaceC4837r;
        this.f7662c = diComponent;
        this.f7663d = lVar;
        this.f7664e = function2;
        this.f7666g = oVar;
        this.f7665f = function22;
        this.f7667h = function0;
        this.f7668i = function02;
    }
}
