package com.deliveryhero.perseus.core.session;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.session.ClientIdProviderImpl", f = "ClientIdProviderImpl.kt", l = {77}, m = "warmUpClientId", v = 1)
/* loaded from: classes.dex */
public final class ClientIdProviderImpl$warmUpClientId$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ClientIdProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientIdProviderImpl$warmUpClientId$1(ClientIdProviderImpl clientIdProviderImpl, Continuation<? super ClientIdProviderImpl$warmUpClientId$1> continuation) {
        super(continuation);
        this.this$0 = clientIdProviderImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.warmUpClientId(this);
    }
}
