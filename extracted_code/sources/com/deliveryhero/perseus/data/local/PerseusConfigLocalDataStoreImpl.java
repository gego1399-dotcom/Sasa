package com.deliveryhero.perseus.data.local;

import c6.C1594g;
import com.deliveryhero.adtechsdk.di.b;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.persistence.cache.MemoryCache;
import dl.AbstractC3026C;
import f2.AbstractC3257g;
import f2.C3255e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0097@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0097@¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0097@¢\u0006\u0004\b\u0018\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStoreImpl;", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "Lcom/deliveryhero/persistence/cache/MemoryCache;", "memoryCache", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lf2/e;", "Lf2/g;", "localStorage", "<init>", "(Lcom/deliveryhero/persistence/cache/MemoryCache;Lcom/deliveryhero/perseus/data/local/LocalStorage;)V", "", "getBatchDispatchHitsDelay", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxBackoffTime", "batchDispatchHitsDelay", "", "putBatchDispatchHitsDelay", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putBatchDispatchHitsDelaySync", "(J)V", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "config", "persistConfiguration", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveConfiguration", "Lcom/deliveryhero/persistence/cache/MemoryCache;", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "persistenceWorker", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusConfigLocalDataStoreImpl implements PerseusConfigLocalDataStore {
    private static final String BATCH_DISPATCH_HITS_DELAY_KEY = "batch_dispatch_hits_delay";
    private static final String PERSEUS_CONFIG_KEY = "perseus_config_key";
    private final LocalStorage<C3255e, AbstractC3257g> localStorage;
    private final MemoryCache memoryCache;
    private final SerialCoroutineWorker persistenceWorker;

    public PerseusConfigLocalDataStoreImpl(MemoryCache memoryCache, LocalStorage<C3255e, AbstractC3257g> localStorage) {
        Intrinsics.d(memoryCache, "memoryCache");
        Intrinsics.d(localStorage, "localStorage");
        this.memoryCache = memoryCache;
        this.localStorage = localStorage;
        this.persistenceWorker = new SerialCoroutineWorker(new C1594g(19), new b(16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3026C persistenceWorker$lambda$0() {
        return CoreModule.INSTANCE.getScheduler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persistenceWorker$lambda$1(Throwable throwable) {
        Intrinsics.d(throwable, "throwable");
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "issue happened when persisting batch dispatch hits delay", throwable, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        if (r10 != r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBatchDispatchHitsDelay(kotlin.coroutines.Continuation<? super java.lang.Long> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getBatchDispatchHitsDelay$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getBatchDispatchHitsDelay$1 r0 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getBatchDispatchHitsDelay$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getBatchDispatchHitsDelay$1 r0 = new com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getBatchDispatchHitsDelay$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            java.lang.String r5 = "batch_dispatch_hits_delay"
            r6 = 0
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r1 = r0.L$2
            java.lang.Long r1 = (java.lang.Long) r1
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L3b
            goto La9
        L3b:
            r10 = move-exception
            goto Lbd
        L3e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L46:
            int r2 = r0.I$1
            int r4 = r0.I$0
            java.lang.Object r7 = r0.L$2
            java.lang.Long r7 = (java.lang.Long) r7
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r7 = (com.deliveryhero.perseus.internal.DiskIoGuard) r7
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L3b
            goto L8c
        L5a:
            kotlin.ResultKt.a(r10)
            com.deliveryhero.perseus.internal.DiskIoGuard r10 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r2 = "Perseus.config.getBatchDispatchHitsDelay"
            r10.assertNotMainThread(r2)
            android.os.Trace.beginSection(r2)
            com.deliveryhero.persistence.cache.MemoryCache r10 = r9.memoryCache     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r10 = r10.get(r5)     // Catch: java.lang.Throwable -> L3b
            java.lang.Long r10 = (java.lang.Long) r10     // Catch: java.lang.Throwable -> L3b
            if (r10 != 0) goto Lb0
            com.deliveryhero.perseus.di.CoreModule r10 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L3b
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r10 = r10.getPerseusConfigProvider()     // Catch: java.lang.Throwable -> L3b
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3b
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L3b
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L3b
            r0.I$1 = r2     // Catch: java.lang.Throwable -> L3b
            r0.label = r4     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r10 = r10.getConfig(r0)     // Catch: java.lang.Throwable -> L3b
            if (r10 != r1) goto L8b
            goto La8
        L8b:
            r4 = r2
        L8c:
            com.deliveryhero.perseus.PerseusParamsConfig r10 = (com.deliveryhero.perseus.PerseusParamsConfig) r10     // Catch: java.lang.Throwable -> L3b
            long r7 = r10.getDispatchDelay()     // Catch: java.lang.Throwable -> L3b
            com.deliveryhero.perseus.data.local.LocalStorage<f2.e, f2.g> r10 = r9.localStorage     // Catch: java.lang.Throwable -> L3b
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3b
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L3b
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L3b
            r0.I$0 = r4     // Catch: java.lang.Throwable -> L3b
            r0.I$1 = r2     // Catch: java.lang.Throwable -> L3b
            r0.J$0 = r7     // Catch: java.lang.Throwable -> L3b
            r0.label = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r10 = r10.getLong(r5, r7, r0)     // Catch: java.lang.Throwable -> L3b
            if (r10 != r1) goto La9
        La8:
            return r1
        La9:
            java.lang.Long r10 = (java.lang.Long) r10     // Catch: java.lang.Throwable -> L3b
            com.deliveryhero.persistence.cache.MemoryCache r0 = r9.memoryCache     // Catch: java.lang.Throwable -> L3b
            r0.put(r5, r10)     // Catch: java.lang.Throwable -> L3b
        Lb0:
            long r0 = r10.longValue()     // Catch: java.lang.Throwable -> L3b
            java.lang.Long r10 = new java.lang.Long     // Catch: java.lang.Throwable -> L3b
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            android.os.Trace.endSection()
            return r10
        Lbd:
            android.os.Trace.endSection()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl.getBatchDispatchHitsDelay(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getMaxBackoffTime(kotlin.coroutines.Continuation<? super java.lang.Long> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getMaxBackoffTime$1
            if (r0 == 0) goto L13
            r0 = r5
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getMaxBackoffTime$1 r0 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getMaxBackoffTime$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getMaxBackoffTime$1 r0 = new com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$getMaxBackoffTime$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            com.deliveryhero.perseus.di.CoreModule r5 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.config.PerseusConfigProvider r5 = r5.getPerseusConfigProvider()
            r0.label = r3
            java.lang.Object r5 = r5.getConfig(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            com.deliveryhero.perseus.PerseusParamsConfig r5 = (com.deliveryhero.perseus.PerseusParamsConfig) r5
            long r0 = r5.getMaxBackoffTime()
            java.lang.Long r5 = new java.lang.Long
            r5.<init>(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl.getMaxBackoffTime(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object persistConfiguration(com.deliveryhero.perseus.PerseusParamsConfig r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "perseus_config_key"
            boolean r1 = r7 instanceof com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$persistConfiguration$1
            if (r1 == 0) goto L15
            r1 = r7
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$persistConfiguration$1 r1 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$persistConfiguration$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$persistConfiguration$1 r1 = new com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$persistConfiguration$1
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
            com.deliveryhero.perseus.PerseusParamsConfig r6 = (com.deliveryhero.perseus.PerseusParamsConfig) r6
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Throwable -> L37
            goto L79
        L37:
            r6 = move-exception
            goto L81
        L39:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L41:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.internal.DiskIoGuard r7 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r3 = "Perseus.config.persistConfiguration"
            r7.assertNotMainThread(r3)
            android.os.Trace.beginSection(r3)
            com.deliveryhero.persistence.cache.MemoryCache r7 = r5.memoryCache     // Catch: java.lang.Throwable -> L37
            r7.put(r0, r6)     // Catch: java.lang.Throwable -> L37
            com.deliveryhero.perseus.data.local.LocalStorage<f2.e, f2.g> r7 = r5.localStorage     // Catch: java.lang.Throwable -> L37
            com.deliveryhero.perseus.di.CoreModule r3 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L37
            com.google.gson.i r3 = r3.getGson()     // Catch: java.lang.Throwable -> L37
            java.lang.String r6 = r3.h(r6)     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.c(r6, r3)     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.L$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.L$2 = r3     // Catch: java.lang.Throwable -> L37
            r3 = 0
            r1.I$0 = r3     // Catch: java.lang.Throwable -> L37
            r1.I$1 = r3     // Catch: java.lang.Throwable -> L37
            r1.label = r4     // Catch: java.lang.Throwable -> L37
            java.lang.Object r7 = r7.putString(r0, r6, r1)     // Catch: java.lang.Throwable -> L37
            if (r7 != r2) goto L79
            return r2
        L79:
            f2.g r7 = (f2.AbstractC3257g) r7     // Catch: java.lang.Throwable -> L37
            android.os.Trace.endSection()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L81:
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl.persistConfiguration(com.deliveryhero.perseus.PerseusParamsConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object putBatchDispatchHitsDelay(long r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "batch_dispatch_hits_delay"
            boolean r1 = r8 instanceof com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelay$1
            if (r1 == 0) goto L15
            r1 = r8
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelay$1 r1 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelay$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelay$1 r1 = new com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelay$1
            r1.<init>(r5, r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r6 = r1.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r1.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r6 = (com.deliveryhero.perseus.internal.DiskIoGuard) r6
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L33
            goto L6b
        L33:
            r6 = move-exception
            goto L73
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.internal.DiskIoGuard r8 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r3 = "Perseus.config.putBatchDispatchHitsDelay"
            r8.assertNotMainThread(r3)
            android.os.Trace.beginSection(r3)
            com.deliveryhero.persistence.cache.MemoryCache r8 = r5.memoryCache     // Catch: java.lang.Throwable -> L33
            java.lang.Long r3 = new java.lang.Long     // Catch: java.lang.Throwable -> L33
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L33
            r8.put(r0, r3)     // Catch: java.lang.Throwable -> L33
            com.deliveryhero.perseus.data.local.LocalStorage<f2.e, f2.g> r8 = r5.localStorage     // Catch: java.lang.Throwable -> L33
            r3 = 0
            r1.L$0 = r3     // Catch: java.lang.Throwable -> L33
            r1.L$1 = r3     // Catch: java.lang.Throwable -> L33
            r1.J$0 = r6     // Catch: java.lang.Throwable -> L33
            r3 = 0
            r1.I$0 = r3     // Catch: java.lang.Throwable -> L33
            r1.I$1 = r3     // Catch: java.lang.Throwable -> L33
            r1.label = r4     // Catch: java.lang.Throwable -> L33
            java.lang.Object r8 = r8.putLong(r0, r6, r1)     // Catch: java.lang.Throwable -> L33
            if (r8 != r2) goto L6b
            return r2
        L6b:
            f2.g r8 = (f2.AbstractC3257g) r8     // Catch: java.lang.Throwable -> L33
            android.os.Trace.endSection()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L73:
            android.os.Trace.endSection()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl.putBatchDispatchHitsDelay(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void putBatchDispatchHitsDelaySync(long batchDispatchHitsDelay) {
        this.memoryCache.put(BATCH_DISPATCH_HITS_DELAY_KEY, Long.valueOf(batchDispatchHitsDelay));
        this.persistenceWorker.submit(new PerseusConfigLocalDataStoreImpl$putBatchDispatchHitsDelaySync$1(this, batchDispatchHitsDelay, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:11:0x0034, B:12:0x0076, B:15:0x007c, B:21:0x0083, B:23:0x0096, B:25:0x009c, B:30:0x004f, B:32:0x005e), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object retrieveConfiguration(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.PerseusParamsConfig> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1 r0 = (com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1 r0 = new com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl$retrieveConfiguration$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            java.lang.String r5 = "perseus_config_key"
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r1 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.internal.DiskIoGuard r0 = (com.deliveryhero.perseus.internal.DiskIoGuard) r0
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L38
            goto L76
        L38:
            r8 = move-exception
            goto La5
        L3a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L42:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.internal.DiskIoGuard r8 = com.deliveryhero.perseus.internal.DiskIoGuard.INSTANCE
            java.lang.String r2 = "Perseus.config.retrieveConfiguration"
            r8.assertNotMainThread(r2)
            android.os.Trace.beginSection(r2)
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L38
            r8.<init>()     // Catch: java.lang.Throwable -> L38
            com.deliveryhero.persistence.cache.MemoryCache r2 = r7.memoryCache     // Catch: java.lang.Throwable -> L38
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L38
            r8.f50892a = r2     // Catch: java.lang.Throwable -> L38
            if (r2 != 0) goto L9c
            com.deliveryhero.perseus.data.local.LocalStorage<f2.e, f2.g> r2 = r7.localStorage     // Catch: java.lang.Throwable -> L38
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L38
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L38
            r0.L$2 = r8     // Catch: java.lang.Throwable -> L38
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L38
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L38
            r0.label = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r0 = r2.getString(r5, r0)     // Catch: java.lang.Throwable -> L38
            if (r0 != r1) goto L74
            return r1
        L74:
            r1 = r8
            r8 = r0
        L76:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L38
            if (r8 != 0) goto L7c
            java.lang.String r8 = ""
        L7c:
            int r0 = r8.length()     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L83
            goto La1
        L83:
            com.deliveryhero.perseus.di.CoreModule r0 = com.deliveryhero.perseus.di.CoreModule.INSTANCE     // Catch: java.lang.Throwable -> L38
            com.google.gson.i r0 = r0.getGson()     // Catch: java.lang.Throwable -> L38
            java.lang.Class<com.deliveryhero.perseus.PerseusParamsConfig> r2 = com.deliveryhero.perseus.PerseusParamsConfig.class
            java.lang.Object r8 = r0.c(r8, r2)     // Catch: java.lang.Throwable -> L38
            r1.f50892a = r8     // Catch: java.lang.Throwable -> L38
            r0 = r8
            com.deliveryhero.perseus.PerseusParamsConfig r0 = (com.deliveryhero.perseus.PerseusParamsConfig) r0     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L9b
            com.deliveryhero.persistence.cache.MemoryCache r0 = r7.memoryCache     // Catch: java.lang.Throwable -> L38
            r0.put(r5, r8)     // Catch: java.lang.Throwable -> L38
        L9b:
            r8 = r1
        L9c:
            java.lang.Object r8 = r8.f50892a     // Catch: java.lang.Throwable -> L38
            r4 = r8
            com.deliveryhero.perseus.PerseusParamsConfig r4 = (com.deliveryhero.perseus.PerseusParamsConfig) r4     // Catch: java.lang.Throwable -> L38
        La1:
            android.os.Trace.endSection()
            return r4
        La5:
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl.retrieveConfiguration(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
