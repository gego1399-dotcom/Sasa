package com.checkout.components.interfaces.model.extensions;

import com.checkout.components.interfaces.model.PaymentState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¨\u0006\u0003"}, d2 = {"isInProgressOrCompleted", "", "Lcom/checkout/components/interfaces/model/PaymentState;", "interfaces_standardRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentStateExtensionsKt {
    public static final boolean isInProgressOrCompleted(PaymentState paymentState) {
        Intrinsics.d(paymentState, "<this>");
        return (paymentState instanceof PaymentState.InProgress) || (paymentState instanceof PaymentState.Completed);
    }
}
