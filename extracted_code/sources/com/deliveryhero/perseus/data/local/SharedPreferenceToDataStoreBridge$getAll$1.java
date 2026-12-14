package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge", f = "SharedPreferenceToDataStoreBridge.kt", l = {87}, m = "getAll", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getAll$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getAll$1(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, Continuation<? super SharedPreferenceToDataStoreBridge$getAll$1> continuation) {
        super(continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getAll(this);
    }
}
