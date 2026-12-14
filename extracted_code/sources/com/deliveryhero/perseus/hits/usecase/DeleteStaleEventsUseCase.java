package com.deliveryhero.perseus.hits.usecase;

import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore;
import com.deliveryhero.perseus.di.CoreModule;
import dl.J;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/DeleteStaleEventsUseCase;", "", "localDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "<init>", "(Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;)V", "deleteStaleEvents", "", "currentTime", "Ljava/util/Calendar;", "retentionTime", "(Ljava/util/Calendar;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DeleteStaleEventsUseCase {
    private final PerseusHitsLocalDataStore localDataStore;

    public DeleteStaleEventsUseCase(PerseusHitsLocalDataStore localDataStore) {
        Intrinsics.d(localDataStore, "localDataStore");
        this.localDataStore = localDataStore;
    }

    public final Object deleteStaleEvents(Calendar calendar, int i10, Continuation<? super Integer> continuation) {
        return J.C(CoreModule.INSTANCE.getScheduler(), new DeleteStaleEventsUseCase$deleteStaleEvents$2(calendar, i10, this, null), continuation);
    }
}
