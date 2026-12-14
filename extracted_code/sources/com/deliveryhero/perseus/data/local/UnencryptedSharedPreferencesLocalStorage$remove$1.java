package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import f2.AbstractC3257g;
import f2.C3255e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage", f = "UnencryptedSharedPreferencesLocalStorage.kt", l = {159}, m = "remove", v = 1)
/* loaded from: classes3.dex */
public final class UnencryptedSharedPreferencesLocalStorage$remove$1 extends c {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UnencryptedSharedPreferencesLocalStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnencryptedSharedPreferencesLocalStorage$remove$1(UnencryptedSharedPreferencesLocalStorage unencryptedSharedPreferencesLocalStorage, Continuation<? super UnencryptedSharedPreferencesLocalStorage$remove$1> continuation) {
        super(continuation);
        this.this$0 = unencryptedSharedPreferencesLocalStorage;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.remove((C3255e) null, (Continuation<? super AbstractC3257g>) this);
    }
}
