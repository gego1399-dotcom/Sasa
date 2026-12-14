package com.deliveryhero.adtechsdk.data.data_source;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource", f = "CreativesRemoteDataSource.kt", l = {38}, m = "fetchCreatives")
/* loaded from: classes3.dex */
public final class CreativesRemoteDataSource$fetchCreatives$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreativesRemoteDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativesRemoteDataSource$fetchCreatives$1(CreativesRemoteDataSource creativesRemoteDataSource, Continuation<? super CreativesRemoteDataSource$fetchCreatives$1> continuation) {
        super(continuation);
        this.this$0 = creativesRemoteDataSource;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object fetchCreatives;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        fetchCreatives = this.this$0.fetchCreatives(null, null, null, null, this);
        return fetchCreatives;
    }
}
