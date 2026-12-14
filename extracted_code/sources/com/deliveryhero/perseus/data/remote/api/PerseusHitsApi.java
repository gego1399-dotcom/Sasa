package com.deliveryhero.perseus.data.remote.api;

import Hm.a;
import Hm.k;
import Hm.o;
import Hm.s;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import com.deliveryhero.perseus.data.remote.api.model.HitsResponse;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/data/remote/api/PerseusHitsApi;", "", "sendEventsHits", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "endpoint", "", SentryBaseEvent.JsonKeys.REQUEST, "Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;", "(Ljava/lang/String;Lcom/deliveryhero/perseus/data/remote/api/model/HitsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusHitsApi {
    @k({"Content-Type: application/json"})
    @o("{endpoint}")
    Object sendEventsHits(@s(encoded = true, value = "endpoint") String str, @a HitsRequest hitsRequest, Continuation<? super HitsResponse> continuation);
}
