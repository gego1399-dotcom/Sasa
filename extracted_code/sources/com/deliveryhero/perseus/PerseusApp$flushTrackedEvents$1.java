package com.deliveryhero.perseus;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp", f = "PerseusApp.kt", l = {624, 625}, m = "flushTrackedEvents$perseus_release", v = 1)
/* loaded from: classes3.dex */
public final class PerseusApp$flushTrackedEvents$1 extends Cj.c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusApp$flushTrackedEvents$1(PerseusApp perseusApp, Continuation<? super PerseusApp$flushTrackedEvents$1> continuation) {
        super(continuation);
        this.this$0 = perseusApp;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.flushTrackedEvents$perseus_release(this);
    }
}
