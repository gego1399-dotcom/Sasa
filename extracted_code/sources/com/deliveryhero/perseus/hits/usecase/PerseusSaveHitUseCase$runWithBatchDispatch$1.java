package com.deliveryhero.perseus.hits.usecase;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase", f = "PerseusSaveHitUseCase.kt", l = {88, 94, 102}, m = "runWithBatchDispatch", v = 1)
/* loaded from: classes.dex */
public final class PerseusSaveHitUseCase$runWithBatchDispatch$1 extends c {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusSaveHitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusSaveHitUseCase$runWithBatchDispatch$1(PerseusSaveHitUseCase perseusSaveHitUseCase, Continuation<? super PerseusSaveHitUseCase$runWithBatchDispatch$1> continuation) {
        super(continuation);
        this.this$0 = perseusSaveHitUseCase;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object runWithBatchDispatch;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        runWithBatchDispatch = this.this$0.runWithBatchDispatch(null, this);
        return runWithBatchDispatch;
    }
}
