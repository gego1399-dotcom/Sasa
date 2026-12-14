package com.checkout.components.interfaces.component;

import G8.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\bJ\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦B¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/CardCvvTokenizeHandler;", "", "", "cvv", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeResult;", "invoke", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "G8/k", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface CardCvvTokenizeHandler {
    public static final k Companion = k.f5611a;

    Object invoke(String str, Continuation<? super CardCvvTokenizeResult> continuation);
}
