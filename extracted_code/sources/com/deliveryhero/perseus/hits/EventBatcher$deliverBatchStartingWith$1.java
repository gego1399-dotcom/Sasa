package com.deliveryhero.perseus.hits;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.EventBatcher", f = "EventBatcher.kt", l = {84, 99}, m = "deliverBatchStartingWith", v = 1)
/* loaded from: classes.dex */
public final class EventBatcher$deliverBatchStartingWith$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventBatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventBatcher$deliverBatchStartingWith$1(EventBatcher eventBatcher, Continuation<? super EventBatcher$deliverBatchStartingWith$1> continuation) {
        super(continuation);
        this.this$0 = eventBatcher;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object deliverBatchStartingWith;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        deliverBatchStartingWith = this.this$0.deliverBatchStartingWith(null, this);
        return deliverBatchStartingWith;
    }
}
