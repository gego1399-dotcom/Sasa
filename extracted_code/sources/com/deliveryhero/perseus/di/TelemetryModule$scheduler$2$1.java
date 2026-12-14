package com.deliveryhero.perseus.di;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.hits.usecase.RunTelemetryUseCase;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/deliveryhero/perseus/hits/usecase/RunTelemetryUseCase$TelemetryExecutionResult;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.TelemetryModule$scheduler$2$1", f = "TelemetryModule.kt", l = {BuildConfig.TARGET_SDK_VERSION}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class TelemetryModule$scheduler$2$1 extends i implements Function1<Continuation<? super RunTelemetryUseCase.TelemetryExecutionResult>, Object> {
    int label;

    public TelemetryModule$scheduler$2$1(Continuation<? super TelemetryModule$scheduler$2$1> continuation) {
        super(1, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TelemetryModule$scheduler$2$1(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        RunTelemetryUseCase runTelemetryUseCase = TelemetryModule.INSTANCE.getRunTelemetryUseCase();
        this.label = 1;
        Object run = runTelemetryUseCase.run(this);
        return run == coroutine_suspended ? coroutine_suspended : run;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super RunTelemetryUseCase.TelemetryExecutionResult> continuation) {
        return ((TelemetryModule$scheduler$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
