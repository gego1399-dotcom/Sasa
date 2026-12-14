package com.deliveryhero.perseus.hits;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.PerseusWorker", f = "PerseusWorker.kt", l = {73, 74}, m = "onSuccess", v = 1)
/* loaded from: classes.dex */
public final class PerseusWorker$onSuccess$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusWorker$onSuccess$1(PerseusWorker perseusWorker, Continuation<? super PerseusWorker$onSuccess$1> continuation) {
        super(continuation);
        this.this$0 = perseusWorker;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object onSuccess;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        onSuccess = this.this$0.onSuccess(null, null, this);
        return onSuccess;
    }
}
