package com.deliveryhero.perseus.hits.usecase;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase", f = "RunTelemetryUseCase.kt", l = {21, 23}, m = "run", v = 1)
/* loaded from: classes.dex */
public final class RunTelemetryUseCase$run$1 extends c {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunTelemetryUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunTelemetryUseCase$run$1(RunTelemetryUseCase runTelemetryUseCase, Continuation<? super RunTelemetryUseCase$run$1> continuation) {
        super(continuation);
        this.this$0 = runTelemetryUseCase;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.run(this);
    }
}
