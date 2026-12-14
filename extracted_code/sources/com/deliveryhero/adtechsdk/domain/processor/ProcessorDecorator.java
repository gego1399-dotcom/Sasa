package com.deliveryhero.adtechsdk.domain.processor;

import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004JF\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00020\t2\"\u0010\n\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorDecorator;", "Lcom/deliveryhero/adtechsdk/domain/processor/Processor;", "processor", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/processor/Processor;)V", "process", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "traceData", "Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class ProcessorDecorator implements Processor {
    private final Processor processor;

    public ProcessorDecorator(Processor processor) {
        Intrinsics.d(processor, "processor");
        this.processor = processor;
    }

    public static /* synthetic */ <T> Object process$suspendImpl(ProcessorDecorator processorDecorator, TraceData traceData, Function1<? super Continuation<? super AdtechResult<T>>, ? extends Object> function1, Continuation<? super AdtechResult<T>> continuation) {
        return processorDecorator.processor.process(traceData, function1, continuation);
    }

    @Override // com.deliveryhero.adtechsdk.domain.processor.Processor
    public <T> Object process(TraceData traceData, Function1<? super Continuation<? super AdtechResult<T>>, ? extends Object> function1, Continuation<? super AdtechResult<T>> continuation) {
        return process$suspendImpl(this, traceData, function1, continuation);
    }
}
