package com.deliveryhero.perseus;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.Perseus", f = "Perseus.kt", l = {470}, m = "updateAsync", v = 1)
/* loaded from: classes3.dex */
public final class Perseus$updateAsync$2 extends Cj.c {
    int I$0;
    int I$1;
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

    public Perseus$updateAsync$2(Continuation<? super Perseus$updateAsync$2> continuation) {
        super(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return Perseus.updateAsync(null, null, null, null, null, null, null, null, null, null, null, null, null, this);
    }
}
