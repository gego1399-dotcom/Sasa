package B5;

import com.braze.Braze;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0195v implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f1607b;

    public /* synthetic */ C0195v(Braze braze, int i10) {
        this.f1606a = i10;
        this.f1607b = braze;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit requestContentCardsRefreshFromCache$lambda$76;
        Unit subscribeToChangeUserEvents$lambda$122;
        Unit subscribeToBannersUpdates$lambda$113;
        Unit refreshFeatureFlags$lambda$79;
        Unit subscribeToContentCardsUpdates$lambda$105;
        Unit subscribeToFeatureFlagsUpdates$lambda$109;
        switch (this.f1606a) {
            case 0:
                requestContentCardsRefreshFromCache$lambda$76 = Braze.requestContentCardsRefreshFromCache$lambda$76(this.f1607b);
                return requestContentCardsRefreshFromCache$lambda$76;
            case 1:
                subscribeToChangeUserEvents$lambda$122 = Braze.subscribeToChangeUserEvents$lambda$122(this.f1607b);
                return subscribeToChangeUserEvents$lambda$122;
            case 2:
                subscribeToBannersUpdates$lambda$113 = Braze.subscribeToBannersUpdates$lambda$113(this.f1607b);
                return subscribeToBannersUpdates$lambda$113;
            case 3:
                refreshFeatureFlags$lambda$79 = Braze.refreshFeatureFlags$lambda$79(this.f1607b);
                return refreshFeatureFlags$lambda$79;
            case 4:
                subscribeToContentCardsUpdates$lambda$105 = Braze.subscribeToContentCardsUpdates$lambda$105(this.f1607b);
                return subscribeToContentCardsUpdates$lambda$105;
            default:
                subscribeToFeatureFlagsUpdates$lambda$109 = Braze.subscribeToFeatureFlagsUpdates$lambda$109(this.f1607b);
                return subscribeToFeatureFlagsUpdates$lambda$109;
        }
    }
}
