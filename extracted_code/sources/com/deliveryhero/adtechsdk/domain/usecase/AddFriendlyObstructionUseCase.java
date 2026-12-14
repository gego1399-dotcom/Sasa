package com.deliveryhero.adtechsdk.domain.usecase;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/AddFriendlyObstructionUseCase;", "", "friendlyObstructionRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;)V", "invoke", "", "friendlyObstruction", "Landroid/view/View;", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "applicableCreativeUuids", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AddFriendlyObstructionUseCase {
    private final FriendlyObstructionRepository friendlyObstructionRepository;

    public AddFriendlyObstructionUseCase(FriendlyObstructionRepository friendlyObstructionRepository) {
        Intrinsics.d(friendlyObstructionRepository, "friendlyObstructionRepository");
        this.friendlyObstructionRepository = friendlyObstructionRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void invoke$default(AddFriendlyObstructionUseCase addFriendlyObstructionUseCase, View view, FriendlyObstructionType friendlyObstructionType, String str, List list, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            list = null;
        }
        addFriendlyObstructionUseCase.invoke(view, friendlyObstructionType, str, list);
    }

    public final void invoke(View friendlyObstruction, FriendlyObstructionType type, String reason, List<String> applicableCreativeUuids) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        Intrinsics.d(type, "type");
        this.friendlyObstructionRepository.add(friendlyObstruction, type, reason, applicableCreativeUuids);
    }
}
