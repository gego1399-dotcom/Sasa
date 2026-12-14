package com.deliveryhero.perseus.core.session;

import Bj.h;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore;
import dl.J;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\tH\u0016J\u000e\u0010\u000b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u000e\u0010\u0012\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\fJ\n\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/perseus/core/session/ClientIdProviderImpl;", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "userLocalDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "<init>", "(Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;)V", "lock", "", "currentClientId", "", "getClientIdSync", "getClientId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setClientId", "", "clientId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setClientIdSync", "warmUpClientId", "getCachedClientIdLocked", "setCurrentClientIdLocked", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ClientIdProviderImpl implements ClientIdProvider {
    private volatile String currentClientId;
    private final Object lock;
    private final PerseusUserLocalDataStore userLocalDataStore;

    public ClientIdProviderImpl(PerseusUserLocalDataStore userLocalDataStore) {
        Intrinsics.d(userLocalDataStore, "userLocalDataStore");
        this.userLocalDataStore = userLocalDataStore;
        this.lock = new Object();
    }

    private final String getCachedClientIdLocked() {
        String str = this.currentClientId;
        if (str == null) {
            str = this.userLocalDataStore.getCachedClientId();
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        this.currentClientId = str;
        return str;
    }

    private final void setCurrentClientIdLocked(String clientId) {
        this.currentClientId = clientId;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x005c, code lost:
    
        if (r7 == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.core.session.ClientIdProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getClientId(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientId$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientId$1 r0 = (com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientId$1 r0 = new com.deliveryhero.perseus.core.session.ClientIdProviderImpl$getClientId$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.a(r7)
            return r1
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3c:
            kotlin.ResultKt.a(r7)
            goto L5f
        L40:
            kotlin.ResultKt.a(r7)
            java.lang.String r7 = r6.currentClientId
            if (r7 == 0) goto L48
            return r7
        L48:
            java.lang.Object r7 = r6.lock
            monitor-enter(r7)
            java.lang.String r2 = r6.getCachedClientIdLocked()     // Catch: java.lang.Throwable -> La9
            if (r2 == 0) goto L53
            monitor-exit(r7)
            return r2
        L53:
            monitor-exit(r7)
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore r7 = r6.userLocalDataStore
            r0.label = r4
            java.lang.Object r7 = r7.getClientId(r0)
            if (r7 != r1) goto L5f
            goto La4
        L5f:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L7d
            int r2 = r7.length()
            if (r2 != 0) goto L6a
            goto L7d
        L6a:
            java.lang.Object r0 = r6.lock
            monitor-enter(r0)
            java.lang.String r1 = r6.getCachedClientIdLocked()     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L75
            monitor-exit(r0)
            return r1
        L75:
            r6.setCurrentClientIdLocked(r7)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r0)
            return r7
        L7a:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        L7d:
            java.lang.Object r7 = r6.lock
            monitor-enter(r7)
            java.lang.String r2 = r6.getCachedClientIdLocked()     // Catch: java.lang.Throwable -> La6
            if (r2 == 0) goto L88
            monitor-exit(r7)
            return r2
        L88:
            com.deliveryhero.perseus.PerseusEvent$Identifier r2 = new com.deliveryhero.perseus.PerseusEvent$Identifier     // Catch: java.lang.Throwable -> La6
            r5 = 0
            r2.<init>(r5, r4, r5)     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = r2.getValue()     // Catch: java.lang.Throwable -> La6
            r6.setCurrentClientIdLocked(r2)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r7)
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore r7 = r6.userLocalDataStore
            r0.L$0 = r5
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = r7.putClientId(r2, r0)
            if (r7 != r1) goto La5
        La4:
            return r1
        La5:
            return r2
        La6:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        La9:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.session.ClientIdProviderImpl.getClientId(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.core.session.ClientIdProvider
    public String getClientIdSync() {
        String str = this.currentClientId;
        if (str != null) {
            return str;
        }
        synchronized (this.lock) {
            String cachedClientIdLocked = getCachedClientIdLocked();
            if (cachedClientIdLocked != null) {
                return cachedClientIdLocked;
            }
            C4061e c4061e = W.f42970a;
            return (String) J.y(ExecutorC4060d.f50774b, new ClientIdProviderImpl$getClientIdSync$3(this, null));
        }
    }

    @Override // com.deliveryhero.perseus.core.session.ClientIdProvider
    public Object setClientId(String str, Continuation<? super Unit> continuation) {
        if (str.length() <= 0) {
            return Unit.INSTANCE;
        }
        synchronized (this.lock) {
            setCurrentClientIdLocked(str);
            Unit unit = Unit.INSTANCE;
        }
        Object putClientId = this.userLocalDataStore.putClientId(str, continuation);
        return putClientId == h.getCOROUTINE_SUSPENDED() ? putClientId : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.session.ClientIdProvider
    public void setClientIdSync(String clientId) {
        Intrinsics.d(clientId, "clientId");
        if (clientId.length() > 0) {
            synchronized (this.lock) {
                setCurrentClientIdLocked(clientId);
                this.userLocalDataStore.putClientIdSync(clientId);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.core.session.ClientIdProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object warmUpClientId(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.core.session.ClientIdProviderImpl$warmUpClientId$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.core.session.ClientIdProviderImpl$warmUpClientId$1 r0 = (com.deliveryhero.perseus.core.session.ClientIdProviderImpl$warmUpClientId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.core.session.ClientIdProviderImpl$warmUpClientId$1 r0 = new com.deliveryhero.perseus.core.session.ClientIdProviderImpl$warmUpClientId$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L58
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            java.lang.Object r5 = r4.lock
            monitor-enter(r5)
            java.lang.String r2 = r4.getCachedClientIdLocked()     // Catch: java.lang.Throwable -> L48
            if (r2 == 0) goto L4a
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L48
            if (r2 != 0) goto L44
            goto L4a
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            monitor-exit(r5)
            return r0
        L48:
            r0 = move-exception
            goto L81
        L4a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            monitor-exit(r5)
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore r5 = r4.userLocalDataStore
            r0.label = r3
            java.lang.Object r5 = r5.getClientId(r0)
            if (r5 != r1) goto L58
            return r1
        L58:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L7e
            int r0 = r5.length()
            if (r0 != 0) goto L63
            goto L7e
        L63:
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            java.lang.String r1 = r4.getCachedClientIdLocked()     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L75
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L78
            goto L75
        L73:
            r5 = move-exception
            goto L7c
        L75:
            r4.setCurrentClientIdLocked(r5)     // Catch: java.lang.Throwable -> L73
        L78:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L73
            monitor-exit(r0)
            goto L7e
        L7c:
            monitor-exit(r0)
            throw r5
        L7e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L81:
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.session.ClientIdProviderImpl.warmUpClientId(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
