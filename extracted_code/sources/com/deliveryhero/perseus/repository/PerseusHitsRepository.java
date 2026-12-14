package com.deliveryhero.perseus.repository;

import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import com.deliveryhero.perseus.data.remote.api.model.HitsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H¦@¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "", "insertEvents", "", "events", "", "Lcom/deliveryhero/perseus/PerseusEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHitEvents", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseusHits", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "hitRequest", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "(Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHits", "hitValues", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusHitsRepository {
    void deleteHits(List<HitEvent> hitValues);

    Object getHitEvents(Continuation<? super List<HitEvent>> continuation);

    Object insertEvents(List<PerseusEvent> list, Continuation<? super Unit> continuation);

    Object perseusHits(HitsRequest hitsRequest, Continuation<? super HitsResponse> continuation);
}
