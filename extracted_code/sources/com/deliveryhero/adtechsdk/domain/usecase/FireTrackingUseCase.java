package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory;
import com.deliveryhero.adtechsdk.domain.repository.TrackingRepository;
import dl.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086B¢\u0006\u0002\u0010\u000fJ:\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u00112\u001e\u0010\u0015\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00120\u0011H\u0002J,\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/FireTrackingUseCase;", "", "trackingRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/TrackingRepository;", "processorFactory", "Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorFactory;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/TrackingRepository;Lcom/deliveryhero/adtechsdk/domain/processor/ProcessorFactory;)V", "invoke", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "trackerType", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "(Lcom/deliveryhero/adtechsdk/domain/model/Creative;Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processResultErrors", "", "Lkotlin/Pair;", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;", "results", "getTraceAttributes", "", "", "tracker", "creativeUuid", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FireTrackingUseCase {
    private final ProcessorFactory processorFactory;
    private final TrackingRepository trackingRepository;

    public FireTrackingUseCase(TrackingRepository trackingRepository, ProcessorFactory processorFactory) {
        Intrinsics.d(trackingRepository, "trackingRepository");
        Intrinsics.d(processorFactory, "processorFactory");
        this.trackingRepository = trackingRepository;
        this.processorFactory = processorFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTraceAttributes(AdTracker tracker, InternalAdTrackerType trackerType, String creativeUuid) {
        C5222f c5222f = new C5222f();
        c5222f.put("tracker_type", trackerType.name());
        String tagVendor = tracker.getTagVendor();
        if (tagVendor != null) {
        }
        c5222f.put("creative_uuid", creativeUuid);
        return c5222f.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Pair<AdTracker, AdtechSDKError>> processResultErrors(List<? extends Pair<AdTracker, ? extends AdtechResult<Unit>>> results) {
        Pair pair;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = results.iterator();
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            AdTracker adTracker = (AdTracker) pair2.f50799a;
            AdtechResult adtechResult = (AdtechResult) pair2.f50800b;
            if (adtechResult instanceof AdtechResult.Success) {
                pair = null;
            } else {
                if (!(adtechResult instanceof AdtechResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = new Pair(adTracker, ((AdtechResult.Failure) adtechResult).getError());
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    public final Object invoke(Creative creative, InternalAdTrackerType internalAdTrackerType, Continuation<? super AdtechResult<Unit>> continuation) {
        return J.k(new FireTrackingUseCase$invoke$2(creative, internalAdTrackerType, this, null), continuation);
    }
}
