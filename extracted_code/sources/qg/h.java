package Qg;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import dl.G;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f12932j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ PaymentMethodComponent f12933k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ i f12934l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(PaymentMethodComponent paymentMethodComponent, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f12933k = paymentMethodComponent;
        this.f12934l = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f12933k, this.f12934l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f12932j;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                PaymentMethodComponent paymentMethodComponent = this.f12933k;
                this.f12932j = 1;
                if (paymentMethodComponent.tokenize(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
        } catch (Exception e10) {
            this.f12934l.c("onFlowError", y.q(new Pair("code", "tokenizationFailure"), new Pair("message", e10.getMessage())));
        }
        return Unit.INSTANCE;
    }
}
