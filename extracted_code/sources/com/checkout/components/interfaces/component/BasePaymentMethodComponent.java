package com.checkout.components.interfaces.component;

import G8.o;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/checkout/components/interfaces/component/BasePaymentMethodComponent;", "Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "LG8/o;", "componentCallback", "<init>", "(LG8/o;)V", "LG8/o;", "getComponentCallback", "()LG8/o;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class BasePaymentMethodComponent implements PaymentMethodComponent {
    public static final int $stable = 8;
    private final o componentCallback;

    public BasePaymentMethodComponent(o componentCallback) {
        Intrinsics.d(componentCallback, "componentCallback");
        this.componentCallback = componentCallback;
    }

    public final o getComponentCallback() {
        return this.componentCallback;
    }
}
