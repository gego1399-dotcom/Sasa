package com.deliveryhero.perseus.internal.concurrency;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker", f = "SerialCoroutineWorker.kt", l = {46, 55}, m = "submitAndAwait", v = 1)
/* loaded from: classes3.dex */
public final class SerialCoroutineWorker$submitAndAwait$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SerialCoroutineWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SerialCoroutineWorker$submitAndAwait$1(SerialCoroutineWorker serialCoroutineWorker, Continuation<? super SerialCoroutineWorker$submitAndAwait$1> continuation) {
        super(continuation);
        this.this$0 = serialCoroutineWorker;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.submitAndAwait(null, this);
    }
}
