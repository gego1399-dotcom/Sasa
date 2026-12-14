package com.deliveryhero.adtechsdk;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.AdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.tracker.VideoAdTracker;
import com.huawei.hms.flutter.map.constants.Param;
import dl.Y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\nJ\u000f\u0010\u001b\u001a\u00020\u0006H&¢\u0006\u0004\b\u001b\u0010\u000bR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8gX¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/deliveryhero/adtechsdk/DisplayAd;", "Ldl/Y;", "Landroid/view/View;", "view", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "mode", "", "startTrackingViewability", "(Landroid/view/View;Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;)V", "stopTrackingViewability", "(Landroid/view/View;)V", "()V", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;", "trackerType", "track", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;)V", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "trackWithResult", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendlyObstruction", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "type", "", Param.REASON, "addFriendlyObstruction", "(Landroid/view/View;Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;Ljava/lang/String;)V", "removeFriendlyObstruction", "dispose", "getAdView", "()Landroid/view/View;", "adView", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "getCreative", "()Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "creative", "Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;", "getAdTracker", "()Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;", "adTracker", "", "isTrackingViewability", "()Z", "getPresentationMode", "()Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "presentationMode", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public interface DisplayAd extends Y {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void addFriendlyObstruction$default(DisplayAd displayAd, View view, FriendlyObstructionType friendlyObstructionType, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFriendlyObstruction");
            }
            if ((i10 & 4) != 0) {
                str = null;
            }
            displayAd.addFriendlyObstruction(view, friendlyObstructionType, str);
        }

        public static /* synthetic */ void startTrackingViewability$default(DisplayAd displayAd, View view, PresentationMode presentationMode, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTrackingViewability");
            }
            if ((i10 & 2) != 0) {
                presentationMode = PresentationMode.NORMAL;
            }
            displayAd.startTrackingViewability(view, presentationMode);
        }
    }

    void addFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason);

    @Override // dl.Y
    void dispose();

    VideoAdTracker getAdTracker();

    View getAdView();

    Creative getCreative();

    PresentationMode getPresentationMode();

    boolean isTrackingViewability();

    void removeFriendlyObstruction(View view);

    void startTrackingViewability(View view, PresentationMode mode);

    void stopTrackingViewability();

    void stopTrackingViewability(View view);

    void track(AdTrackerType trackerType);

    Object trackWithResult(AdTrackerType adTrackerType, Continuation<? super AdtechResult<Unit>> continuation);
}
