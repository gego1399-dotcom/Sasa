package com.deliveryhero.perseus.core.session;

import Bj.h;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore;
import com.deliveryhero.perseus.utils.Provider;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.InterfaceC4450a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/perseus/core/session/AppSessionManagerImpl;", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "userLocalDataStore", "Lcom/deliveryhero/perseus/utils/Provider;", "", "Lcom/deliveryhero/perseus/core/session/OnSessionChangedListener;", "listenersProvider", "<init>", "(Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;Lcom/deliveryhero/perseus/utils/Provider;)V", "", "sessionId", "", "notifySessionChanged", "(Ljava/lang/String;)V", "getUserSessionId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getUserSessionCreationTimeStamp", "refreshSessionTimeStamp", "getAndIncrementSessionOffset", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "Lcom/deliveryhero/perseus/utils/Provider;", "Lnl/a;", "offsetIncrementMutex", "Lnl/a;", "userSessionIdMutex", "getListeners", "()Ljava/util/List;", "listeners", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AppSessionManagerImpl implements AppSessionManager {
    private final Provider<List<OnSessionChangedListener>> listenersProvider;
    private final InterfaceC4450a offsetIncrementMutex;
    private final PerseusUserLocalDataStore userLocalDataStore;
    private final InterfaceC4450a userSessionIdMutex;

    public AppSessionManagerImpl(PerseusUserLocalDataStore userLocalDataStore, Provider<List<OnSessionChangedListener>> listenersProvider) {
        Intrinsics.d(userLocalDataStore, "userLocalDataStore");
        Intrinsics.d(listenersProvider, "listenersProvider");
        this.userLocalDataStore = userLocalDataStore;
        this.listenersProvider = listenersProvider;
        this.offsetIncrementMutex = AbstractC4453d.a();
        this.userSessionIdMutex = AbstractC4453d.a();
    }

    private final List<OnSessionChangedListener> getListeners() {
        return this.listenersProvider.get();
    }

    private final void notifySessionChanged(String sessionId) {
        Iterator<T> it = getListeners().iterator();
        while (it.hasNext()) {
            ((OnSessionChangedListener) it.next()).onSessionChanged(sessionId);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x006e, code lost:
    
        if (getUserSessionId(r0) == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.deliveryhero.perseus.core.session.AppSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAndIncrementSessionOffset(kotlin.coroutines.Continuation<? super java.lang.Long> r13) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.session.AppSessionManagerImpl.getAndIncrementSessionOffset(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (r10 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.deliveryhero.perseus.core.session.AppSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getUserSessionCreationTimeStamp(kotlin.coroutines.Continuation<? super java.lang.Long> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.deliveryhero.perseus.core.session.AppSessionManagerImpl$getUserSessionCreationTimeStamp$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.perseus.core.session.AppSessionManagerImpl$getUserSessionCreationTimeStamp$1 r0 = (com.deliveryhero.perseus.core.session.AppSessionManagerImpl$getUserSessionCreationTimeStamp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.core.session.AppSessionManagerImpl$getUserSessionCreationTimeStamp$1 r0 = new com.deliveryhero.perseus.core.session.AppSessionManagerImpl$getUserSessionCreationTimeStamp$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r10)
            return r10
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L37:
            long r4 = r0.J$0
            kotlin.ResultKt.a(r10)
            goto L6d
        L3d:
            kotlin.ResultKt.a(r10)
            goto L4f
        L41:
            kotlin.ResultKt.a(r10)
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore r10 = r9.userLocalDataStore
            r0.label = r5
            java.lang.Object r10 = r10.getSessionCreationTimeStamp(r0)
            if (r10 != r1) goto L4f
            goto L79
        L4f:
            java.lang.Number r10 = (java.lang.Number) r10
            long r5 = r10.longValue()
            r7 = -1
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 == 0) goto L61
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r5)
            return r10
        L61:
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r10 = r9.getUserSessionId(r0)
            if (r10 != r1) goto L6c
            goto L79
        L6c:
            r4 = r5
        L6d:
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore r10 = r9.userLocalDataStore
            r0.J$0 = r4
            r0.label = r3
            java.lang.Object r10 = r10.getSessionCreationTimeStamp(r0)
            if (r10 != r1) goto L7a
        L79:
            return r1
        L7a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.session.AppSessionManagerImpl.getUserSessionCreationTimeStamp(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4 A[Catch: all -> 0x005a, TryCatch #1 {all -> 0x005a, blocks: (B:28:0x0054, B:30:0x00c0, B:36:0x0066, B:38:0x00a0, B:40:0x00a4), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    @Override // com.deliveryhero.perseus.core.session.AppSessionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getUserSessionId(kotlin.coroutines.Continuation<? super java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.session.AppSessionManagerImpl.getUserSessionId(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.core.session.AppSessionManager
    public Object refreshSessionTimeStamp(Continuation<? super Unit> continuation) {
        Object refreshSessionTimeStamp = this.userLocalDataStore.refreshSessionTimeStamp(continuation);
        return refreshSessionTimeStamp == h.getCOROUTINE_SUSPENDED() ? refreshSessionTimeStamp : Unit.INSTANCE;
    }
}
