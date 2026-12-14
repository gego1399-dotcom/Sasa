package com.deliveryhero.perseus.hits.usecase;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl", f = "PerseusHitsRequestProviderImpl.kt", l = {58, 59}, m = "provideRequestParams", v = 1)
/* loaded from: classes3.dex */
public final class PerseusHitsRequestProviderImpl$provideRequestParams$3 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusHitsRequestProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusHitsRequestProviderImpl$provideRequestParams$3(PerseusHitsRequestProviderImpl perseusHitsRequestProviderImpl, Continuation<? super PerseusHitsRequestProviderImpl$provideRequestParams$3> continuation) {
        super(continuation);
        this.this$0 = perseusHitsRequestProviderImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.provideRequestParams(null, null, null, this);
    }
}
