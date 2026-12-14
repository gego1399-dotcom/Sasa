package com.deliveryhero.adtechsdk.domain.repository;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0003H&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/repository/FriendlyObstructionRepository;", "", "add", "", "view", "Landroid/view/View;", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "applicableCreativeUuids", "", "remove", "removeAllGlobal", "getAll", "Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection;", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface FriendlyObstructionRepository {
    void add(View view, FriendlyObstructionType type, String reason, List<String> applicableCreativeUuids);

    ObservableCollection<FriendlyObstruction> getAll();

    void remove(View view);

    void removeAllGlobal();
}
