package com.deliveryhero.perseus.di;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.config.PerseusConfigProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/deliveryhero/perseus/PerseusParamsConfig;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.TelemetryModule$runTelemetryUseCase$2$1", f = "TelemetryModule.kt", l = {13}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class TelemetryModule$runTelemetryUseCase$2$1 extends i implements Function1<Continuation<? super PerseusParamsConfig>, Object> {
    int label;

    public TelemetryModule$runTelemetryUseCase$2$1(Continuation<? super TelemetryModule$runTelemetryUseCase$2$1> continuation) {
        super(1, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TelemetryModule$runTelemetryUseCase$2$1(continuation);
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
        PerseusConfigProvider perseusConfigProvider = CoreModule.INSTANCE.getPerseusConfigProvider();
        this.label = 1;
        Object config = perseusConfigProvider.getConfig(this);
        return config == coroutine_suspended ? coroutine_suspended : config;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PerseusParamsConfig> continuation) {
        return ((TelemetryModule$runTelemetryUseCase$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
