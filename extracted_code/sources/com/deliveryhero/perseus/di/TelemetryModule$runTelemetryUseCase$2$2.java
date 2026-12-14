package com.deliveryhero.perseus.di;

import Bj.h;
import Cj.e;
import Cj.i;
import Kj.n;
import com.deliveryhero.perseus.hits.usecase.DeleteStaleEventsUseCase;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "currentTime", "Ljava/util/Calendar;", "retentionTime"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.TelemetryModule$runTelemetryUseCase$2$2", f = "TelemetryModule.kt", l = {17}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class TelemetryModule$runTelemetryUseCase$2$2 extends i implements n {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    public TelemetryModule$runTelemetryUseCase$2$2(Continuation<? super TelemetryModule$runTelemetryUseCase$2$2> continuation) {
        super(3, continuation);
    }

    @Override // Kj.n
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((Calendar) obj, ((Number) obj2).intValue(), (Continuation<? super Integer>) obj3);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Calendar calendar = (Calendar) this.L$0;
        int i10 = this.I$0;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        DeleteStaleEventsUseCase deleteStaleEventsUseCase = PerseusAppComponent.INSTANCE.getDeleteStaleEventsUseCase();
        this.L$0 = null;
        this.I$0 = i10;
        this.label = 1;
        Object deleteStaleEvents = deleteStaleEventsUseCase.deleteStaleEvents(calendar, i10, this);
        return deleteStaleEvents == coroutine_suspended ? coroutine_suspended : deleteStaleEvents;
    }

    public final Object invoke(Calendar calendar, int i10, Continuation<? super Integer> continuation) {
        TelemetryModule$runTelemetryUseCase$2$2 telemetryModule$runTelemetryUseCase$2$2 = new TelemetryModule$runTelemetryUseCase$2$2(continuation);
        telemetryModule$runTelemetryUseCase$2$2.L$0 = calendar;
        telemetryModule$runTelemetryUseCase$2$2.I$0 = i10;
        return telemetryModule$runTelemetryUseCase$2$2.invokeSuspend(Unit.INSTANCE);
    }
}
