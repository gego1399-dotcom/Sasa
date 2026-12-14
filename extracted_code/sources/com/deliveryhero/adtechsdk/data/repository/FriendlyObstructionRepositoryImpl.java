package com.deliveryhero.adtechsdk.data.repository;

import android.view.View;
import ci.r;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository;
import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/FriendlyObstructionRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;", "<init>", "()V", "friendlyObstructions", "Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection;", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;", "add", "", "view", "Landroid/view/View;", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "applicableCreativeUuids", "", "remove", "removeAllGlobal", "getAll", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FriendlyObstructionRepositoryImpl implements FriendlyObstructionRepository {
    private final ObservableCollection<FriendlyObstruction> friendlyObstructions = new ObservableCollection<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAll$lambda$2(FriendlyObstruction it) {
        Intrinsics.d(it, "it");
        return it.getView$adtechsdk_core_release() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeAllGlobal$lambda$1(FriendlyObstruction it) {
        Intrinsics.d(it, "it");
        return it.isGlobal$adtechsdk_core_release();
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository
    public void add(View view, FriendlyObstructionType type, String reason, List<String> applicableCreativeUuids) {
        Intrinsics.d(view, "view");
        Intrinsics.d(type, "type");
        remove(view);
        this.friendlyObstructions.add(new FriendlyObstruction(view, type, reason, applicableCreativeUuids));
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository
    public ObservableCollection<FriendlyObstruction> getAll() {
        this.friendlyObstructions.removeAll(new r(11));
        return this.friendlyObstructions;
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository
    public void remove(View view) {
        FriendlyObstruction friendlyObstruction;
        Intrinsics.d(view, "view");
        Iterator<FriendlyObstruction> it = this.friendlyObstructions.iterator();
        while (true) {
            if (!it.hasNext()) {
                friendlyObstruction = null;
                break;
            } else {
                friendlyObstruction = it.next();
                if (Intrinsics.areEqual(friendlyObstruction.getView$adtechsdk_core_release(), view)) {
                    break;
                }
            }
        }
        A.a(this.friendlyObstructions).remove(friendlyObstruction);
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.FriendlyObstructionRepository
    public void removeAllGlobal() {
        this.friendlyObstructions.removeAll(new r(10));
    }
}
