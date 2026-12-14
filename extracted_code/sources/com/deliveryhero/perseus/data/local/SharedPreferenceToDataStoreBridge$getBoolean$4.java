package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge", f = "SharedPreferenceToDataStoreBridge.kt", l = {57, 60}, m = "getBoolean", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getBoolean$4 extends c {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getBoolean$4(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, Continuation<? super SharedPreferenceToDataStoreBridge$getBoolean$4> continuation) {
        super(continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getBoolean(null, false, this);
    }
}
