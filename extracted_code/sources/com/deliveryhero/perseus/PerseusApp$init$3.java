package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import O4.EnumC0646m;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.di.HitsModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.utils.BackoffTimer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$init$3", f = "PerseusApp.kt", l = {120}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusApp$init$3 extends i implements Function1<Continuation<? super Unit>, Object> {
    int label;

    public PerseusApp$init$3(Continuation<? super PerseusApp$init$3> continuation) {
        super(1, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusApp$init$3(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            BackoffTimer.Companion companion = BackoffTimer.INSTANCE;
            PerseusLogger perseusLogger = LoggerModule.INSTANCE.getPerseusLogger();
            PerseusConfigLocalDataStoreImpl perseusConfigLocalDataStore = DataModule.INSTANCE.getPerseusConfigLocalDataStore();
            this.label = 1;
            obj = companion.getInstance$perseus_release(perseusLogger, perseusConfigLocalDataStore, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        HitsModule hitsModule = HitsModule.INSTANCE;
        hitsModule.getWorkerStarter().startWorker(((BackoffTimer) obj).getCurrentDelay(), EnumC0646m.f11138d);
        hitsModule.getWorkerStarter().startPeriodicWorker();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusApp$init$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
