package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl", f = "PerseusUserLocalDataStoreImpl.kt", l = {137, 141, 147}, m = "refreshSessionTimeStamp", v = 1)
/* loaded from: classes.dex */
public final class PerseusUserLocalDataStoreImpl$refreshSessionTimeStamp$1 extends c {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusUserLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusUserLocalDataStoreImpl$refreshSessionTimeStamp$1(PerseusUserLocalDataStoreImpl perseusUserLocalDataStoreImpl, Continuation<? super PerseusUserLocalDataStoreImpl$refreshSessionTimeStamp$1> continuation) {
        super(continuation);
        this.this$0 = perseusUserLocalDataStoreImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.refreshSessionTimeStamp(this);
    }
}
