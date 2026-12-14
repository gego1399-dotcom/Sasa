package com.deliveryhero.perseus.di;

import O4.L;
import P4.w;
import android.content.Context;
import androidx.appcompat.widget.C1243n0;
import androidx.work.WorkManagerInitializer;
import c6.C1594g;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.db.entity.HitEventFactory;
import com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProviderImpl;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/deliveryhero/perseus/di/DataModule;", "", "<init>", "()V", "Lcom/deliveryhero/perseus/data/remote/PerseusHitsRemoteDataStoreImpl;", "getPerseusHitsRemoteDataStore", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "perseusHitsRepository", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStoreImpl;", "getPerseusHitsLocalDataStore", "()Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStoreImpl;", "Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProviderImpl;", "getPerseusHitsRequestProvider", "()Lcom/deliveryhero/perseus/hits/usecase/PerseusHitsRequestProviderImpl;", "repository", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStoreImpl;", "perseusConfigLocalDataStore$delegate", "Lkotlin/Lazy;", "getPerseusConfigLocalDataStore", "()Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStoreImpl;", "perseusConfigLocalDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "perseusUserLocalDataStore$delegate", "getPerseusUserLocalDataStore", "()Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "perseusUserLocalDataStore", "LO4/L;", "workManager$delegate", "getWorkManager", "()LO4/L;", "workManager", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DataModule {
    private static PerseusHitsRepository repository;
    public static final DataModule INSTANCE = new DataModule();

    /* renamed from: perseusConfigLocalDataStore$delegate, reason: from kotlin metadata */
    private static final Lazy perseusConfigLocalDataStore = LazyKt.lazy(new C1594g(25));

    /* renamed from: perseusUserLocalDataStore$delegate, reason: from kotlin metadata */
    private static final Lazy perseusUserLocalDataStore = LazyKt.lazy(new C1594g(26));

    /* renamed from: workManager$delegate, reason: from kotlin metadata */
    private static final Lazy workManager = LazyKt.lazy(new C1594g(27));

    private DataModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPerseusHitsRemoteDataStore(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.di.DataModule$getPerseusHitsRemoteDataStore$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.di.DataModule$getPerseusHitsRemoteDataStore$1 r0 = (com.deliveryhero.perseus.di.DataModule$getPerseusHitsRemoteDataStore$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.DataModule$getPerseusHitsRemoteDataStore$1 r0 = new com.deliveryhero.perseus.di.DataModule$getPerseusHitsRemoteDataStore$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.data.remote.api.PerseusHitsApi r0 = (com.deliveryhero.perseus.data.remote.api.PerseusHitsApi) r0
            kotlin.ResultKt.a(r7)
            goto L5c
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            kotlin.ResultKt.a(r7)
            goto L4a
        L3c:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.di.NetworkModule r7 = com.deliveryhero.perseus.di.NetworkModule.INSTANCE
            r0.label = r4
            java.lang.Object r7 = r7.perseusHitsApi(r0)
            if (r7 != r1) goto L4a
            goto L58
        L4a:
            com.deliveryhero.perseus.data.remote.api.PerseusHitsApi r7 = (com.deliveryhero.perseus.data.remote.api.PerseusHitsApi) r7
            com.deliveryhero.perseus.di.NetworkModule r2 = com.deliveryhero.perseus.di.NetworkModule.INSTANCE
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r0 = r2.retrofitBuilder$perseus_release(r0)
            if (r0 != r1) goto L59
        L58:
            return r1
        L59:
            r5 = r0
            r0 = r7
            r7 = r5
        L5c:
            com.deliveryhero.perseus.common.PerseusRetrofitBuilder r7 = (com.deliveryhero.perseus.common.PerseusRetrofitBuilder) r7
            com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl r1 = new com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl
            r1.<init>(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.DataModule.getPerseusHitsRemoteDataStore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Calendar getPerseusHitsRequestProvider$lambda$0() {
        return DatabaseModule.INSTANCE.clock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Calendar getPerseusHitsRequestProvider$lambda$1() {
        return DatabaseModule.INSTANCE.clock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PerseusConfigLocalDataStoreImpl perseusConfigLocalDataStore_delegate$lambda$0() {
        DatabaseModule databaseModule = DatabaseModule.INSTANCE;
        return new PerseusConfigLocalDataStoreImpl(databaseModule.getMemoryCache(), databaseModule.getUnencryptedLocalStorage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Calendar perseusHitsRepository$lambda$0() {
        return DatabaseModule.INSTANCE.clock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PerseusUserLocalDataStoreImpl perseusUserLocalDataStore_delegate$lambda$0() {
        DatabaseModule databaseModule = DatabaseModule.INSTANCE;
        return new PerseusUserLocalDataStoreImpl(databaseModule.getMemoryCache(), databaseModule.getUnencryptedLocalStorage(), new C1243n0(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Calendar perseusUserLocalDataStore_delegate$lambda$0$0() {
        return DatabaseModule.INSTANCE.clock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L workManager_delegate$lambda$0() {
        try {
            Context context = PerseusAppComponent.INSTANCE.getApplicationContext();
            Intrinsics.d(context, "context");
            return w.a(context);
        } catch (IllegalStateException e10) {
            PerseusLogger.i$default(LoggerModule.INSTANCE.getPerseusLogger(), "Failed to get work manager instance.\nThis probably caused by having the work manager disabled.\nReference: https://developer.android.com/develop/background-work/background-tasks/persistent/configuration/custom-configuration#remove-default", e10, false, 4, null);
            new WorkManagerInitializer();
            w a2 = WorkManagerInitializer.a(PerseusAppComponent.INSTANCE.getApplicationContext());
            Intrinsics.checkNotNull(a2);
            return a2;
        }
    }

    public final PerseusConfigLocalDataStoreImpl getPerseusConfigLocalDataStore() {
        return (PerseusConfigLocalDataStoreImpl) perseusConfigLocalDataStore.getValue();
    }

    public final PerseusHitsLocalDataStoreImpl getPerseusHitsLocalDataStore() {
        return new PerseusHitsLocalDataStoreImpl(DatabaseModule.INSTANCE.getTrackingDatabase());
    }

    public final PerseusHitsRequestProviderImpl getPerseusHitsRequestProvider() {
        CoreModule coreModule = CoreModule.INSTANCE;
        return new PerseusHitsRequestProviderImpl(coreModule.getAppSessionManager(), coreModule.getClientIdProvider(), coreModule.getDeviceInfoProvider(), new HitEventFactory(new C1243n0(7)), new C1243n0(6));
    }

    public final PerseusUserLocalDataStore getPerseusUserLocalDataStore() {
        return (PerseusUserLocalDataStore) perseusUserLocalDataStore.getValue();
    }

    public final L getWorkManager() {
        return (L) workManager.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object perseusHitsRepository(kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.repository.PerseusHitsRepository> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.di.DataModule$perseusHitsRepository$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.di.DataModule$perseusHitsRepository$1 r0 = (com.deliveryhero.perseus.di.DataModule$perseusHitsRepository$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.di.DataModule$perseusHitsRepository$1 r0 = new com.deliveryhero.perseus.di.DataModule$perseusHitsRepository$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            java.lang.Object r1 = r0.L$3
            com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl r1 = (com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl) r1
            java.lang.Object r2 = r0.L$2
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory r2 = (com.deliveryhero.perseus.data.local.db.entity.HitEventFactory) r2
            java.lang.Object r3 = r0.L$1
            com.deliveryhero.perseus.core.session.ClientIdProvider r3 = (com.deliveryhero.perseus.core.session.ClientIdProvider) r3
            java.lang.Object r0 = r0.L$0
            com.deliveryhero.perseus.core.session.AppSessionManager r0 = (com.deliveryhero.perseus.core.session.AppSessionManager) r0
            kotlin.ResultKt.a(r8)
            r5 = r2
            r4 = r3
            r3 = r0
            r2 = r1
            goto L85
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L45:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.repository.PerseusHitsRepository r8 = com.deliveryhero.perseus.di.DataModule.repository
            if (r8 == 0) goto L56
            if (r8 == 0) goto L4f
            return r8
        L4f:
            java.lang.String r8 = "repository"
            kotlin.jvm.internal.Intrinsics.k(r8)
            r8 = 0
            throw r8
        L56:
            com.deliveryhero.perseus.di.CoreModule r8 = com.deliveryhero.perseus.di.CoreModule.INSTANCE
            com.deliveryhero.perseus.core.session.AppSessionManager r2 = r8.getAppSessionManager()
            com.deliveryhero.perseus.core.session.ClientIdProvider r8 = r8.getClientIdProvider()
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory r4 = new com.deliveryhero.perseus.data.local.db.entity.HitEventFactory
            androidx.appcompat.widget.n0 r5 = new androidx.appcompat.widget.n0
            r6 = 5
            r5.<init>(r6)
            r4.<init>(r5)
            com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStoreImpl r5 = r7.getPerseusHitsLocalDataStore()
            r0.L$0 = r2
            r0.L$1 = r8
            r0.L$2 = r4
            r0.L$3 = r5
            r0.label = r3
            java.lang.Object r0 = r7.getPerseusHitsRemoteDataStore(r0)
            if (r0 != r1) goto L80
            return r1
        L80:
            r3 = r2
            r2 = r5
            r5 = r4
            r4 = r8
            r8 = r0
        L85:
            r1 = r8
            com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl r1 = (com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStoreImpl) r1
            com.deliveryhero.perseus.di.LoggerModule r8 = com.deliveryhero.perseus.di.LoggerModule.INSTANCE
            com.deliveryhero.perseus.logger.PerseusLogger r6 = r8.getPerseusLogger()
            com.deliveryhero.perseus.repository.PerseusHitsRepositoryImpl r0 = new com.deliveryhero.perseus.repository.PerseusHitsRepositoryImpl
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.deliveryhero.perseus.di.DataModule.repository = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.di.DataModule.perseusHitsRepository(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
