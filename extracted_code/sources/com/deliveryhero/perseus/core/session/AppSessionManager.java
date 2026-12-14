package com.deliveryhero.perseus.core.session;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "", "getUserSessionId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserSessionCreationTimeStamp", "", "refreshSessionTimeStamp", "", "getAndIncrementSessionOffset", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface AppSessionManager {
    Object getAndIncrementSessionOffset(Continuation<? super Long> continuation);

    Object getUserSessionCreationTimeStamp(Continuation<? super Long> continuation);

    Object getUserSessionId(Continuation<? super String> continuation);

    Object refreshSessionTimeStamp(Continuation<? super Unit> continuation);
}
