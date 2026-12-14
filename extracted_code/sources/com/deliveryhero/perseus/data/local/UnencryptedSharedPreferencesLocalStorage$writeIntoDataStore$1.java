package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage", f = "UnencryptedSharedPreferencesLocalStorage.kt", l = {99}, m = "writeIntoDataStore", v = 1)
/* loaded from: classes.dex */
public final class UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1<T> extends c {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UnencryptedSharedPreferencesLocalStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1(UnencryptedSharedPreferencesLocalStorage unencryptedSharedPreferencesLocalStorage, Continuation<? super UnencryptedSharedPreferencesLocalStorage$writeIntoDataStore$1> continuation) {
        super(continuation);
        this.this$0 = unencryptedSharedPreferencesLocalStorage;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object writeIntoDataStore;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        writeIntoDataStore = this.this$0.writeIntoDataStore(null, null, this);
        return writeIntoDataStore;
    }
}
