package com.checkout.components.interfaces.api;

import com.checkout.components.interfaces.model.UpdateDetails;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003J\u000e\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/api/PaymentMethodComponent;", "Lcom/checkout/components/interfaces/api/AvailabilityAware;", "Lcom/checkout/components/interfaces/api/Validatable;", "Lcom/checkout/components/interfaces/api/Tokenizable;", "", "submit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPayButtonRequired", "", "update", "updateDetails", "Lcom/checkout/components/interfaces/model/UpdateDetails;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface PaymentMethodComponent extends AvailabilityAware, Validatable, Tokenizable<Unit> {
    default boolean isPayButtonRequired() {
        return true;
    }

    Object submit(Continuation<? super Unit> continuation);

    void update(UpdateDetails updateDetails);
}
