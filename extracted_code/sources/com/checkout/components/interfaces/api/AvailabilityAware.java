package com.checkout.components.interfaces.api;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/api/AvailabilityAware;", "Lcom/checkout/components/interfaces/api/BaseComponent;", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface AvailabilityAware extends BaseComponent {
    Object isAvailable(Continuation<? super Boolean> continuation);
}
