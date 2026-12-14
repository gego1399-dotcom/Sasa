package com.deliveryhero.perseus.di;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.HitsModule", f = "HitsModule.kt", l = {20}, m = "perseusWorkFinishedCallback", v = 1)
/* loaded from: classes.dex */
public final class HitsModule$perseusWorkFinishedCallback$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HitsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitsModule$perseusWorkFinishedCallback$1(HitsModule hitsModule, Continuation<? super HitsModule$perseusWorkFinishedCallback$1> continuation) {
        super(continuation);
        this.this$0 = hitsModule;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.perseusWorkFinishedCallback(this);
    }
}
