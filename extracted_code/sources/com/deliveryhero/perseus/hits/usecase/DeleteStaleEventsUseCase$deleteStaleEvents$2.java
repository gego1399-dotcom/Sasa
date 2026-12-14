package com.deliveryhero.perseus.hits.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import dl.G;
import java.util.Calendar;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)I"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.usecase.DeleteStaleEventsUseCase$deleteStaleEvents$2", f = "DeleteStaleEventsUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class DeleteStaleEventsUseCase$deleteStaleEvents$2 extends i implements Function2 {
    final /* synthetic */ Calendar $currentTime;
    final /* synthetic */ int $retentionTime;
    int label;
    final /* synthetic */ DeleteStaleEventsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteStaleEventsUseCase$deleteStaleEvents$2(Calendar calendar, int i10, DeleteStaleEventsUseCase deleteStaleEventsUseCase, Continuation<? super DeleteStaleEventsUseCase$deleteStaleEvents$2> continuation) {
        super(2, continuation);
        this.$currentTime = calendar;
        this.$retentionTime = i10;
        this.this$0 = deleteStaleEventsUseCase;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteStaleEventsUseCase$deleteStaleEvents$2(this.$currentTime, this.$retentionTime, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Integer> continuation) {
        return ((DeleteStaleEventsUseCase$deleteStaleEvents$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10;
        PerseusHitsLocalDataStore perseusHitsLocalDataStore;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        try {
            Object clone = this.$currentTime.clone();
            Intrinsics.b(clone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar = (Calendar) clone;
            calendar.add(5, this.$retentionTime * (-1));
            long timeInMillis = calendar.getTimeInMillis();
            perseusHitsLocalDataStore = this.this$0.localDataStore;
            i10 = perseusHitsLocalDataStore.deleteEventsOlderThan(timeInMillis);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Error deleting stale events", e11, false, 4, null);
            i10 = 0;
        }
        return new Integer(i10);
    }
}
