package com.deliveryhero.perseus.data.local;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b`\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u0012\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\t¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "", "getCachedClientId", "", "getCachedSessionId", "getCachedSessionCreationTimeStamp", "", "()Ljava/lang/Long;", "getClientId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putClientId", "", "clientId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putClientIdSync", "getSessionId", "putSessionId", "sessionId", "refreshSessionTimeStamp", "getSessionOffset", "putSessionOffset", "sessionOffset", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSessionCreationTimeStamp", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusUserLocalDataStore {
    String getCachedClientId();

    Long getCachedSessionCreationTimeStamp();

    String getCachedSessionId();

    Object getClientId(Continuation<? super String> continuation);

    Object getSessionCreationTimeStamp(Continuation<? super Long> continuation);

    Object getSessionId(Continuation<? super String> continuation);

    Object getSessionOffset(Continuation<? super Long> continuation);

    Object putClientId(String str, Continuation<? super Unit> continuation);

    void putClientIdSync(String clientId);

    Object putSessionId(String str, Continuation<? super Unit> continuation);

    Object putSessionOffset(long j10, Continuation<? super Unit> continuation);

    Object refreshSessionTimeStamp(Continuation<? super Unit> continuation);
}
