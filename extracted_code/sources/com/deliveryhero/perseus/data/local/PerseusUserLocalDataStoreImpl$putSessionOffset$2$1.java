package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import dl.G;
import gl.InterfaceC3431S;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putSessionOffset$2$1", f = "PerseusUserLocalDataStoreImpl.kt", l = {164}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusUserLocalDataStoreImpl$putSessionOffset$2$1 extends i implements Function2 {
    final /* synthetic */ long $sessionOffset;
    int label;
    final /* synthetic */ PerseusUserLocalDataStoreImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusUserLocalDataStoreImpl$putSessionOffset$2$1(PerseusUserLocalDataStoreImpl perseusUserLocalDataStoreImpl, long j10, Continuation<? super PerseusUserLocalDataStoreImpl$putSessionOffset$2$1> continuation) {
        super(2, continuation);
        this.this$0 = perseusUserLocalDataStoreImpl;
        this.$sessionOffset = j10;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusUserLocalDataStoreImpl$putSessionOffset$2$1(this.this$0, this.$sessionOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((PerseusUserLocalDataStoreImpl$putSessionOffset$2$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC3431S interfaceC3431S;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            interfaceC3431S = this.this$0.putSessionOffsetFLow;
            Long l10 = new Long(this.$sessionOffset);
            this.label = 1;
            if (interfaceC3431S.emit(l10, this) == coroutine_suspended) {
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
}
