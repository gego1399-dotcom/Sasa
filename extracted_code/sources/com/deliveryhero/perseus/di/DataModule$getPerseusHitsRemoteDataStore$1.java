package com.deliveryhero.perseus.di;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.DataModule", f = "DataModule.kt", l = {36, 36}, m = "getPerseusHitsRemoteDataStore", v = 1)
/* loaded from: classes.dex */
public final class DataModule$getPerseusHitsRemoteDataStore$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DataModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataModule$getPerseusHitsRemoteDataStore$1(DataModule dataModule, Continuation<? super DataModule$getPerseusHitsRemoteDataStore$1> continuation) {
        super(continuation);
        this.this$0 = dataModule;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object perseusHitsRemoteDataStore;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        perseusHitsRemoteDataStore = this.this$0.getPerseusHitsRemoteDataStore(this);
        return perseusHitsRemoteDataStore;
    }
}
