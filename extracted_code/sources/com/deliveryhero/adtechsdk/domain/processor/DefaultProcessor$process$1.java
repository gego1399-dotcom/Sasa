package com.deliveryhero.adtechsdk.domain.processor;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.domain.processor.DefaultProcessor", f = "Processor.kt", l = {18}, m = "process")
/* loaded from: classes3.dex */
public final class DefaultProcessor$process$1<T> extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultProcessor$process$1(DefaultProcessor defaultProcessor, Continuation<? super DefaultProcessor$process$1> continuation) {
        super(continuation);
        this.this$0 = defaultProcessor;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.process(null, null, this);
    }
}
