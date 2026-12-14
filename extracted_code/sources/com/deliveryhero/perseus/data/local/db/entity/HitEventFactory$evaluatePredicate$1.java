package com.deliveryhero.perseus.data.local.db.entity;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.db.entity.HitEventFactory", f = "HitEventFactory.kt", l = {119}, m = "evaluatePredicate", v = 1)
/* loaded from: classes3.dex */
public final class HitEventFactory$evaluatePredicate$1 extends c {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HitEventFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitEventFactory$evaluatePredicate$1(HitEventFactory hitEventFactory, Continuation<? super HitEventFactory$evaluatePredicate$1> continuation) {
        super(continuation);
        this.this$0 = hitEventFactory;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object evaluatePredicate;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        evaluatePredicate = this.this$0.evaluatePredicate(0, null, null, this);
        return evaluatePredicate;
    }
}
