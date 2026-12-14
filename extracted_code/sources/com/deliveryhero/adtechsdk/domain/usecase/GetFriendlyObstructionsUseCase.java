package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;", "", "friendlyObstructionRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;)V", "invoke", "Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection;", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GetFriendlyObstructionsUseCase {
    private final FriendlyObstructionRepository friendlyObstructionRepository;

    public GetFriendlyObstructionsUseCase(FriendlyObstructionRepository friendlyObstructionRepository) {
        Intrinsics.d(friendlyObstructionRepository, "friendlyObstructionRepository");
        this.friendlyObstructionRepository = friendlyObstructionRepository;
    }

    public final ObservableCollection<FriendlyObstruction> invoke() {
        return this.friendlyObstructionRepository.getAll();
    }
}
