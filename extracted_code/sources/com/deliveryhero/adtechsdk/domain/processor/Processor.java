package com.deliveryhero.adtechsdk.domain.processor;

import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u00030\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH¦@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/Processor;", "", "process", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "T", "traceData", "Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface Processor {
    <T> Object process(TraceData traceData, Function1<? super Continuation<? super AdtechResult<T>>, ? extends Object> function1, Continuation<? super AdtechResult<T>> continuation);
}
