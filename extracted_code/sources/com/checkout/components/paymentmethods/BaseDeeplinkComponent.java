package com.checkout.components.paymentmethods;

import G8.o;
import G8.s;
import T0.C0929t0;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.component.BasePaymentMethodComponent;
import com.checkout.components.interfaces.error.a;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.UpdateDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import m7.e;
import p0.C4557b;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/checkout/components/paymentmethods/BaseDeeplinkComponent;", "Lcom/checkout/components/interfaces/component/BasePaymentMethodComponent;", "LG8/s;", "config", "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "paymentMethodName", "<init>", "(LG8/s;Lcom/checkout/components/interfaces/model/PaymentMethodName;)V", "", "submit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenize", "", "isValid", "isAvailable", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "updateDetails", "update", "(Lcom/checkout/components/interfaces/model/UpdateDetails;)V", "Landroid/view/View;", "container", "provideView", "(Landroid/view/View;)Landroid/view/View;", "p", "LG8/s;", "getConfig", "()LG8/s;", "Lcom/checkout/components/interfaces/model/ComponentName;", "b", "Lcom/checkout/components/interfaces/model/ComponentName;", "getName", "()Lcom/checkout/components/interfaces/model/ComponentName;", "name", "payment-methods-core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseDeeplinkComponent extends BasePaymentMethodComponent {
    public static final int $stable = 8;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final s config;

    /* renamed from: q, reason: collision with root package name */
    public final PaymentMethodName f26317q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDeeplinkComponent(s config, PaymentMethodName paymentMethodName) {
        super(o.f5625j);
        Intrinsics.d(config, "config");
        Intrinsics.d(paymentMethodName, "paymentMethodName");
        o oVar = o.f5625j;
        this.config = config;
        this.f26317q = paymentMethodName;
    }

    public final s getConfig() {
        return this.config;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public ComponentName getName() {
        return this.f26317q;
    }

    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    public Object isAvailable(Continuation<? super Boolean> continuation) {
        return Boolean.TRUE;
    }

    @Override // com.checkout.components.interfaces.api.Validatable
    public Object isValid(Continuation<? super Boolean> continuation) {
        return Boolean.TRUE;
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 111239387, new e(3, this)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public Object submit(Continuation<? super Unit> continuation) {
        s sVar = this.config;
        sVar.f5657l.onError(this, a.d(sVar.f5653h));
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.Tokenizable
    public Object tokenize(Continuation<? super Unit> continuation) {
        s sVar = this.config;
        sVar.f5657l.onError(this, a.d(sVar.f5653h));
        return Unit.INSTANCE;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
        s sVar = this.config;
        sVar.f5657l.onError(this, a.d(sVar.f5653h));
    }
}
