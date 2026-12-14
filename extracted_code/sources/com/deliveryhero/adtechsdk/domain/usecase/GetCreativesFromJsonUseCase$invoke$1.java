package com.deliveryhero.adtechsdk.domain.usecase;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase", f = "GetCreativesFromJsonUseCase.kt", l = {20}, m = "invoke")
/* loaded from: classes3.dex */
public final class GetCreativesFromJsonUseCase$invoke$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCreativesFromJsonUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCreativesFromJsonUseCase$invoke$1(GetCreativesFromJsonUseCase getCreativesFromJsonUseCase, Continuation<? super GetCreativesFromJsonUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getCreativesFromJsonUseCase;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.invoke(null, null, this);
    }
}
