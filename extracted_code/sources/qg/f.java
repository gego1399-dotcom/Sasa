package Qg;

import G8.n;
import G8.p;
import com.checkout.components.core.CheckoutComponentsFactory;
import com.checkout.components.interfaces.api.CheckoutComponents;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.PaymentMethodName;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f12926j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ n f12927k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p f12928l;
    public final /* synthetic */ i m;
    public final /* synthetic */ io.flutter.plugin.common.a n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, p pVar, i iVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f12927k = nVar;
        this.f12928l = pVar;
        this.m = iVar;
        this.n = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f12927k, this.f12928l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f12926j;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                CheckoutComponentsFactory checkoutComponentsFactory = new CheckoutComponentsFactory(this.f12927k);
                this.f12926j = 1;
                obj = checkoutComponentsFactory.create(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            CheckoutComponents checkoutComponents = (CheckoutComponents) obj;
            PaymentMethodComponent create = checkoutComponents.create(PaymentMethodName.INSTANCE.getCard(), this.f12928l);
            this.m.f12938d = checkoutComponents;
            this.m.f12939e = create;
            this.n.success(null);
        } catch (Exception e10) {
            this.m.f12939e = null;
            io.flutter.plugin.common.a aVar = this.n;
            String message = e10.getMessage();
            if (message == null) {
                message = "Flow session init failed";
            }
            aVar.error("sessionInit", message, null);
        }
        return Unit.INSTANCE;
    }
}
