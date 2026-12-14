package com.deliveryhero.perseus.core.config;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider", f = "DefaultPerseusConfigProvider.kt", l = {42}, m = "getConfig", v = 1)
/* loaded from: classes.dex */
public final class DefaultPerseusConfigProvider$getConfig$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultPerseusConfigProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPerseusConfigProvider$getConfig$1(DefaultPerseusConfigProvider defaultPerseusConfigProvider, Continuation<? super DefaultPerseusConfigProvider$getConfig$1> continuation) {
        super(continuation);
        this.this$0 = defaultPerseusConfigProvider;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getConfig(this);
    }
}
