package V7;

import com.checkout.components.card.operations.network.model.ErrorResponse;
import com.checkout.components.card.operations.tokenisation.network.model.TokenRequest;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.CardTokenDetails;
import com.checkout.components.interfaces.model.ComponentResult;
import com.checkout.components.interfaces.model.PayRequestPayload;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.TokenDetailsResponse;
import de.C2959j;
import dl.W;
import kl.C4061e;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q8.AbstractC4648a;
import v7.C5028a;
import x7.C5191a;
import z7.AbstractC5402a;

/* renamed from: V7.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0998c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16829j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f16830k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f16831l;
    public Object m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16832o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f16833p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f16834q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0998c(ComponentResult.Success success, W7.k kVar, boolean z5, PaymentMethodComponent paymentMethodComponent, G8.o oVar, Continuation continuation) {
        super(2, continuation);
        this.n = success;
        this.f16832o = kVar;
        this.f16831l = z5;
        this.f16833p = paymentMethodComponent;
        this.f16834q = oVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f16829j) {
            case 0:
                return new C0998c((ComponentResult.Success) this.n, (W7.k) this.f16832o, this.f16831l, (PaymentMethodComponent) this.f16833p, (G8.o) this.f16834q, continuation);
            default:
                C0998c c0998c = new C0998c((C5028a) this.n, (A7.a) this.f16832o, (Gl.r) this.f16833p, (B7.a) this.f16834q, this.f16831l, continuation);
                c0998c.m = obj;
                return c0998c;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f16829j) {
        }
        return ((C0998c) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        CardTokenDetails cardTokenDetails;
        Object I10;
        Object bVar;
        int i10 = this.f16829j;
        Object obj2 = this.f16834q;
        Object obj3 = this.f16833p;
        Object obj4 = this.f16832o;
        Object obj5 = this.n;
        switch (i10) {
            case 0:
                G8.o oVar = (G8.o) obj2;
                PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) obj3;
                W7.k kVar = (W7.k) obj4;
                Lazy lazy = kVar.f17656I;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16830k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    cardTokenDetails = (CardTokenDetails) ((ComponentResult.Success) obj5).getValue();
                    C2959j c2959j = kVar.f17686s;
                    String token = cardTokenDetails.getToken();
                    this.m = cardTokenDetails;
                    this.f16830k = 1;
                    I10 = c2959j.I(token, this);
                    if (I10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2 && i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    cardTokenDetails = (CardTokenDetails) this.m;
                    ResultKt.a(obj);
                    I10 = obj;
                }
                String str = (String) I10;
                if (!this.f16831l) {
                    kVar.u(PaymentState.Default.INSTANCE, PaymentMethodName.INSTANCE.getCard().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
                    return Unit.INSTANCE;
                }
                String tokenReference = cardTokenDetails.getTokenReference();
                if (tokenReference != null) {
                    PayRequestPayload.RememberMe rememberMe = new PayRequestPayload.RememberMe(cardTokenDetails.getToken(), tokenReference, cardTokenDetails.getBin(), true, str, null, ((Boolean) lazy.getValue()).booleanValue() ? W7.k.h(kVar) : null);
                    this.m = cardTokenDetails;
                    this.f16830k = 2;
                    if (kVar.t(paymentMethodComponent, oVar, rememberMe, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    String h6 = W7.k.h(kVar);
                    if (!((Boolean) lazy.getValue()).booleanValue()) {
                        h6 = null;
                    }
                    PayRequestPayload.Card card = new PayRequestPayload.Card(cardTokenDetails, str, h6);
                    this.m = null;
                    this.f16830k = 3;
                    if (kVar.t(paymentMethodComponent, oVar, card, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            default:
                A7.a aVar = (A7.a) obj4;
                dl.G g8 = (dl.G) this.m;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16830k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    C5028a c5028a = (C5028a) obj5;
                    TokenRequest tokenRequest = aVar.f684a;
                    Gl.r rVar = (Gl.r) obj3;
                    this.m = g8;
                    this.f16830k = 1;
                    c5028a.getClass();
                    Gl.w wVar = AbstractC5402a.f59062a;
                    String str2 = c5028a.f56663a;
                    Ig.M m = c5028a.f56666d;
                    String json = m.a(TokenRequest.class).toJson(tokenRequest);
                    Intrinsics.c(json, "toJson(...)");
                    Gl.F k10 = A2.k.k(json, wVar);
                    Gl.C c2 = new Gl.C(0);
                    c2.o(str2);
                    c2.j("POST", k10);
                    if (rVar != null) {
                        c2.f5826d = rVar.r();
                    }
                    Gl.D b7 = c2.b();
                    Gl.A a2 = c5028a.f56665c;
                    Ig.r a10 = m.a(TokenDetailsResponse.class);
                    Ig.r a11 = m.a(ErrorResponse.class);
                    try {
                        Gl.I e10 = a2.b(b7).e();
                        try {
                            int i13 = e10.f5855d;
                            if (e10.b()) {
                                try {
                                    Gl.L l10 = e10.f5858g;
                                    if (l10 == null) {
                                        throw new IllegalStateException(("Response body is null with httpStatus=" + i13).toString());
                                    }
                                    Object fromJson = a10.fromJson(l10.c());
                                    if (fromJson == null) {
                                        throw new IllegalStateException(("JSON deserialization returned null for TokenDetailsResponse with httpStatus=" + i13).toString());
                                    }
                                    Intrinsics.checkNotNull(fromJson);
                                    bVar = new x7.e(fromJson, e10.f5857f);
                                } catch (Exception e11) {
                                    bVar = new C5191a(e11);
                                }
                            } else {
                                bVar = AbstractC4648a.b(e10, a11);
                            }
                            e10.close();
                        } finally {
                        }
                    } catch (Throwable th2) {
                        bVar = new x7.b(th2);
                    }
                    if (bVar == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    bVar = obj;
                }
                x7.f fVar = (x7.f) bVar;
                C4061e c4061e = W.f42970a;
                dl.J.x(g8, il.o.f47249a, null, new B7.b(fVar, (B7.a) obj2, aVar, this.f16831l, (C5028a) obj5, null), 2);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0998c(C5028a c5028a, A7.a aVar, Gl.r rVar, B7.a aVar2, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.n = c5028a;
        this.f16832o = aVar;
        this.f16833p = rVar;
        this.f16834q = aVar2;
        this.f16831l = z5;
    }
}
