package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1", f = "PerseusConfigLocalDataStoreImpl.kt", l = {57}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ long $batchDispatchHitsDelay;
    int label;
    final /* synthetic */ PerseusConfigLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1(PerseusConfigLocalDataStoreImpl perseusConfigLocalDataStoreImpl, long j10, Continuation<? super PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1> continuation) {
        super(1, continuation);
        this.this$0 = perseusConfigLocalDataStoreImpl;
        this.$batchDispatchHitsDelay = j10;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1(this.this$0, this.$batchDispatchHitsDelay, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        LocalStorage localStorage;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            localStorage = this.this$0.localStorage;
            long j10 = this.$batchDispatchHitsDelay;
            this.label = 1;
            if (localStorage.putLong("batch_dispatch_hits_delay", j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
