package com.deliveryhero.adtechsdk.domain.processor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\"\u0010\r\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/BackoffProcessor;", "Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorDecorator;", "backoffOptions", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "processor", "Lcom/deliveryhero/adtechsdk/domain/processor/Processor;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;Lcom/deliveryhero/adtechsdk/domain/processor/Processor;)V", "process", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "traceData", "Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateDelay", "", "retryNumber", "", "calculateDelay$adtechsdk_core_release", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BackoffProcessor extends ProcessorDecorator {
    private final BackoffOptions backoffOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackoffProcessor(BackoffOptions backoffOptions, Processor processor) {
        super(processor);
        Intrinsics.d(backoffOptions, "backoffOptions");
        Intrinsics.d(processor, "processor");
        this.backoffOptions = backoffOptions;
    }

    public final long calculateDelay$adtechsdk_core_release(int retryNumber) {
        if (retryNumber <= 0) {
            return 0L;
        }
        return this.backoffOptions.getDelayFactorMills() * ((long) Math.pow(2.0d, retryNumber - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (dl.J.l(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a7 -> B:11:0x0035). Please report as a decompilation issue!!! */
    @Override // com.deliveryhero.adtechsdk.domain.processor.ProcessorDecorator, com.deliveryhero.adtechsdk.domain.processor.Processor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object process(com.deliveryhero.adtechsdk.domain.processor.TraceData r10, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<T>>, ? extends java.lang.Object> r11, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<T>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor$process$1
            if (r0 == 0) goto L13
            r0 = r12
            com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor$process$1 r0 = (com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor$process$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor$process$1 r0 = new com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor$process$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.adtechsdk.domain.processor.TraceData r2 = (com.deliveryhero.adtechsdk.domain.processor.TraceData) r2
            kotlin.ResultKt.a(r12)
        L35:
            r12 = r10
            r10 = r2
            goto L52
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L40:
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.adtechsdk.domain.processor.TraceData r2 = (com.deliveryhero.adtechsdk.domain.processor.TraceData) r2
            kotlin.ResultKt.a(r12)
            goto L68
        L4e:
            kotlin.ResultKt.a(r12)
            r12 = 0
        L52:
            r10.updateRetryCount(r12)
            r0.L$0 = r10
            r0.L$1 = r11
            r0.I$0 = r12
            r0.label = r4
            java.lang.Object r2 = super.process(r10, r11, r0)
            if (r2 != r1) goto L64
            goto La9
        L64:
            r8 = r2
            r2 = r10
            r10 = r12
            r12 = r8
        L68:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r12 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r12
            boolean r5 = r12 instanceof com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure
            if (r5 == 0) goto Laa
            int r10 = r10 + r4
            com.deliveryhero.adtechsdk.domain.processor.BackoffOptions r5 = r9.backoffOptions
            int r5 = r5.getMaxRetries()
            if (r10 <= r5) goto L78
            goto L96
        L78:
            com.deliveryhero.adtechsdk.domain.processor.BackoffOptions r5 = r9.backoffOptions
            kotlin.jvm.functions.Function2 r5 = r5.getRetryIf()
            r6 = r12
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r6 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult.Failure) r6
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r6 = r6.getError()
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r10)
            java.lang.Object r5 = r5.invoke(r6, r7)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L97
        L96:
            return r12
        L97:
            long r5 = r9.calculateDelay$adtechsdk_core_release(r10)
            r0.L$0 = r2
            r0.L$1 = r11
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r12 = dl.J.l(r5, r0)
            if (r12 != r1) goto L35
        La9:
            return r1
        Laa:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor.process(com.deliveryhero.adtechsdk.domain.processor.TraceData, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
