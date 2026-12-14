package com.deliveryhero.adtechsdk.domain.repository;

import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/TrackingRepository;", "", "track", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "adTracker", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface TrackingRepository {
    Object track(AdTracker adTracker, Continuation<? super AdtechResult<Unit>> continuation);
}
