package com.deliveryhero.perseus.hits;

import O4.t;
import O4.w;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.InterfaceC4450a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ&\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0015\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bH\u0097@¢\u0006\u0004\b\u0017\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/deliveryhero/perseus/hits/PerseusWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LO4/w;", "triggerJob", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "hits", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "response", "", "onSuccess", "(Ljava/util/List;Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", UiComponentContainer.RESULT_ERROR, "onError", "(Ljava/util/List;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusWorker extends CoroutineWorker {
    public static final String PERIODIC_WORKER_NAME = "perseus_periodic_worker";
    public static final String WORKER_NAME = "perseus_worker";
    private static final InterfaceC4450a dispatchMutex = AbstractC4453d.a();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusWorker(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.d(appContext, "appContext");
        Intrinsics.d(workerParams, "workerParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0141, code lost:
    
        if (((com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback) r1).onWorkFinished(r0, r2, r8) != r9) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0143, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0128, code lost:
    
        if (r1 == r9) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onError(java.util.List<com.deliveryhero.perseus.data.local.db.entity.HitEvent> r26, java.lang.Throwable r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.PerseusWorker.onError(java.util.List, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if (((com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback) r15).onWorkFinished(r13, r14, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0088, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r15 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSuccess(java.util.List<com.deliveryhero.perseus.data.local.db.entity.HitEvent> r13, com.deliveryhero.perseus.data.remote.api.model.HitsResponse r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.deliveryhero.perseus.hits.PerseusWorker$onSuccess$1
            if (r0 == 0) goto L13
            r0 = r15
            com.deliveryhero.perseus.hits.PerseusWorker$onSuccess$1 r0 = (com.deliveryhero.perseus.hits.PerseusWorker$onSuccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.PerseusWorker$onSuccess$1 r0 = new com.deliveryhero.perseus.hits.PerseusWorker$onSuccess$1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r13 = r0.L$1
            com.deliveryhero.perseus.data.remote.api.model.HitsResponse r13 = (com.deliveryhero.perseus.data.remote.api.model.HitsResponse) r13
            java.lang.Object r13 = r0.L$0
            java.util.List r13 = (java.util.List) r13
            kotlin.ResultKt.a(r15)
            goto L89
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3d:
            java.lang.Object r13 = r0.L$1
            com.deliveryhero.perseus.data.remote.api.model.HitsResponse r13 = (com.deliveryhero.perseus.data.remote.api.model.HitsResponse) r13
            java.lang.Object r13 = r0.L$0
            java.util.List r13 = (java.util.List) r13
            kotlin.ResultKt.a(r15)
            goto L72
        L49:
            kotlin.ResultKt.a(r15)
            com.deliveryhero.perseus.di.LoggerModule r15 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r6 = r15.getPerseusLogger()
            java.lang.String r14 = r14.getStatus()
            java.lang.String r15 = "Send hit to remote: Response "
            java.lang.String r7 = Rh.C.p(r15, r14)
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.i$default(r6, r7, r8, r9, r10, r11)
            com.deliveryhero.perseus.di.HitsModule r14 = com.deliveryhero.perseus.di.HitsModule.INSTANCE
            r0.L$0 = r13
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r15 = r14.perseusWorkFinishedCallback(r0)
            if (r15 != r1) goto L72
            goto L88
        L72:
            com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback r15 = (com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback) r15
            kotlin.Result$Companion r14 = kotlin.Result.INSTANCE
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            java.lang.Object r14 = kotlin.Result.m66constructorimpl(r14)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r13 = r15.onWorkFinished(r13, r14, r0)
            if (r13 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.PerseusWorker.onSuccess(java.util.List, com.deliveryhero.perseus.data.remote.api.model.HitsResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:15|16))(1:17))(3:21|22|(2:24|25))|18|19))|29|6|7|(0)(0)|18|19|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        r2 = kotlin.collections.CollectionsKt.emptyList();
        r0.L$0 = null;
        r0.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (onError(r2, r7, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object triggerJob(kotlin.coroutines.Continuation<? super O4.w> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$1 r0 = (com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$1 r0 = new com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.a(r7)
            goto L68
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L3d
            goto L56
        L3d:
            r7 = move-exception
            goto L59
        L3f:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.di.CoreModule r7 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L3d
            dl.C r7 = r7.getScheduler()     // Catch: java.lang.Throwable -> L3d
            com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$2 r2 = new com.deliveryhero.perseus.hits.PerseusWorker$triggerJob$2     // Catch: java.lang.Throwable -> L3d
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L3d
            r0.label = r5     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r7 = dl.J.C(r7, r2, r0)     // Catch: java.lang.Throwable -> L3d
            if (r7 != r1) goto L56
            goto L67
        L56:
            O4.w r7 = (O4.w) r7     // Catch: java.lang.Throwable -> L3d
            return r7
        L59:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r6.onError(r2, r7, r0)
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            O4.v r7 = new O4.v
            r7.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.PerseusWorker.triggerJob(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super w> continuation) {
        PerseusAppComponent perseusAppComponent = PerseusAppComponent.INSTANCE;
        if (!perseusAppComponent.isInitialized()) {
            Context applicationContext = getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            perseusAppComponent.setApplicationContext(applicationContext);
        }
        if (DefaultPerseusConfigProvider.INSTANCE.isConfigurationInitialized()) {
            return triggerJob(continuation);
        }
        t tVar = new t();
        Intrinsics.checkNotNull(tVar);
        return tVar;
    }
}
