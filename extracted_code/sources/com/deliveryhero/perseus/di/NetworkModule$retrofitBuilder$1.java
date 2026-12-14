package com.deliveryhero.perseus.di;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.NetworkModule", f = "NetworkModule.kt", l = {49}, m = "retrofitBuilder$perseus_release", v = 1)
/* loaded from: classes.dex */
public final class NetworkModule$retrofitBuilder$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NetworkModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkModule$retrofitBuilder$1(NetworkModule networkModule, Continuation<? super NetworkModule$retrofitBuilder$1> continuation) {
        super(continuation);
        this.this$0 = networkModule;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.retrofitBuilder$perseus_release(this);
    }
}
