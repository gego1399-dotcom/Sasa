package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import c6.C1594g;
import com.deliveryhero.adtechsdk.di.b;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.utils.Provider;
import com.deliveryhero.persistence.cache.MemoryCache;
import dl.AbstractC3026C;
import dl.G;
import dl.J;
import gl.C3438Z;
import gl.C3460v;
import gl.InterfaceC3431S;
import gl.a0;
import il.d;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0097@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0097@¢\u0006\u0004\b\u001d\u0010\u0016J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\u0018H\u0097@¢\u0006\u0004\b\u001f\u0010\u0016J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\rH\u0097@¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\rH\u0097@¢\u0006\u0004\b#\u0010\u0016J\u0010\u0010$\u001a\u00020\rH\u0097@¢\u0006\u0004\b$\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u001c\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStoreImpl;", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "Lcom/deliveryhero/persistence/cache/MemoryCache;", "memoryCache", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "localStorage", "Lcom/deliveryhero/perseus/utils/Provider;", "Ljava/util/Calendar;", "clock", "<init>", "(Lcom/deliveryhero/persistence/cache/MemoryCache;Lcom/deliveryhero/perseus/data/local/LocalStorage;Lcom/deliveryhero/perseus/utils/Provider;)V", "", "sessionId", "", "extractSessionCreationTimeStamp", "(Ljava/lang/String;)Ljava/lang/Long;", "getCachedClientId", "()Ljava/lang/String;", "getCachedSessionId", "getCachedSessionCreationTimeStamp", "()Ljava/lang/Long;", "getClientId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clientId", "", "putClientId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putClientIdSync", "(Ljava/lang/String;)V", "getSessionId", "putSessionId", "refreshSessionTimeStamp", "sessionOffset", "putSessionOffset", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSessionOffset", "getSessionCreationTimeStamp", "Lcom/deliveryhero/persistence/cache/MemoryCache;", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lcom/deliveryhero/perseus/utils/Provider;", "Lgl/S;", "refreshSessionFlow", "Lgl/S;", "putSessionOffsetFLow", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "clientIdPersistenceWorker", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "Ldl/G;", "scope", "Ldl/G;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusUserLocalDataStoreImpl implements PerseusUserLocalDataStore {
    private static final String CLIENT_ID_KEY = "client_id";
    private static final int SECONDS_IN_MINUTE = 60;
    private static final String SESSION_CREATION_TIMESTAMP_KEY = "session_creation_timestamp";
    public static final String SESSION_ID_KEY = "session_id";
    private static final String SESSION_OFFSET = "session_offset";
    private static final long SESSION_TIMEOUT_DURATION = 30;
    public static final String SESSION_TIMESTAMP_KEY = "session_timestamp";
    private final SerialCoroutineWorker clientIdPersistenceWorker;
    private final Provider<Calendar> clock;
    private final LocalStorage<?, ?> localStorage;
    private final MemoryCache memoryCache;
    private final InterfaceC3431S putSessionOffsetFLow;
    private final InterfaceC3431S refreshSessionFlow;
    private final G scope;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$1", f = "PerseusUserLocalDataStoreImpl.kt", l = {43}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements Function2 {
        long J$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PerseusUserLocalDataStoreImpl.this.new AnonymousClass1(continuation);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.a(obj);
                long timeInMillis = ((Calendar) PerseusUserLocalDataStoreImpl.this.clock.get()).getTimeInMillis();
                LocalStorage localStorage = PerseusUserLocalDataStoreImpl.this.localStorage;
                this.J$0 = timeInMillis;
                this.label = 1;
                if (localStorage.putLong(PerseusUserLocalDataStoreImpl.SESSION_TIMESTAMP_KEY, timeInMillis, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "sessionOffset", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$2", f = "PerseusUserLocalDataStoreImpl.kt", l = {51}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements Function2 {
        /* synthetic */ long J$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PerseusUserLocalDataStoreImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.J$0 = ((Number) obj).longValue();
            return anonymousClass2;
        }

        public final Object invoke(long j10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Long.valueOf(j10), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            long j10 = this.J$0;
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.a(obj);
                LocalStorage localStorage = PerseusUserLocalDataStoreImpl.this.localStorage;
                this.J$0 = j10;
                this.label = 1;
                if (localStorage.putLong(PerseusUserLocalDataStoreImpl.SESSION_OFFSET, j10, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Continuation<? super Unit>) obj2);
        }
    }

    public PerseusUserLocalDataStoreImpl(MemoryCache memoryCache, LocalStorage<?, ?> localStorage, Provider<Calendar> clock) {
        Intrinsics.d(memoryCache, "memoryCache");
        Intrinsics.d(localStorage, "localStorage");
        Intrinsics.d(clock, "clock");
        this.memoryCache = memoryCache;
        this.localStorage = localStorage;
        this.clock = clock;
        C3438Z b7 = a0.b(0, 1, null, 5);
        this.refreshSessionFlow = b7;
        C3438Z b8 = a0.b(0, 1, null, 5);
        this.putSessionOffsetFLow = b8;
        this.clientIdPersistenceWorker = new SerialCoroutineWorker(new C1594g(20), new b(17));
        d b10 = J.b(J.d());
        this.scope = b10;
        a0.r(new C3460v(a0.i(b7), new AnonymousClass1(null), 2), b10);
        a0.r(new C3460v(a0.i(b8), new AnonymousClass2(null), 2), b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3026C clientIdPersistenceWorker$lambda$0() {
        return CoreModule.INSTANCE.getScheduler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clientIdPersistenceWorker$lambda$1(Throwable throwable) {
        Intrinsics.d(throwable, "throwable");
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Failed to persist client id", throwable, false, 4, null);
        return Unit.INSTANCE;
    }

    private final Long extractSessionCreationTimeStamp(String sessionId) {
        if (sessionId == null || StringsKt.G1(sessionId) || !StringsKt.w1(sessionId, ".", false)) {
            return null;
        }
        return p.p1(StringsKt.Z1(sessionId, '.'));
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    public String getCachedClientId() {
        return (String) this.memoryCache.get(CLIENT_ID_KEY);
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    public Long getCachedSessionCreationTimeStamp() {
        return extractSessionCreationTimeStamp(getCachedSessionId());
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    public String getCachedSessionId() {
        return (String) this.memoryCache.get(SESSION_ID_KEY);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:11:0x0037, B:12:0x007d, B:14:0x0086, B:16:0x008c, B:24:0x0052, B:26:0x0061), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getClientId(kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getClientId$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getClientId$1 r0 = (com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getClientId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getClientId$1 r0 = new com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getClientId$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            java.lang.String r4 = "client_id"
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r1 = r0.L$3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref.ObjectRef) r2
            java.lang.Object r3 = r0.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L3b
            goto L7d
        L3b:
            r7 = move-exception
            goto L94
        L3d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L45:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.internal.DiskIoGuard r7 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r2 = "Perseus.user.getClientId"
            r7.assertNotMainThread(r2)
            android.os.Trace.beginSection(r2)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L3b
            r7.<init>()     // Catch: java.lang.Throwable -> L3b
            com.deliveryhero.persistence.cache.MemoryCache r2 = r6.memoryCache     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L3b
            r7.f50892a = r2     // Catch: java.lang.Throwable -> L3b
            if (r2 != 0) goto L8c
            com.deliveryhero.perseus.data.local.LocalStorage<?, ?> r2 = r6.localStorage     // Catch: java.lang.Throwable -> L3b
            r5 = 0
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L3b
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L3b
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L3b
            r0.L$3 = r7     // Catch: java.lang.Throwable -> L3b
            r5 = 0
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L3b
            r0.I$1 = r5     // Catch: java.lang.Throwable -> L3b
            r0.label = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r2.getString(r4, r0)     // Catch: java.lang.Throwable -> L3b
            if (r0 != r1) goto L7a
            return r1
        L7a:
            r1 = r7
            r2 = r1
            r7 = r0
        L7d:
            r1.f50892a = r7     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r7 = r2.f50892a     // Catch: java.lang.Throwable -> L3b
            r0 = r7
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L8b
            com.deliveryhero.persistence.cache.MemoryCache r0 = r6.memoryCache     // Catch: java.lang.Throwable -> L3b
            r0.put(r4, r7)     // Catch: java.lang.Throwable -> L3b
        L8b:
            r7 = r2
        L8c:
            java.lang.Object r7 = r7.f50892a     // Catch: java.lang.Throwable -> L3b
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L3b
            android.os.Trace.endSection()
            return r7
        L94:
            android.os.Trace.endSection()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.getClientId(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:12:0x0033, B:13:0x00a6, B:15:0x00b2, B:16:0x00c4, B:21:0x00b7, B:23:0x00bd, B:28:0x004f, B:29:0x0083, B:32:0x008f, B:36:0x0060, B:38:0x0066, B:39:0x006b), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSessionCreationTimeStamp(kotlin.coroutines.Continuation<? super java.lang.Long> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionCreationTimeStamp$1
            if (r0 == 0) goto L13
            r0 = r11
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionCreationTimeStamp$1 r0 = (com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionCreationTimeStamp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionCreationTimeStamp$1 r0 = new com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionCreationTimeStamp$1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L53
            if (r2 == r6) goto L43
            if (r2 != r5) goto L3b
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L38
            goto La6
        L38:
            r11 = move-exception
            goto Lcd
        L3b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L43:
            int r2 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r8 = (com.deliveryhero.perseus.internal.DiskIoGuard) r8
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L38
            goto L83
        L53:
            kotlin.ResultKt.a(r11)
            com.deliveryhero.perseus.internal.DiskIoGuard r11 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r2 = "Perseus.user.getSessionCreationTimeStamp"
            r11.assertNotMainThread(r2)
            android.os.Trace.beginSection(r2)
            java.lang.Long r11 = r10.getCachedSessionCreationTimeStamp()     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto L6b
            long r0 = r11.longValue()     // Catch: java.lang.Throwable -> L38
            goto Lc4
        L6b:
            com.deliveryhero.perseus.data.local.LocalStorage<?, ?> r11 = r10.localStorage     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "session_creation_timestamp"
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L38
            r8 = 0
            r0.I$0 = r8     // Catch: java.lang.Throwable -> L38
            r0.I$1 = r8     // Catch: java.lang.Throwable -> L38
            r0.label = r6     // Catch: java.lang.Throwable -> L38
            java.lang.Object r11 = r11.getLong(r2, r3, r0)     // Catch: java.lang.Throwable -> L38
            if (r11 != r1) goto L81
            goto La5
        L81:
            r2 = r8
            r6 = r2
        L83:
            java.lang.Number r11 = (java.lang.Number) r11     // Catch: java.lang.Throwable -> L38
            long r8 = r11.longValue()     // Catch: java.lang.Throwable -> L38
            int r11 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r11 == 0) goto L8f
            r0 = r8
            goto Lc4
        L8f:
            com.deliveryhero.perseus.data.local.LocalStorage<?, ?> r11 = r10.localStorage     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = "session_id"
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L38
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L38
            r0.I$1 = r2     // Catch: java.lang.Throwable -> L38
            r0.J$0 = r8     // Catch: java.lang.Throwable -> L38
            r0.label = r5     // Catch: java.lang.Throwable -> L38
            java.lang.Object r11 = r11.getString(r3, r0)     // Catch: java.lang.Throwable -> L38
            if (r11 != r1) goto La6
        La5:
            return r1
        La6:
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r10.getCachedSessionId()     // Catch: java.lang.Throwable -> L38
            java.lang.Long r0 = r10.extractSessionCreationTimeStamp(r0)     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto Lb7
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L38
            goto Lc4
        Lb7:
            java.lang.Long r11 = r10.extractSessionCreationTimeStamp(r11)     // Catch: java.lang.Throwable -> L38
            if (r11 == 0) goto Lc2
            long r0 = r11.longValue()     // Catch: java.lang.Throwable -> L38
            goto Lc4
        Lc2:
            r0 = -1
        Lc4:
            java.lang.Long r11 = new java.lang.Long     // Catch: java.lang.Throwable -> L38
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L38
            android.os.Trace.endSection()
            return r11
        Lcd:
            android.os.Trace.endSection()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.getSessionCreationTimeStamp(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSessionId(kotlin.coroutines.Continuation<? super java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.getSessionId(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSessionOffset(kotlin.coroutines.Continuation<? super java.lang.Long> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "session_offset"
            boolean r1 = r6 instanceof com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionOffset$1
            if (r1 == 0) goto L15
            r1 = r6
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionOffset$1 r1 = (com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionOffset$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionOffset$1 r1 = new com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$getSessionOffset$1
            r1.<init>(r5, r6)
        L1a:
            java.lang.Object r6 = r1.result
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            java.lang.Object r0 = r1.L$2
            java.lang.Long r0 = (java.lang.Long) r0
            java.lang.Object r0 = r1.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r0 = r1.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L37
            goto L76
        L37:
            r6 = move-exception
            goto L85
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L41:
            kotlin.ResultKt.a(r6)
            com.deliveryhero.perseus.internal.DiskIoGuard r6 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r3 = "Perseus.user.getSessionOffset"
            r6.assertNotMainThread(r3)
            android.os.Trace.beginSection(r3)
            com.deliveryhero.persistence.cache.MemoryCache r6 = r5.memoryCache     // Catch: java.lang.Throwable -> L37
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L37
            java.lang.Long r6 = (java.lang.Long) r6     // Catch: java.lang.Throwable -> L37
            if (r6 == 0) goto L5d
            long r0 = r6.longValue()     // Catch: java.lang.Throwable -> L37
            goto L7c
        L5d:
            com.deliveryhero.perseus.data.local.LocalStorage<?, ?> r6 = r5.localStorage     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.L$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$2 = r3     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.I$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.I$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.label = r4     // Catch: java.lang.Throwable -> L37
            r3 = 1
            java.lang.Object r6 = r6.getLong(r0, r3, r1)     // Catch: java.lang.Throwable -> L37
            if (r6 != r2) goto L76
            return r2
        L76:
            java.lang.Number r6 = (java.lang.Number) r6     // Catch: java.lang.Throwable -> L37
            long r0 = r6.longValue()     // Catch: java.lang.Throwable -> L37
        L7c:
            java.lang.Long r6 = new java.lang.Long     // Catch: java.lang.Throwable -> L37
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L37
            android.os.Trace.endSection()
            return r6
        L85:
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.getSessionOffset(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object putClientId(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "client_id"
            boolean r1 = r7 instanceof com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientId$1
            if (r1 == 0) goto L15
            r1 = r7
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientId$1 r1 = (com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientId$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientId$1 r1 = new com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl$putClientId$1
            r1.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r1.result
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L41
            if (r3 != r4) goto L39
            java.lang.Object r6 = r1.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r1.L$1
            com.deliveryhero.perseus.internal.DiskIoGuard r6 = (com.deliveryhero.perseus.internal.DiskIoGuard) r6
            java.lang.Object r6 = r1.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L37
            goto L6a
        L37:
            r6 = move-exception
            goto L70
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.internal.DiskIoGuard r7 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r3 = "Perseus.user.putClientId"
            r7.assertNotMainThread(r3)
            android.os.Trace.beginSection(r3)
            com.deliveryhero.persistence.cache.MemoryCache r7 = r5.memoryCache     // Catch: java.lang.Throwable -> L37
            r7.put(r0, r6)     // Catch: java.lang.Throwable -> L37
            com.deliveryhero.perseus.data.local.LocalStorage<?, ?> r7 = r5.localStorage     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.L$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$2 = r3     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.I$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.I$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.label = r4     // Catch: java.lang.Throwable -> L37
            java.lang.Object r6 = r7.putString(r0, r6, r1)     // Catch: java.lang.Throwable -> L37
            if (r6 != r2) goto L6a
            return r2
        L6a:
            android.os.Trace.endSection()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L70:
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.putClientId(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    public void putClientIdSync(String clientId) {
        Intrinsics.d(clientId, "clientId");
        this.memoryCache.put(CLIENT_ID_KEY, clientId);
        this.clientIdPersistenceWorker.submit(new PerseusUserLocalDataStoreImpl$putClientIdSync$1(this, clientId, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e0, code lost:
    
        if (r14.putLong(com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.SESSION_CREATION_TIMESTAMP_KEY, r5, r1) != r2) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object putSessionId(java.lang.String r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.putSessionId(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d3, code lost:
    
        if (r2.putLong(com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.SESSION_OFFSET, r10, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b6 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:16:0x0054, B:18:0x00ae, B:20:0x00b6, B:21:0x00d6, B:25:0x00c1, B:29:0x0036, B:31:0x0069, B:33:0x0080, B:36:0x0095), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:16:0x0054, B:18:0x00ae, B:20:0x00b6, B:21:0x00d6, B:25:0x00c1, B:29:0x0036, B:31:0x0069, B:33:0x0080, B:36:0x0095), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object putSessionOffset(long r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.putSessionOffset(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d9, code lost:
    
        if (r11.putLong(com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.SESSION_TIMESTAMP_KEY, r8, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b0 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:16:0x0052, B:17:0x00a8, B:19:0x00b0, B:20:0x00dc, B:24:0x00bb, B:28:0x0036, B:30:0x0063, B:32:0x0070, B:35:0x0091), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:16:0x0052, B:17:0x00a8, B:19:0x00b0, B:20:0x00dc, B:24:0x00bb, B:28:0x0036, B:30:0x0063, B:32:0x0070, B:35:0x0091), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object refreshSessionTimeStamp(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl.refreshSessionTimeStamp(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
