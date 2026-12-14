package com.deliveryhero.perseus.di;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.DataModule", f = "DataModule.kt", l = {AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE}, m = "perseusHitsRepository", v = 1)
/* loaded from: classes.dex */
public final class DataModule$perseusHitsRepository$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DataModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataModule$perseusHitsRepository$1(DataModule dataModule, Continuation<? super DataModule$perseusHitsRepository$1> continuation) {
        super(continuation);
        this.this$0 = dataModule;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.perseusHitsRepository(this);
    }
}
