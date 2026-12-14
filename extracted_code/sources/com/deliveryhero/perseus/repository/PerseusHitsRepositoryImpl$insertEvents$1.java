package com.deliveryhero.perseus.repository;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.repository.PerseusHitsRepositoryImpl", f = "PerseusHitsRepositoryImpl.kt", l = {AvailableCode.APP_IS_BACKGROUND_OR_LOCKED, AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE, 39}, m = "insertEvents", v = 1)
/* loaded from: classes.dex */
public final class PerseusHitsRepositoryImpl$insertEvents$1 extends c {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusHitsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusHitsRepositoryImpl$insertEvents$1(PerseusHitsRepositoryImpl perseusHitsRepositoryImpl, Continuation<? super PerseusHitsRepositoryImpl$insertEvents$1> continuation) {
        super(continuation);
        this.this$0 = perseusHitsRepositoryImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.insertEvents(null, this);
    }
}
