package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import f2.C3252b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf2/b;", "settings", "", "<anonymous>", "(Lf2/b;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage$clearAll$2$1", f = "UnencryptedSharedPreferencesLocalStorage.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class UnencryptedSharedPreferencesLocalStorage$clearAll$2$1 extends i implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public UnencryptedSharedPreferencesLocalStorage$clearAll$2$1(Continuation<? super UnencryptedSharedPreferencesLocalStorage$clearAll$2$1> continuation) {
        super(2, continuation);
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UnencryptedSharedPreferencesLocalStorage$clearAll$2$1 unencryptedSharedPreferencesLocalStorage$clearAll$2$1 = new UnencryptedSharedPreferencesLocalStorage$clearAll$2$1(continuation);
        unencryptedSharedPreferencesLocalStorage$clearAll$2$1.L$0 = obj;
        return unencryptedSharedPreferencesLocalStorage$clearAll$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C3252b c3252b, Continuation<? super Unit> continuation) {
        return ((UnencryptedSharedPreferencesLocalStorage$clearAll$2$1) create(c3252b, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C3252b c3252b = (C3252b) this.L$0;
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        c3252b.d();
        c3252b.f44407a.clear();
        return Unit.INSTANCE;
    }
}
