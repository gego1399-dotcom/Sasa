package com.checkout.components.interfaces.api;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/api/Tokenizable;", "TResult", "Lcom/checkout/components/interfaces/api/BaseComponent;", "tokenize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface Tokenizable<TResult> extends BaseComponent {
    Object tokenize(Continuation<? super TResult> continuation);
}
