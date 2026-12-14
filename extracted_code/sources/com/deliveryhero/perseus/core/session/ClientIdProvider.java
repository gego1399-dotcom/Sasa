package com.deliveryhero.perseus.core.session;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&J\u000e\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "", "getClientIdSync", "", "getClientId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setClientId", "", "clientId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setClientIdSync", "warmUpClientId", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface ClientIdProvider {
    Object getClientId(Continuation<? super String> continuation);

    String getClientIdSync();

    Object setClientId(String str, Continuation<? super Unit> continuation);

    void setClientIdSync(String clientId);

    Object warmUpClientId(Continuation<? super Unit> continuation);
}
