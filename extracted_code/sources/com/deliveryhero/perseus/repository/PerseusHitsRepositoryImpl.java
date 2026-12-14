package com.deliveryhero.perseus.repository;

import Rh.C;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.data.local.db.entity.HitEventFactory;
import com.deliveryhero.perseus.data.remote.PerseusHitsRemoteDataStore;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import com.deliveryhero.perseus.data.remote.api.model.HitsResponse;
import com.deliveryhero.perseus.logger.PerseusLogger;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096@¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00112\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/deliveryhero/perseus/repository/PerseusHitsRepositoryImpl;", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "remoteDataStore", "Lcom/deliveryhero/perseus/data/remote/PerseusHitsRemoteDataStore;", "localDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "appSessionManager", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "clientIdProvider", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "factory", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEventFactory;", "perseusLogger", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "<init>", "(Lcom/deliveryhero/perseus/data/remote/PerseusHitsRemoteDataStore;Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;Lcom/deliveryhero/perseus/core/session/AppSessionManager;Lcom/deliveryhero/perseus/core/session/ClientIdProvider;Lcom/deliveryhero/perseus/data/local/db/entity/HitEventFactory;Lcom/deliveryhero/perseus/logger/PerseusLogger;)V", "insertEvents", "", "events", "", "Lcom/deliveryhero/perseus/PerseusEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHitEvents", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseusHits", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "hitRequest", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "(Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHits", "hitValues", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusHitsRepositoryImpl implements PerseusHitsRepository {
    private final AppSessionManager appSessionManager;
    private final ClientIdProvider clientIdProvider;
    private final HitEventFactory factory;
    private final PerseusHitsLocalDataStore localDataStore;
    private final PerseusLogger perseusLogger;
    private final PerseusHitsRemoteDataStore remoteDataStore;

    public PerseusHitsRepositoryImpl(PerseusHitsRemoteDataStore remoteDataStore, PerseusHitsLocalDataStore localDataStore, AppSessionManager appSessionManager, ClientIdProvider clientIdProvider, HitEventFactory factory, PerseusLogger perseusLogger) {
        Intrinsics.d(remoteDataStore, "remoteDataStore");
        Intrinsics.d(localDataStore, "localDataStore");
        Intrinsics.d(appSessionManager, "appSessionManager");
        Intrinsics.d(clientIdProvider, "clientIdProvider");
        Intrinsics.d(factory, "factory");
        Intrinsics.d(perseusLogger, "perseusLogger");
        this.remoteDataStore = remoteDataStore;
        this.localDataStore = localDataStore;
        this.appSessionManager = appSessionManager;
        this.clientIdProvider = clientIdProvider;
        this.factory = factory;
        this.perseusLogger = perseusLogger;
    }

    @Override // com.deliveryhero.perseus.repository.PerseusHitsRepository
    public void deleteHits(List<HitEvent> hitValues) {
        Intrinsics.d(hitValues, "hitValues");
        this.localDataStore.deleteHitEvents(hitValues);
        PerseusLogger.i$default(this.perseusLogger, C.j(hitValues.size(), "Deleting ", " events"), null, false, 6, null);
    }

    @Override // com.deliveryhero.perseus.repository.PerseusHitsRepository
    public Object getHitEvents(Continuation<? super List<HitEvent>> continuation) {
        return this.localDataStore.getNextEvents(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r1 == r3) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0100 -> B:18:0x0106). Please report as a decompilation issue!!! */
    @Override // com.deliveryhero.perseus.repository.PerseusHitsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object insertEvents(java.util.List<com.deliveryhero.perseus.PerseusEvent> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.repository.PerseusHitsRepositoryImpl.insertEvents(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.repository.PerseusHitsRepository
    public Object perseusHits(HitsRequest hitsRequest, Continuation<? super HitsResponse> continuation) {
        return this.remoteDataStore.sendEventsHits(hitsRequest, continuation);
    }
}
