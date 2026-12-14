package com.deliveryhero.perseus.core.session;

import Bj.h;
import Cj.e;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientIdSync$3", f = "ClientIdProviderImpl.kt", l = {23}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class ClientIdProviderImpl$getClientIdSync$3 extends i implements Function2 {
    int label;
    final /* synthetic */ ClientIdProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientIdProviderImpl$getClientIdSync$3(ClientIdProviderImpl clientIdProviderImpl, Continuation<? super ClientIdProviderImpl$getClientIdSync$3> continuation) {
        super(2, continuation);
        this.this$0 = clientIdProviderImpl;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClientIdProviderImpl$getClientIdSync$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super String> continuation) {
        return ((ClientIdProviderImpl$getClientIdSync$3) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        ClientIdProviderImpl clientIdProviderImpl = this.this$0;
        this.label = 1;
        Object clientId = clientIdProviderImpl.getClientId(this);
        return clientId == coroutine_suspended ? coroutine_suspended : clientId;
    }
}
