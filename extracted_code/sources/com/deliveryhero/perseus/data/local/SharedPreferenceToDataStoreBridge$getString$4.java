package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge", f = "SharedPreferenceToDataStoreBridge.kt", l = {38, 41}, m = "getString", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getString$4 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getString$4(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, Continuation<? super SharedPreferenceToDataStoreBridge$getString$4> continuation) {
        super(continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getString(null, null, this);
    }
}
