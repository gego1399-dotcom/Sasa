package com.deliveryhero.perseus;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.Perseus", f = "Perseus.kt", l = {190}, m = "sessionCreationDateAsync", v = 1)
/* loaded from: classes3.dex */
public final class Perseus$sessionCreationDateAsync$1 extends Cj.c {
    int label;
    /* synthetic */ Object result;

    public Perseus$sessionCreationDateAsync$1(Continuation<? super Perseus$sessionCreationDateAsync$1> continuation) {
        super(continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return Perseus.sessionCreationDateAsync(this);
    }
}
