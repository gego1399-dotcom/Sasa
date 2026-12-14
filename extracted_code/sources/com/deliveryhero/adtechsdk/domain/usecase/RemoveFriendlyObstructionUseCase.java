package com.deliveryhero.adtechsdk.domain.usecase;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/RemoveFriendlyObstructionUseCase;", "", "repository", "Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;)V", "invoke", "", "friendlyObstruction", "Landroid/view/View;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RemoveFriendlyObstructionUseCase {
    private final FriendlyObstructionRepository repository;

    public RemoveFriendlyObstructionUseCase(FriendlyObstructionRepository repository) {
        Intrinsics.d(repository, "repository");
        this.repository = repository;
    }

    public final void invoke(View friendlyObstruction) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        this.repository.remove(friendlyObstruction);
    }
}
