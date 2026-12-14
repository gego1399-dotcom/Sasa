package V7;

import com.checkout.components.rememberme.CheckoutRememberMe;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: V7.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1009n extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16860j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CheckoutRememberMe f16861k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1009n(CheckoutRememberMe checkoutRememberMe, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16860j = i10;
        this.f16861k = checkoutRememberMe;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16860j) {
            case 0:
                return new C1009n(this.f16861k, continuation, 0);
            default:
                return new C1009n(this.f16861k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16860j) {
            case 0:
                return new C1009n(this.f16861k, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new C1009n(this.f16861k, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f16860j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                return Boolean.valueOf(this.f16861k.isCustomerInfoValid());
            default:
                ResultKt.a(obj);
                CheckoutRememberMe checkoutRememberMe = this.f16861k;
                return Boolean.valueOf(!checkoutRememberMe.isSaveCardChecked() || checkoutRememberMe.isCustomerInfoValid());
        }
    }
}
