package com.deliveryhero.adtechsdk.domain.model;

import android.view.View;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0016H&J\"\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0016H&J\b\u0010\"\u001a\u00020\u0016H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "", "adView", "Landroid/view/View;", "getAdView", "()Landroid/view/View;", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "getCreative", "()Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "isTrackingViewability", "", "()Z", "adEvents", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "getAdEvents", "()Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "mediaEvents", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "getMediaEvents", "()Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", "start", "", "startTrackingViewability", "view", "stopTrackingViewability", "addFriendlyObstruction", "friendlyObstruction", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "removeFriendlyObstruction", "removeAllFriendlyObstructions", "finish", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface OpenMeasurementSession {
    void addFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason);

    void finish();

    OpenMeasurementAdTracker getAdEvents();

    View getAdView();

    Creative getCreative();

    OpenMeasurementMediaTracker getMediaEvents();

    boolean isTrackingViewability();

    void removeAllFriendlyObstructions();

    void removeFriendlyObstruction(View friendlyObstruction);

    void start();

    void startTrackingViewability(View view);

    void stopTrackingViewability();
}
