package B5;

import com.braze.Braze;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.BrazeUser;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0198y implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1615a;

    public /* synthetic */ C0198y(int i10) {
        this.f1615a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String _get_deviceId_$lambda$29;
        String requestContentCardsRefresh$lambda$74$lambda$73;
        String deserializeContentCard$lambda$144;
        String requestBannersRefresh$lambda$84;
        String requestLocationInitialization$lambda$152;
        String logFeatureFlagImpression$lambda$82;
        String publishError$lambda$204;
        String requestImmediateDataFlush$lambda$98;
        String cachedContentCards$lambda$142;
        String wipeData$lambda$36;
        String wipeData$lambda$40;
        String wipeData$lambda$44;
        String enableSdk$lambda$28;
        String enableSdk$lambda$29;
        String disableSdk$lambda$25;
        String disableSdk$lambda$26;
        String disableSdk$lambda$27;
        String stopInstance$lambda$51;
        String stopInstance$lambda$54$lambda$52;
        String stopInstance$lambda$54$lambda$53;
        String stopInstance$lambda$55;
        String requestTriggersIfInAppMessageTestPush$lambda$50;
        String enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21;
        String enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22;
        String enableMockNetworkRequestsAndDropEventsMode$lambda$24;
        String _get_activity_$lambda$0;
        String phoneNumber$lambda$33;
        String unsetCustomUserAttribute$lambda$59;
        String addToSubscriptionGroup$lambda$27;
        String country$lambda$19;
        switch (this.f1615a) {
            case 0:
                _get_deviceId_$lambda$29 = Braze._get_deviceId_$lambda$29();
                return _get_deviceId_$lambda$29;
            case 1:
                requestContentCardsRefresh$lambda$74$lambda$73 = Braze.requestContentCardsRefresh$lambda$74$lambda$73();
                return requestContentCardsRefresh$lambda$74$lambda$73;
            case 2:
                deserializeContentCard$lambda$144 = Braze.deserializeContentCard$lambda$144();
                return deserializeContentCard$lambda$144;
            case 3:
                requestBannersRefresh$lambda$84 = Braze.requestBannersRefresh$lambda$84();
                return requestBannersRefresh$lambda$84;
            case 4:
                requestLocationInitialization$lambda$152 = Braze.requestLocationInitialization$lambda$152();
                return requestLocationInitialization$lambda$152;
            case 5:
                logFeatureFlagImpression$lambda$82 = Braze.logFeatureFlagImpression$lambda$82();
                return logFeatureFlagImpression$lambda$82;
            case 6:
                publishError$lambda$204 = Braze.publishError$lambda$204();
                return publishError$lambda$204;
            case 7:
                requestImmediateDataFlush$lambda$98 = Braze.requestImmediateDataFlush$lambda$98();
                return requestImmediateDataFlush$lambda$98;
            case 8:
                cachedContentCards$lambda$142 = Braze.getCachedContentCards$lambda$142();
                return cachedContentCards$lambda$142;
            case 9:
                wipeData$lambda$36 = Braze.Companion.wipeData$lambda$36();
                return wipeData$lambda$36;
            case 10:
                wipeData$lambda$40 = Braze.Companion.wipeData$lambda$40();
                return wipeData$lambda$40;
            case 11:
                wipeData$lambda$44 = Braze.Companion.wipeData$lambda$44();
                return wipeData$lambda$44;
            case 12:
                enableSdk$lambda$28 = Braze.Companion.enableSdk$lambda$28();
                return enableSdk$lambda$28;
            case 13:
                enableSdk$lambda$29 = Braze.Companion.enableSdk$lambda$29();
                return enableSdk$lambda$29;
            case 14:
                disableSdk$lambda$25 = Braze.Companion.disableSdk$lambda$25();
                return disableSdk$lambda$25;
            case 15:
                disableSdk$lambda$26 = Braze.Companion.disableSdk$lambda$26();
                return disableSdk$lambda$26;
            case 16:
                disableSdk$lambda$27 = Braze.Companion.disableSdk$lambda$27();
                return disableSdk$lambda$27;
            case 17:
                stopInstance$lambda$51 = Braze.Companion.stopInstance$lambda$51();
                return stopInstance$lambda$51;
            case 18:
                stopInstance$lambda$54$lambda$52 = Braze.Companion.stopInstance$lambda$54$lambda$52();
                return stopInstance$lambda$54$lambda$52;
            case 19:
                stopInstance$lambda$54$lambda$53 = Braze.Companion.stopInstance$lambda$54$lambda$53();
                return stopInstance$lambda$54$lambda$53;
            case 20:
                stopInstance$lambda$55 = Braze.Companion.stopInstance$lambda$55();
                return stopInstance$lambda$55;
            case 21:
                requestTriggersIfInAppMessageTestPush$lambda$50 = Braze.Companion.requestTriggersIfInAppMessageTestPush$lambda$50();
                return requestTriggersIfInAppMessageTestPush$lambda$50;
            case 22:
                enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21 = Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21();
                return enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$21;
            case 23:
                enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22 = Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22();
                return enableMockNetworkRequestsAndDropEventsMode$lambda$23$lambda$22;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                enableMockNetworkRequestsAndDropEventsMode$lambda$24 = Braze.Companion.enableMockNetworkRequestsAndDropEventsMode$lambda$24();
                return enableMockNetworkRequestsAndDropEventsMode$lambda$24;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                _get_activity_$lambda$0 = BrazeActivityLifecycleCallbackListener.Companion._get_activity_$lambda$0();
                return _get_activity_$lambda$0;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                phoneNumber$lambda$33 = BrazeUser.setPhoneNumber$lambda$33();
                return phoneNumber$lambda$33;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                unsetCustomUserAttribute$lambda$59 = BrazeUser.unsetCustomUserAttribute$lambda$59();
                return unsetCustomUserAttribute$lambda$59;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                addToSubscriptionGroup$lambda$27 = BrazeUser.addToSubscriptionGroup$lambda$27();
                return addToSubscriptionGroup$lambda$27;
            default:
                country$lambda$19 = BrazeUser.setCountry$lambda$19();
                return country$lambda$19;
        }
    }
}
