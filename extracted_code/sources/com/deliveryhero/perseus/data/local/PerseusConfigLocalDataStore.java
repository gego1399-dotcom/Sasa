package com.deliveryhero.perseus.data.local;

import com.deliveryhero.perseus.PerseusParamsConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u0004¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "", "getBatchDispatchHitsDelay", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxBackoffTime", "putBatchDispatchHitsDelay", "", "batchDispatchHitsDelay", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistConfiguration", "config", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveConfiguration", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusConfigLocalDataStore {
    Object getBatchDispatchHitsDelay(Continuation<? super Long> continuation);

    Object getMaxBackoffTime(Continuation<? super Long> continuation);

    Object persistConfiguration(PerseusParamsConfig perseusParamsConfig, Continuation<? super Unit> continuation);

    Object putBatchDispatchHitsDelay(long j10, Continuation<? super Unit> continuation);

    Object retrieveConfiguration(Continuation<? super PerseusParamsConfig> continuation);
}
