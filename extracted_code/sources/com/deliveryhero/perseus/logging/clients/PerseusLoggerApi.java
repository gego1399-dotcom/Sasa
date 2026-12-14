package com.deliveryhero.perseus.logging.clients;

import Hm.a;
import Hm.k;
import Hm.o;
import com.deliveryhero.perseus.logging.types.BackLogInfoRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/logging/clients/PerseusLoggerApi;", "", "logBackInfo", "", "infoRequest", "Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "(Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus.logging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusLoggerApi {
    @k({"Content-Type: application/json"})
    @o("/v1/logging/queue/status")
    Object logBackInfo(@a BackLogInfoRequest backLogInfoRequest, Continuation<? super Unit> continuation);
}
