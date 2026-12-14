package com.checkout.components.interfaces.component;

import G8.s;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/PaymentMethodComponentFactory;", "Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "T", "", "LG8/s;", "config", "create", "(LG8/s;)Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface PaymentMethodComponentFactory<T extends PaymentMethodComponent> {
    T create(s config);
}
