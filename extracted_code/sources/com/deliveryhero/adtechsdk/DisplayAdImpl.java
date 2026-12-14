package com.deliveryhero.adtechsdk;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.AdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.tracker.DisplayAdTracker;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0018H\u0016J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0016J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0%2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010&J\u0006\u0010'\u001a\u00020\u001cJ\"\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0010\u0010.\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\rH\u0016J\b\u0010/\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/deliveryhero/adtechsdk/DisplayAdImpl;", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "session", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "friendlyObstructionsHandler", "Lcom/deliveryhero/adtechsdk/FriendlyObstructionsHandler;", "adTracker", "Lcom/deliveryhero/adtechsdk/tracker/DisplayAdTracker;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;Lcom/deliveryhero/adtechsdk/FriendlyObstructionsHandler;Lcom/deliveryhero/adtechsdk/tracker/DisplayAdTracker;)V", "getAdTracker", "()Lcom/deliveryhero/adtechsdk/tracker/DisplayAdTracker;", "adView", "Landroid/view/View;", "getAdView", "()Landroid/view/View;", "creative", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "getCreative", "()Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "isTrackingViewability", "", "()Z", "presentationMode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "getPresentationMode", "()Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "initSession", "", "startTrackingViewability", "view", "mode", "stopTrackingViewability", "track", "trackerType", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;", "trackWithResult", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackLoaded", "addFriendlyObstruction", "friendlyObstruction", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "removeFriendlyObstruction", "dispose", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DisplayAdImpl implements DisplayAd {
    private final DisplayAdTracker adTracker;
    private final FriendlyObstructionsHandler friendlyObstructionsHandler;
    private final OpenMeasurementSession session;

    public DisplayAdImpl(OpenMeasurementSession session, FriendlyObstructionsHandler friendlyObstructionsHandler, DisplayAdTracker adTracker) {
        Intrinsics.d(session, "session");
        Intrinsics.d(friendlyObstructionsHandler, "friendlyObstructionsHandler");
        Intrinsics.d(adTracker, "adTracker");
        this.session = session;
        this.friendlyObstructionsHandler = friendlyObstructionsHandler;
        this.adTracker = adTracker;
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void addFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        Intrinsics.d(type, "type");
        this.friendlyObstructionsHandler.addFriendlyObstruction(friendlyObstruction, type, reason);
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd, dl.Y
    public void dispose() {
        this.friendlyObstructionsHandler.dispose();
        getAdTracker().stopTrackingViewability$adtechsdk_core_release();
        this.session.finish();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public View getAdView() {
        return this.session.getAdView();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public Creative getCreative() {
        return this.session.getCreative();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public PresentationMode getPresentationMode() {
        return getAdTracker().getPresentationMode();
    }

    public final void initSession() {
        this.session.start();
        this.friendlyObstructionsHandler.addAndListenGlobalFriendlyObstructions();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public boolean isTrackingViewability() {
        return this.session.isTrackingViewability();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void removeFriendlyObstruction(View view) {
        Intrinsics.d(view, "view");
        this.friendlyObstructionsHandler.removeFriendlyObstruction(view);
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void startTrackingViewability(View view, PresentationMode mode) {
        Intrinsics.d(view, "view");
        Intrinsics.d(mode, "mode");
        getAdTracker().startTrackingViewability$adtechsdk_core_release(view, mode);
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void stopTrackingViewability(View view) {
        Intrinsics.d(view, "view");
        getAdTracker().stopTrackingViewability$adtechsdk_core_release(view);
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void track(AdTrackerType trackerType) {
        Intrinsics.d(trackerType, "trackerType");
        getAdTracker().track$adtechsdk_core_release(trackerType);
    }

    public final void trackLoaded() {
        getAdTracker().trackLoaded$adtechsdk_core_release();
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public Object trackWithResult(AdTrackerType adTrackerType, Continuation<? super AdtechResult<Unit>> continuation) {
        return getAdTracker().trackWithResult$adtechsdk_core_release(adTrackerType, continuation);
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public DisplayAdTracker getAdTracker() {
        return this.adTracker;
    }

    @Override // com.deliveryhero.adtechsdk.DisplayAd
    public void stopTrackingViewability() {
        getAdTracker().stopTrackingViewability$adtechsdk_core_release();
    }
}
