package com.checkout.components.interfaces.component;

import G8.i;
import com.checkout.components.interfaces.api.TokenizableComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\rJ7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/checkout/components/interfaces/component/CardCvvComponentFactory;", "", "", "globalScheme", "localScheme", "Lkotlin/Function0;", "", "onChange", "Lcom/checkout/components/interfaces/api/TokenizableComponent;", "Lcom/checkout/components/interfaces/component/CardCvvTokenizeResult;", "create", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/checkout/components/interfaces/api/TokenizableComponent;", "Companion", "G8/i", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface CardCvvComponentFactory {
    public static final i Companion = i.f5609a;

    TokenizableComponent<CardCvvTokenizeResult> create(String globalScheme, String localScheme, Function0<Unit> onChange);
}
