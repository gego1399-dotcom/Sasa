package com.deliveryhero.perseus.hits.usecase;

import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/hits/usecase/GetHitsUseCase;", "", "perseusHitsRepository", "Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;", "<init>", "(Lcom/deliveryhero/perseus/repository/PerseusHitsRepository;)V", "run", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GetHitsUseCase {
    private final PerseusHitsRepository perseusHitsRepository;

    public GetHitsUseCase(PerseusHitsRepository perseusHitsRepository) {
        Intrinsics.d(perseusHitsRepository, "perseusHitsRepository");
        this.perseusHitsRepository = perseusHitsRepository;
    }

    public final Object run(Continuation<? super List<HitEvent>> continuation) {
        return this.perseusHitsRepository.getHitEvents(continuation);
    }
}
