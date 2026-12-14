package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource;
import com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.repository.TrackingRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/TrackingRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/TrackingRepository;", "trackingRemoteDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/TrackingRemoteDataSource;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/TrackingRemoteDataSource;)V", "track", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "adTracker", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TrackingRepositoryImpl implements TrackingRepository {
    private final TrackingRemoteDataSource trackingRemoteDataSource;

    public TrackingRepositoryImpl(TrackingRemoteDataSource trackingRemoteDataSource) {
        Intrinsics.d(trackingRemoteDataSource, "trackingRemoteDataSource");
        this.trackingRemoteDataSource = trackingRemoteDataSource;
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.TrackingRepository
    public Object track(AdTracker adTracker, Continuation<? super AdtechResult<Unit>> continuation) {
        return ResultExtensionsKt.awaitResult(new TrackingRepositoryImpl$track$2(adTracker, this, null), continuation);
    }
}
