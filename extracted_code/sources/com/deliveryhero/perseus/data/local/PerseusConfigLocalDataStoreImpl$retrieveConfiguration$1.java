package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl", f = "PerseusConfigLocalDataStoreImpl.kt", l = {75}, m = "retrieveConfiguration", v = 1)
/* loaded from: classes3.dex */
public final class PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1 extends c {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusConfigLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1(PerseusConfigLocalDataStoreImpl perseusConfigLocalDataStoreImpl, Continuation<? super PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1> continuation) {
        super(continuation);
        this.this$0 = perseusConfigLocalDataStoreImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.retrieveConfiguration(this);
    }
}
