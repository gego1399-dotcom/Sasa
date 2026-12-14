package com.deliveryhero.adtechsdk.domain.processor;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\"\u0010\t\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0096@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/DefaultProcessor;", "Lcom/deliveryhero/adtechsdk/domain/processor/Processor;", "<init>", "()V", "process", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "traceData", "Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DefaultProcessor implements Processor {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit process$lambda$0(TraceData traceData, Object obj) {
        traceData.updateStatus(OperationStatus.SUCCESS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit process$lambda$1(TraceData traceData, AdtechSDKError it) {
        Intrinsics.d(it, "it");
        traceData.updateStatus(OperationStatus.FAILURE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.adtechsdk.domain.processor.Processor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object process(final com.deliveryhero.adtechsdk.domain.processor.TraceData r5, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<T>>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<T>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor$process$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor$process$1 r0 = (com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor$process$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor$process$1 r0 = new com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor$process$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.deliveryhero.adtechsdk.domain.processor.TraceData r5 = (com.deliveryhero.adtechsdk.domain.processor.TraceData) r5
            kotlin.ResultKt.a(r7)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r7)
            r5.startTrace()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r7 = r6.invoke(r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r7 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r7
            com.deliveryhero.adtechsdk.domain.processor.a r6 = new com.deliveryhero.adtechsdk.domain.processor.a
            r0 = 0
            r6.<init>()
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r6 = r7.onSuccess(r6)
            com.deliveryhero.adtechsdk.domain.processor.a r7 = new com.deliveryhero.adtechsdk.domain.processor.a
            r0 = 1
            r7.<init>()
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r5 = r6.onFailure(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor.process(com.deliveryhero.adtechsdk.domain.processor.TraceData, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
