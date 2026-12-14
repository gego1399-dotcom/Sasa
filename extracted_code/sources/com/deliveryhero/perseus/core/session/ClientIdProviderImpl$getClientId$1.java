package com.deliveryhero.perseus.core.session;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.session.ClientIdProviderImpl", f = "ClientIdProviderImpl.kt", l = {BuildConfig.TARGET_SDK_VERSION, 48}, m = "getClientId", v = 1)
/* loaded from: classes.dex */
public final class ClientIdProviderImpl$getClientId$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ClientIdProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientIdProviderImpl$getClientId$1(ClientIdProviderImpl clientIdProviderImpl, Continuation<? super ClientIdProviderImpl$getClientId$1> continuation) {
        super(continuation);
        this.this$0 = clientIdProviderImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getClientId(this);
    }
}
