package com.deliveryhero.perseus.core.config;

import Bj.h;
import D.U;
import K.p;
import P.C0655c;
import c6.C1594g;
import com.deliveryhero.adtechsdk.di.b;
import com.deliveryhero.perseus.Consent;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.a;
import com.deliveryhero.perseus.constants.InfrastructureType;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.di.LoggerModule;
import com.deliveryhero.perseus.di.PerseusAppComponent;
import com.deliveryhero.perseus.f;
import com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker;
import com.deliveryhero.perseus.logger.PerseusLogger;
import dl.AbstractC3026C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0013J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0019\u0010\u0013J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u001b\u0010\u0013J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'J#\u0010*\u001a\u00020\u00112\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110(H\u0016¢\u0006\u0004\b*\u0010+J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b.\u0010/J\u0018\u00101\u001a\u00020\u00112\u0006\u00100\u001a\u00020\nH\u0096@¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\nH\u0096@¢\u0006\u0004\b3\u0010\u000eJ\u0018\u00105\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b5\u0010\u001eJ\u0018\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b7\u0010\u0013J\u0018\u0010:\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0096@¢\u0006\u0004\b:\u0010;J$\u0010<\u001a\u00020\u00112\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110(H\u0082@¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u0004\u0018\u00010\u00072\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110(H\u0002¢\u0006\u0004\b>\u0010?J\u0011\u0010@\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b@\u0010\tJ\u0017\u0010A\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\bA\u0010BJ\u0018\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u0007H\u0082@¢\u0006\u0004\bD\u0010%J\u0017\u0010E\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\bE\u0010BR\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010#\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010L¨\u0006M"}, d2 = {"Lcom/deliveryhero/perseus/core/config/DefaultPerseusConfigProvider;", "Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;", "<init>", "()V", "", "isConfigurationInitialized", "()Z", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "getConfigOrNull", "()Lcom/deliveryhero/perseus/PerseusParamsConfig;", "", "getRetentionTimeSync", "()J", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userId", "", "setUserId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryCode", "setCountryCode", "adjustId", "setAdjustId", "advertisingId", "setAdvertisingId", "globalEntityId", "setGlobalEntityId", "debounceSessionLocalStorage", "setDebounceSessionLocalStorage", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/Consent;", "consent", "setConsent", "(Lcom/deliveryhero/perseus/Consent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "config", "updateConfig", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConfigSync", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;)V", "Lkotlin/Function1;", "update", "mutateConfigSync", "(Lkotlin/jvm/functions/Function1;)V", "", "batchSize", "setBatchSize", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retentionTime", "setRetentionTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRetentionTime", "debuggable", "setDebuggable", "firebaseInstanceId", "setFirebaseInstanceId", "Lcom/deliveryhero/perseus/constants/InfrastructureType;", "infrastructureType", "setInfrastructureType", "(Lcom/deliveryhero/perseus/constants/InfrastructureType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mutateConfigAsync", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mutateConfigSnapshot", "(Lkotlin/jvm/functions/Function1;)Lcom/deliveryhero/perseus/PerseusParamsConfig;", "getInitializedConfigOrNull", "storeConfig", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;)Lcom/deliveryhero/perseus/PerseusParamsConfig;", "snapshot", "persistSnapshot", "copyConfig", "", "configLock", "Ljava/lang/Object;", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "persistenceWorker", "Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DefaultPerseusConfigProvider implements PerseusConfigProvider {
    private static PerseusParamsConfig config;
    public static final DefaultPerseusConfigProvider INSTANCE = new DefaultPerseusConfigProvider();
    private static final Object configLock = new Object();
    private static final SerialCoroutineWorker persistenceWorker = new SerialCoroutineWorker(new C1594g(18), new b(15));

    private DefaultPerseusConfigProvider() {
    }

    private final PerseusParamsConfig copyConfig(PerseusParamsConfig config2) {
        PerseusParamsConfig perseusParamsConfig = new PerseusParamsConfig(config2.getAdvertisingId(), config2.getAppId(), config2.getAppName(), config2.getAppVersionName(), config2.getAdjustId(), config2.getUaId(), config2.getEntity(), config2.getDebuggable(), config2.getBaseUrl(), config2.getBatchSize(), config2.getRetentionTime(), config2.getCountryCode(), config2.getUserId(), config2.getGlobalEntityId(), config2.getConsent(), config2.getClientId(), config2.getDebounceSessionLocalStorage(), config2.getAppBuildVersion(), config2.getRouting(), config2.getRechargeTo(), config2.getFirebaseInstanceId(), config2.getPriorityMapping(), config2.getDispatchDelay(), config2.getMaxBackoffTime(), config2.getTelemetryDelay(), config2.getInfrastructureType());
        perseusParamsConfig.setSdkVersionName$perseus_release(config2.getSdkVersionName());
        return perseusParamsConfig;
    }

    private final PerseusParamsConfig getInitializedConfigOrNull() {
        PerseusParamsConfig perseusParamsConfig;
        synchronized (configLock) {
            perseusParamsConfig = config;
            if (perseusParamsConfig == null) {
                perseusParamsConfig = null;
            } else if (perseusParamsConfig == null) {
                Intrinsics.k("config");
                throw null;
            }
        }
        return perseusParamsConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object mutateConfigAsync(Function1<? super PerseusParamsConfig, Unit> function1, Continuation<? super Unit> continuation) {
        Object submitAndAwait;
        PerseusParamsConfig mutateConfigSnapshot = mutateConfigSnapshot(function1);
        return (mutateConfigSnapshot != null && (submitAndAwait = persistenceWorker.submitAndAwait(new DefaultPerseusConfigProvider$mutateConfigAsync$2(mutateConfigSnapshot, null), continuation)) == h.getCOROUTINE_SUSPENDED()) ? submitAndAwait : Unit.INSTANCE;
    }

    private final PerseusParamsConfig mutateConfigSnapshot(Function1<? super PerseusParamsConfig, Unit> update) {
        PerseusParamsConfig perseusParamsConfig;
        synchronized (configLock) {
            try {
                PerseusParamsConfig perseusParamsConfig2 = config;
                perseusParamsConfig = null;
                if (perseusParamsConfig2 == null) {
                    PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
                } else {
                    if (perseusParamsConfig2 == null) {
                        Intrinsics.k("config");
                        throw null;
                    }
                    update.invoke(perseusParamsConfig2);
                    DefaultPerseusConfigProvider defaultPerseusConfigProvider = INSTANCE;
                    PerseusParamsConfig perseusParamsConfig3 = config;
                    if (perseusParamsConfig3 == null) {
                        Intrinsics.k("config");
                        throw null;
                    }
                    perseusParamsConfig = defaultPerseusConfigProvider.copyConfig(perseusParamsConfig3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return perseusParamsConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object persistSnapshot(PerseusParamsConfig perseusParamsConfig, Continuation<? super Unit> continuation) {
        if (PerseusAppComponent.INSTANCE.isInitialized()) {
            Object persistConfiguration = DataModule.INSTANCE.getPerseusConfigLocalDataStore().persistConfiguration(perseusParamsConfig, continuation);
            return persistConfiguration == h.getCOROUTINE_SUSPENDED() ? persistConfiguration : Unit.INSTANCE;
        }
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "Application context is missing, PerseusApp should be initialized!", null, false, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC3026C persistenceWorker$lambda$0() {
        return CoreModule.INSTANCE.getScheduler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit persistenceWorker$lambda$1(Throwable throwable) {
        Intrinsics.d(throwable, "throwable");
        PerseusLogger.e$default(LoggerModule.INSTANCE.getPerseusLogger(), "issue happened when persisting configuration", throwable, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAdjustId$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setAdjustId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setAdvertisingId$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setAdvertisingId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBatchSize$lambda$0(int i10, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setBatchSize(i10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConsent$lambda$0(Consent consent, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setConsent(consent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCountryCode$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setCountryCode(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDebounceSessionLocalStorage$lambda$0(boolean z5, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setDebounceSessionLocalStorage(z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setDebuggable$lambda$0(boolean z5, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setDebuggable(z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setFirebaseInstanceId$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setFirebaseInstanceId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setGlobalEntityId$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setGlobalEntityId(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setInfrastructureType$lambda$0(InfrastructureType infrastructureType, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setInfrastructureType(infrastructureType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setRetentionTime$lambda$0(long j10, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setRetentionTime(j10);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUserId$lambda$0(String str, PerseusParamsConfig mutateConfigAsync) {
        Intrinsics.d(mutateConfigAsync, "$this$mutateConfigAsync");
        mutateConfigAsync.setUserId(str);
        return Unit.INSTANCE;
    }

    private final PerseusParamsConfig storeConfig(PerseusParamsConfig config2) {
        PerseusParamsConfig copyConfig;
        synchronized (configLock) {
            DefaultPerseusConfigProvider defaultPerseusConfigProvider = INSTANCE;
            PerseusParamsConfig copyConfig2 = defaultPerseusConfigProvider.copyConfig(config2);
            config = copyConfig2;
            if (copyConfig2 == null) {
                Intrinsics.k("config");
                throw null;
            }
            copyConfig = defaultPerseusConfigProvider.copyConfig(copyConfig2);
        }
        return copyConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getConfig(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.PerseusParamsConfig> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$getConfig$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$getConfig$1 r0 = (com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$getConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$getConfig$1 r0 = new com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider$getConfig$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r7)
            goto L4a
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.PerseusParamsConfig r7 = r6.getInitializedConfigOrNull()
            if (r7 == 0) goto L3b
            return r7
        L3b:
            com.deliveryhero.perseus.di.DataModule r7 = com.deliveryhero.perseus.di.DataModule.INSTANCE
            com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl r7 = r7.getPerseusConfigLocalDataStore()
            r0.label = r3
            java.lang.Object r7 = r7.retrieveConfiguration(r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            com.deliveryhero.perseus.PerseusParamsConfig r7 = (com.deliveryhero.perseus.PerseusParamsConfig) r7
            java.lang.Object r1 = com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider.configLock
            monitor-enter(r1)
            com.deliveryhero.perseus.PerseusParamsConfig r0 = com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider.config     // Catch: java.lang.Throwable -> L5e
            r2 = 0
            if (r0 == 0) goto L61
            if (r0 == 0) goto L58
            monitor-exit(r1)
            return r0
        L58:
            java.lang.String r7 = "config"
            kotlin.jvm.internal.Intrinsics.k(r7)     // Catch: java.lang.Throwable -> L5e
            throw r2     // Catch: java.lang.Throwable -> L5e
        L5e:
            r0 = move-exception
            r7 = r0
            goto L8f
        L61:
            if (r7 == 0) goto L75
            com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider r0 = com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider.INSTANCE     // Catch: java.lang.Throwable -> L5e
            com.deliveryhero.perseus.PerseusParamsConfig r7 = r0.copyConfig(r7)     // Catch: java.lang.Throwable -> L5e
            com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider.config = r7     // Catch: java.lang.Throwable -> L5e
            if (r7 == 0) goto L6f
            monitor-exit(r1)
            return r7
        L6f:
            java.lang.String r7 = "config"
            kotlin.jvm.internal.Intrinsics.k(r7)     // Catch: java.lang.Throwable -> L5e
            throw r2     // Catch: java.lang.Throwable -> L5e
        L75:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r1)
            com.deliveryhero.perseus.di.LoggerModule r7 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r0 = r7.getPerseusLogger()
            java.lang.String r1 = "Application context is missing, PerseusApp should be initialized!"
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.e$default(r0, r1, r2, r3, r4, r5)
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Application context is missing, PerseusApp should be initialized!"
            r7.<init>(r0)
            throw r7
        L8f:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider.getConfig(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public PerseusParamsConfig getConfigOrNull() {
        PerseusParamsConfig perseusParamsConfig;
        synchronized (configLock) {
            perseusParamsConfig = config;
            if (perseusParamsConfig == null) {
                perseusParamsConfig = null;
            } else if (perseusParamsConfig == null) {
                Intrinsics.k("config");
                throw null;
            }
        }
        return perseusParamsConfig;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object getRetentionTime(Continuation<? super Long> continuation) {
        return new Long(getRetentionTimeSync());
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public long getRetentionTimeSync() {
        long j10;
        synchronized (configLock) {
            try {
                PerseusParamsConfig perseusParamsConfig = config;
                if (perseusParamsConfig == null) {
                    j10 = 30;
                } else {
                    if (perseusParamsConfig == null) {
                        Intrinsics.k("config");
                        throw null;
                    }
                    j10 = perseusParamsConfig.getRetentionTime();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j10;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public boolean isConfigurationInitialized() {
        return config != null;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public void mutateConfigSync(Function1<? super PerseusParamsConfig, Unit> update) {
        Intrinsics.d(update, "update");
        PerseusParamsConfig mutateConfigSnapshot = mutateConfigSnapshot(update);
        if (mutateConfigSnapshot == null) {
            return;
        }
        persistenceWorker.submit(new DefaultPerseusConfigProvider$mutateConfigSync$1(mutateConfigSnapshot, null));
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setAdjustId(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 15), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setAdvertisingId(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 13), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setBatchSize(int i10, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new p(i10, 2), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setConsent(Consent consent, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new a(consent, 2), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setCountryCode(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 10), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setDebounceSessionLocalStorage(boolean z5, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new f(z5, 3), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setDebuggable(boolean z5, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new f(z5, 2), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setFirebaseInstanceId(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 11), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setGlobalEntityId(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 14), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setInfrastructureType(InfrastructureType infrastructureType, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new W7.p(11, infrastructureType), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setRetentionTime(long j10, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new C0655c(j10, 6), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object setUserId(String str, Continuation<? super Unit> continuation) {
        Object mutateConfigAsync = mutateConfigAsync(new U(str, 12), continuation);
        return mutateConfigAsync == h.getCOROUTINE_SUSPENDED() ? mutateConfigAsync : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public Object updateConfig(PerseusParamsConfig perseusParamsConfig, Continuation<? super Unit> continuation) {
        Object submitAndAwait = persistenceWorker.submitAndAwait(new DefaultPerseusConfigProvider$updateConfig$2(storeConfig(perseusParamsConfig), null), continuation);
        return submitAndAwait == h.getCOROUTINE_SUSPENDED() ? submitAndAwait : Unit.INSTANCE;
    }

    @Override // com.deliveryhero.perseus.core.config.PerseusConfigProvider
    public void updateConfigSync(PerseusParamsConfig config2) {
        Intrinsics.d(config2, "config");
        persistenceWorker.submit(new DefaultPerseusConfigProvider$updateConfigSync$1(storeConfig(config2), null));
    }
}
