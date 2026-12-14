package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientIdSync$1", f = "PerseusUserLocalDataStoreImpl.kt", l = {88}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusUserLocalDataStoreImpl$putClientIdSync$1 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $clientId;
    int label;
    final /* synthetic */ PerseusUserLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusUserLocalDataStoreImpl$putClientIdSync$1(PerseusUserLocalDataStoreImpl perseusUserLocalDataStoreImpl, String str, Continuation<? super PerseusUserLocalDataStoreImpl$putClientIdSync$1> continuation) {
        super(1, continuation);
        this.this$0 = perseusUserLocalDataStoreImpl;
        this.$clientId = str;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusUserLocalDataStoreImpl$putClientIdSync$1(this.this$0, this.$clientId, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            LocalStorage localStorage = this.this$0.localStorage;
            String str = this.$clientId;
            this.label = 1;
            if (localStorage.putString("client_id", str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusUserLocalDataStoreImpl$putClientIdSync$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
