package com.deliveryhero.perseus.di;

import com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback;
import com.deliveryhero.perseus.hits.WorkerStarter;
import com.deliveryhero.perseus.hits.WorkerStarterImpl;
import com.deliveryhero.perseus.hits.usecase.DeleteStaleEventsUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/deliveryhero/perseus/di/HitsModule;", "", "<init>", "()V", "callback", "Lcom/deliveryhero/perseus/hits/PerseusWorkFinishedCallback;", "perseusWorkFinishedCallback", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workerStarter", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "getWorkerStarter", "()Lcom/deliveryhero/perseus/hits/WorkerStarter;", "setWorkerStarter", "(Lcom/deliveryhero/perseus/hits/WorkerStarter;)V", "getPerseusSaveHitUseCase", "Lcom/deliveryhero/perseus/hits/usecase/PerseusSaveHitUseCase;", "perseusSendHitUseCase", "Lcom/deliveryhero/perseus/hits/usecase/PerseusSendHitUseCase;", "getHitsUseCase", "Lcom/deliveryhero/perseus/hits/usecase/GetHitsUseCase;", "getDeleteStaleEventsUseCase", "Lcom/deliveryhero/perseus/hits/usecase/DeleteStaleEventsUseCase;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitsModule {
    private static PerseusWorkFinishedCallback callback;
    public static final HitsModule INSTANCE = new HitsModule();
    private static WorkerStarter workerStarter = new WorkerStarterImpl(DataModule.INSTANCE.getWorkManager());

    private HitsModule() {
    }

    public final DeleteStaleEventsUseCase getDeleteStaleEventsUseCase() {
        return new DeleteStaleEventsUseCase(DataModule.INSTANCE.getPerseusHitsLocalDataStore());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getHitsUseCase(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.hits.usecase.GetHitsUseCase> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.di.HitsModule$getHitsUseCase$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.di.HitsModule$getHitsUseCase$1 r0 = (com.deliveryhero.perseus.di.HitsModule$getHitsUseCase$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.HitsModule$getHitsUseCase$1 r0 = new com.deliveryhero.perseus.di.HitsModule$getHitsUseCase$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.deliveryhero.perseus.di.DataModule r5 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            r0.label = r3
            java.lang.Object r5 = r5.perseusHitsRepository(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.deliveryhero.perseus.repository.PerseusHitsRepository r5 = (com.deliveryhero.perseus.repository.PerseusHitsRepository) r5
            com.deliveryhero.perseus.hits.usecase.GetHitsUseCase r0 = new com.deliveryhero.perseus.hits.usecase.GetHitsUseCase
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.HitsModule.getHitsUseCase(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPerseusSaveHitUseCase(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.di.HitsModule$getPerseusSaveHitUseCase$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.di.HitsModule$getPerseusSaveHitUseCase$1 r0 = (com.deliveryhero.perseus.di.HitsModule$getPerseusSaveHitUseCase$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.HitsModule$getPerseusSaveHitUseCase$1 r0 = new com.deliveryhero.perseus.di.HitsModule$getPerseusSaveHitUseCase$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)
            goto L3f
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L31:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.di.DataModule r8 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            r0.label = r3
            java.lang.Object r8 = r8.perseusHitsRepository(r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            r1 = r8
            com.deliveryhero.perseus.repository.PerseusHitsRepository r1 = (com.deliveryhero.perseus.repository.PerseusHitsRepository) r1
            com.deliveryhero.perseus.di.DataModule r8 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl r3 = r8.getPerseusConfigLocalDataStore()
            com.deliveryhero.perseus.hits.WorkerStarter r4 = com.deliveryhero.perseus.di.HitsModule.workerStarter
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r5 = r0.getPerseusLogger()
            com.deliveryhero.perseus.di.CoreModule r0 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            dl.C r6 = r0.getScheduler()
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl r2 = r8.getPerseusHitsRequestProvider()
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r0 = new com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.HitsModule.getPerseusSaveHitUseCase(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final WorkerStarter getWorkerStarter() {
        return workerStarter;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perseusSendHitUseCase(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.di.HitsModule$perseusSendHitUseCase$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.di.HitsModule$perseusSendHitUseCase$1 r0 = (com.deliveryhero.perseus.di.HitsModule$perseusSendHitUseCase$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.HitsModule$perseusSendHitUseCase$1 r0 = new com.deliveryhero.perseus.di.HitsModule$perseusSendHitUseCase$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.deliveryhero.perseus.di.DataModule r5 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            r0.label = r3
            java.lang.Object r5 = r5.perseusHitsRepository(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.deliveryhero.perseus.repository.PerseusHitsRepository r5 = (com.deliveryhero.perseus.repository.PerseusHitsRepository) r5
            com.deliveryhero.perseus.di.DataModule r0 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl r0 = r0.getPerseusHitsRequestProvider()
            com.deliveryhero.perseus.di.CoreModule r1 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            dl.C r1 = r1.getScheduler()
            com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase r2 = new com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase
            r2.<init>(r5, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.HitsModule.perseusSendHitUseCase(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perseusWorkFinishedCallback(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.di.HitsModule$perseusWorkFinishedCallback$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.di.HitsModule$perseusWorkFinishedCallback$1 r0 = (com.deliveryhero.perseus.di.HitsModule$perseusWorkFinishedCallback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.HitsModule$perseusWorkFinishedCallback$1 r0 = new com.deliveryhero.perseus.di.HitsModule$perseusWorkFinishedCallback$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback r5 = com.deliveryhero.perseus.di.HitsModule.callback
            if (r5 == 0) goto L42
            if (r5 == 0) goto L3b
            return r5
        L3b:
            java.lang.String r5 = "callback"
            kotlin.jvm.internal.Intrinsics.k(r5)
            r5 = 0
            throw r5
        L42:
            com.deliveryhero.perseus.di.DataModule r5 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            r0.label = r3
            java.lang.Object r5 = r5.perseusHitsRepository(r0)
            if (r5 != r1) goto L4d
            return r1
        L4d:
            com.deliveryhero.perseus.repository.PerseusHitsRepository r5 = (com.deliveryhero.perseus.repository.PerseusHitsRepository) r5
            com.deliveryhero.perseus.di.LoggerModule r0 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r0.getPerseusLogger()
            com.deliveryhero.perseus.hits.WorkerStarter r1 = com.deliveryhero.perseus.di.HitsModule.workerStarter
            com.deliveryhero.perseus.di.DataModule r2 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl r2 = r2.getPerseusConfigLocalDataStore()
            com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback r3 = new com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback
            r3.<init>(r5, r1, r0, r2)
            com.deliveryhero.perseus.di.HitsModule.callback = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.HitsModule.perseusWorkFinishedCallback(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setWorkerStarter(WorkerStarter workerStarter2) {
        Intrinsics.d(workerStarter2, "<set-?>");
        workerStarter = workerStarter2;
    }
}
