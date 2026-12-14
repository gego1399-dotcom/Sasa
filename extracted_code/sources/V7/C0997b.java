package V7;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.error.CheckoutError;
import com.google.android.gms.internal.auth.AbstractC2093y;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: V7.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0997b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f16826j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ W7.z f16827k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ PaymentMethodComponent f16828l;
    public final /* synthetic */ G8.o m;
    public final /* synthetic */ CheckoutError n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0997b(W7.z zVar, G8.o oVar, PaymentMethodComponent paymentMethodComponent, CheckoutError checkoutError, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.f16826j = z5;
        this.f16827k = zVar;
        this.f16828l = paymentMethodComponent;
        this.m = oVar;
        this.n = checkoutError;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0997b(this.f16827k, this.m, this.f16828l, this.n, this.f16826j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0997b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        boolean z5 = this.f16826j;
        PaymentMethodComponent paymentMethodComponent = this.f16828l;
        if (z5) {
            this.f16827k.f17755f.invoke(paymentMethodComponent.getName().getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String());
        }
        Function2 function2 = this.m.f5630e;
        if (function2 == null) {
            return null;
        }
        function2.invoke(paymentMethodComponent, AbstractC2093y.E(this.n, paymentMethodComponent.getName()));
        return Unit.INSTANCE;
    }
}
