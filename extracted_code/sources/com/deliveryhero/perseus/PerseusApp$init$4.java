package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.deliveryhero.perseus.di.TelemetryModule;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$init$4", f = "PerseusApp.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusApp$init$4 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $telemetryCompletionHandler;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PerseusApp$init$4(Function1<? super Throwable, Unit> function1, Continuation<? super PerseusApp$init$4> continuation) {
        super(1, continuation);
        this.$telemetryCompletionHandler = function1;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusApp$init$4(this.$telemetryCompletionHandler, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        TelemetryModule telemetryModule = TelemetryModule.INSTANCE;
        telemetryModule.setCompletionHandler(this.$telemetryCompletionHandler);
        telemetryModule.getScheduler().schedule(0L);
        PerseusAppComponent.INSTANCE.setInitializationDone(true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusApp$init$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
