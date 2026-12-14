package com.deliveryhero.adtechsdk.tracker;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.tracker.InternalAdTracker", f = "InternalAdTracker.kt", l = {55}, m = "executeTracker")
/* loaded from: classes3.dex */
public final class InternalAdTracker$executeTracker$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InternalAdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalAdTracker$executeTracker$1(InternalAdTracker internalAdTracker, Continuation<? super InternalAdTracker$executeTracker$1> continuation) {
        super(continuation);
        this.this$0 = internalAdTracker;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object executeTracker;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        executeTracker = this.this$0.executeTracker(null, this);
        return executeTracker;
    }
}
