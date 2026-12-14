package com.deliveryhero.adtechsdk.data.repository;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl", f = "CreativesRepositoryImpl.kt", l = {58}, m = "getCreativesFromJson")
/* loaded from: classes3.dex */
public final class CreativesRepositoryImpl$getCreativesFromJson$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreativesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativesRepositoryImpl$getCreativesFromJson$1(CreativesRepositoryImpl creativesRepositoryImpl, Continuation<? super CreativesRepositoryImpl$getCreativesFromJson$1> continuation) {
        super(continuation);
        this.this$0 = creativesRepositoryImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getCreativesFromJson(null, null, this);
    }
}
