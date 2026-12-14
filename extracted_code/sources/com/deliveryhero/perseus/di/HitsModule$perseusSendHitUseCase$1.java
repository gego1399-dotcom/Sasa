package com.deliveryhero.perseus.di;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.di.HitsModule", f = "HitsModule.kt", l = {43}, m = "perseusSendHitUseCase", v = 1)
/* loaded from: classes.dex */
public final class HitsModule$perseusSendHitUseCase$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HitsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitsModule$perseusSendHitUseCase$1(HitsModule hitsModule, Continuation<? super HitsModule$perseusSendHitUseCase$1> continuation) {
        super(continuation);
        this.this$0 = hitsModule;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.perseusSendHitUseCase(this);
    }
}
