package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl", f = "PerseusUserLocalDataStoreImpl.kt", l = {99, 100}, m = "getSessionId", v = 1)
/* loaded from: classes.dex */
public final class PerseusUserLocalDataStoreImpl$getSessionId$1 extends c {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusUserLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusUserLocalDataStoreImpl$getSessionId$1(PerseusUserLocalDataStoreImpl perseusUserLocalDataStoreImpl, Continuation<? super PerseusUserLocalDataStoreImpl$getSessionId$1> continuation) {
        super(continuation);
        this.this$0 = perseusUserLocalDataStoreImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getSessionId(this);
    }
}
