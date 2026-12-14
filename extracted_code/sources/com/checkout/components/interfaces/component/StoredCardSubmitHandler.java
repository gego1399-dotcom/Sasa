package com.checkout.components.interfaces.component;

import G8.x;
import com.checkout.components.interfaces.api.TokenizableComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bg\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012J<\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH¦@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tH¦@¢\u0006\u0004\b\u0010\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/StoredCardSubmitHandler;", "", "", "instrumentReference", "bin", "Lcom/checkout/components/interfaces/api/TokenizableComponent;", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeResult;", "cvvComponent", "consumerAuthorization", "", "submitPayment", "(Ljava/lang/String;Ljava/lang/String;Lcom/checkout/components/interfaces/api/TokenizableComponent;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitNewCard", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenizeNewCard", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showNewCardFormErrors", "Companion", "G8/x", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface StoredCardSubmitHandler {
    public static final x Companion = x.f5672a;

    static /* synthetic */ Object submitNewCard$default(StoredCardSubmitHandler storedCardSubmitHandler, String str, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitNewCard");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return storedCardSubmitHandler.submitNewCard(str, continuation);
    }

    Object showNewCardFormErrors(Continuation<? super Unit> continuation);

    Object submitNewCard(String str, Continuation<? super Unit> continuation);

    Object submitPayment(String str, String str2, TokenizableComponent<CardCvvTokenizeResult> tokenizableComponent, String str3, Continuation<? super Unit> continuation);

    Object tokenizeNewCard(Continuation<? super Unit> continuation);
}
