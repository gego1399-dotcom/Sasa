package com.deliveryhero.perseus.data.local.db.entity;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.db.entity.HitEventFactory", f = "HitEventFactory.kt", l = {139, 58, 75, 91, 92}, m = "createEventHit", v = 1)
/* loaded from: classes.dex */
public final class HitEventFactory$createEventHit$1 extends c {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$17;
    Object L$18;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HitEventFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HitEventFactory$createEventHit$1(HitEventFactory hitEventFactory, Continuation<? super HitEventFactory$createEventHit$1> continuation) {
        super(continuation);
        this.this$0 = hitEventFactory;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.createEventHit(null, null, null, null, null, null, this);
    }
}
