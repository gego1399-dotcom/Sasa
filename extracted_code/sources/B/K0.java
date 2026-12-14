package B;

import com.braze.Braze;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class K0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1034a;

    public /* synthetic */ K0(int i10) {
        this.f1034a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String requestImmediateDataFlush$lambda$100$lambda$99;
        String requestBannersRefresh$lambda$93$lambda$92;
        String closeSession$lambda$41;
        String changeUser$lambda$136$lambda$130;
        String _get_cachedContentCardsUpdatedEvent_$lambda$37;
        String handleInAppMessageTestPush$lambda$178;
        String closeSession$lambda$42;
        String requestGeofencesInitialization$lambda$174;
        String validateAndStorePushId$lambda$200;
        String logPushNotificationActionClicked$lambda$63;
        String openSession$lambda$38;
        String logPushMaxCampaign$lambda$198;
        String logPurchase$lambda$54$lambda$52;
        String logPurchase$lambda$54$lambda$53;
        String requestSingleLocationUpdate$lambda$176;
        String sdkAuthenticationSignature$lambda$159$lambda$158;
        String logPushNotificationOpened$lambda$62$lambda$59;
        String openSession$lambda$39;
        String logPushNotificationOpened$lambda$62$lambda$61;
        String logPushStoryPageClicked$lambda$71$lambda$69;
        String logPushStoryPageClicked$lambda$71$lambda$70;
        String logPushNotificationActionClicked$lambda$67$lambda$66;
        String logPushNotificationActionClicked$lambda$67$lambda$65;
        String logPushNotificationActionClicked$lambda$67$lambda$64;
        String handleInternalBannerRefresh$lambda$180;
        String schedulePushDelivery$lambda$194;
        String requestContentCardsRefresh$lambda$72;
        String performPushDeliveryFlush$lambda$196;
        String allFeatureFlags$lambda$80;
        switch (this.f1034a) {
            case 0:
                r0.t tVar = new r0.t(new C0157q0(2));
                tVar.e();
                return tVar;
            case 1:
                requestImmediateDataFlush$lambda$100$lambda$99 = Braze.requestImmediateDataFlush$lambda$100$lambda$99();
                return requestImmediateDataFlush$lambda$100$lambda$99;
            case 2:
                requestBannersRefresh$lambda$93$lambda$92 = Braze.requestBannersRefresh$lambda$93$lambda$92();
                return requestBannersRefresh$lambda$93$lambda$92;
            case 3:
                closeSession$lambda$41 = Braze.closeSession$lambda$41();
                return closeSession$lambda$41;
            case 4:
                changeUser$lambda$136$lambda$130 = Braze.changeUser$lambda$136$lambda$130();
                return changeUser$lambda$136$lambda$130;
            case 5:
                _get_cachedContentCardsUpdatedEvent_$lambda$37 = Braze._get_cachedContentCardsUpdatedEvent_$lambda$37();
                return _get_cachedContentCardsUpdatedEvent_$lambda$37;
            case 6:
                handleInAppMessageTestPush$lambda$178 = Braze.handleInAppMessageTestPush$lambda$178();
                return handleInAppMessageTestPush$lambda$178;
            case 7:
                closeSession$lambda$42 = Braze.closeSession$lambda$42();
                return closeSession$lambda$42;
            case 8:
                requestGeofencesInitialization$lambda$174 = Braze.requestGeofencesInitialization$lambda$174();
                return requestGeofencesInitialization$lambda$174;
            case 9:
                validateAndStorePushId$lambda$200 = Braze.validateAndStorePushId$lambda$200();
                return validateAndStorePushId$lambda$200;
            case 10:
                logPushNotificationActionClicked$lambda$63 = Braze.logPushNotificationActionClicked$lambda$63();
                return logPushNotificationActionClicked$lambda$63;
            case 11:
                openSession$lambda$38 = Braze.openSession$lambda$38();
                return openSession$lambda$38;
            case 12:
                logPushMaxCampaign$lambda$198 = Braze.logPushMaxCampaign$lambda$198();
                return logPushMaxCampaign$lambda$198;
            case 13:
                logPurchase$lambda$54$lambda$52 = Braze.logPurchase$lambda$54$lambda$52();
                return logPurchase$lambda$54$lambda$52;
            case 14:
                logPurchase$lambda$54$lambda$53 = Braze.logPurchase$lambda$54$lambda$53();
                return logPurchase$lambda$54$lambda$53;
            case 15:
                requestSingleLocationUpdate$lambda$176 = Braze.requestSingleLocationUpdate$lambda$176();
                return requestSingleLocationUpdate$lambda$176;
            case 16:
                sdkAuthenticationSignature$lambda$159$lambda$158 = Braze.setSdkAuthenticationSignature$lambda$159$lambda$158();
                return sdkAuthenticationSignature$lambda$159$lambda$158;
            case 17:
                logPushNotificationOpened$lambda$62$lambda$59 = Braze.logPushNotificationOpened$lambda$62$lambda$59();
                return logPushNotificationOpened$lambda$62$lambda$59;
            case 18:
                openSession$lambda$39 = Braze.openSession$lambda$39();
                return openSession$lambda$39;
            case 19:
                logPushNotificationOpened$lambda$62$lambda$61 = Braze.logPushNotificationOpened$lambda$62$lambda$61();
                return logPushNotificationOpened$lambda$62$lambda$61;
            case 20:
                logPushStoryPageClicked$lambda$71$lambda$69 = Braze.logPushStoryPageClicked$lambda$71$lambda$69();
                return logPushStoryPageClicked$lambda$71$lambda$69;
            case 21:
                logPushStoryPageClicked$lambda$71$lambda$70 = Braze.logPushStoryPageClicked$lambda$71$lambda$70();
                return logPushStoryPageClicked$lambda$71$lambda$70;
            case 22:
                logPushNotificationActionClicked$lambda$67$lambda$66 = Braze.logPushNotificationActionClicked$lambda$67$lambda$66();
                return logPushNotificationActionClicked$lambda$67$lambda$66;
            case 23:
                logPushNotificationActionClicked$lambda$67$lambda$65 = Braze.logPushNotificationActionClicked$lambda$67$lambda$65();
                return logPushNotificationActionClicked$lambda$67$lambda$65;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                logPushNotificationActionClicked$lambda$67$lambda$64 = Braze.logPushNotificationActionClicked$lambda$67$lambda$64();
                return logPushNotificationActionClicked$lambda$67$lambda$64;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                handleInternalBannerRefresh$lambda$180 = Braze.handleInternalBannerRefresh$lambda$180();
                return handleInternalBannerRefresh$lambda$180;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                schedulePushDelivery$lambda$194 = Braze.schedulePushDelivery$lambda$194();
                return schedulePushDelivery$lambda$194;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                requestContentCardsRefresh$lambda$72 = Braze.requestContentCardsRefresh$lambda$72();
                return requestContentCardsRefresh$lambda$72;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                performPushDeliveryFlush$lambda$196 = Braze.performPushDeliveryFlush$lambda$196();
                return performPushDeliveryFlush$lambda$196;
            default:
                allFeatureFlags$lambda$80 = Braze.getAllFeatureFlags$lambda$80();
                return allFeatureFlags$lambda$80;
        }
    }
}
