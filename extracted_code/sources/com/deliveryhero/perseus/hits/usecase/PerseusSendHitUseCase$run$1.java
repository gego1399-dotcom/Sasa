package com.deliveryhero.perseus.hits.usecase;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase", f = "PerseusSendHitUseCase.kt", l = {16, 17}, m = "run", v = 1)
/* loaded from: classes.dex */
public final class PerseusSendHitUseCase$run$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusSendHitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusSendHitUseCase$run$1(PerseusSendHitUseCase perseusSendHitUseCase, Continuation<? super PerseusSendHitUseCase$run$1> continuation) {
        super(continuation);
        this.this$0 = perseusSendHitUseCase;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.run(null, this);
    }
}
