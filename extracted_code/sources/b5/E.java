package B5;

import com.braze.Braze;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1493a;

    public /* synthetic */ E(int i10) {
        this.f1493a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String lambda$27$lambda$5;
        String lambda$27$lambda$25;
        String lambda$27$lambda$26;
        String subscribeToSdkAuthenticationFailures$lambda$118;
        String lambda$27$lambda$6;
        String lambda$27$lambda$7;
        String lambda$27$lambda$8;
        String lambda$27$lambda$9;
        String lambda$27$lambda$10;
        String lambda$27$lambda$11;
        String lambda$27$lambda$12;
        String lambda$27$lambda$13;
        String subscribeToBannersUpdates$lambda$111;
        String subscribeToContentCardsUpdates$lambda$103;
        String subscribeToBannersUpdates$lambda$114;
        String subscribeToPushNotificationEvents$lambda$119;
        String refreshFeatureFlags$lambda$77;
        String subscribeToFeatureFlagsUpdates$lambda$107;
        String subscribeToFeatureFlagsUpdates$lambda$110;
        String currentUser$lambda$137;
        String subscribeToContentCardsUpdates$lambda$106;
        String instance$lambda$8$lambda$7;
        String configuredApiKey$lambda$9;
        String _get_isDelayedInitializationEnabled_$lambda$5;
        String configure$lambda$18$lambda$16;
        String _get_isDelayedInitializationEnabled_$lambda$6;
        String _get_isDisabled_$lambda$2;
        String _get_isDisabled_$lambda$3;
        String _get_isDisabled_$lambda$4;
        String apiEndpoint$lambda$14$lambda$13$lambda$12;
        switch (this.f1493a) {
            case 0:
                lambda$27$lambda$5 = Braze.lambda$27$lambda$5();
                return lambda$27$lambda$5;
            case 1:
                lambda$27$lambda$25 = Braze.lambda$27$lambda$25();
                return lambda$27$lambda$25;
            case 2:
                lambda$27$lambda$26 = Braze.lambda$27$lambda$26();
                return lambda$27$lambda$26;
            case 3:
                subscribeToSdkAuthenticationFailures$lambda$118 = Braze.subscribeToSdkAuthenticationFailures$lambda$118();
                return subscribeToSdkAuthenticationFailures$lambda$118;
            case 4:
                lambda$27$lambda$6 = Braze.lambda$27$lambda$6();
                return lambda$27$lambda$6;
            case 5:
                lambda$27$lambda$7 = Braze.lambda$27$lambda$7();
                return lambda$27$lambda$7;
            case 6:
                lambda$27$lambda$8 = Braze.lambda$27$lambda$8();
                return lambda$27$lambda$8;
            case 7:
                lambda$27$lambda$9 = Braze.lambda$27$lambda$9();
                return lambda$27$lambda$9;
            case 8:
                lambda$27$lambda$10 = Braze.lambda$27$lambda$10();
                return lambda$27$lambda$10;
            case 9:
                lambda$27$lambda$11 = Braze.lambda$27$lambda$11();
                return lambda$27$lambda$11;
            case 10:
                lambda$27$lambda$12 = Braze.lambda$27$lambda$12();
                return lambda$27$lambda$12;
            case 11:
                lambda$27$lambda$13 = Braze.lambda$27$lambda$13();
                return lambda$27$lambda$13;
            case 12:
                subscribeToBannersUpdates$lambda$111 = Braze.subscribeToBannersUpdates$lambda$111();
                return subscribeToBannersUpdates$lambda$111;
            case 13:
                subscribeToContentCardsUpdates$lambda$103 = Braze.subscribeToContentCardsUpdates$lambda$103();
                return subscribeToContentCardsUpdates$lambda$103;
            case 14:
                subscribeToBannersUpdates$lambda$114 = Braze.subscribeToBannersUpdates$lambda$114();
                return subscribeToBannersUpdates$lambda$114;
            case 15:
                subscribeToPushNotificationEvents$lambda$119 = Braze.subscribeToPushNotificationEvents$lambda$119();
                return subscribeToPushNotificationEvents$lambda$119;
            case 16:
                refreshFeatureFlags$lambda$77 = Braze.refreshFeatureFlags$lambda$77();
                return refreshFeatureFlags$lambda$77;
            case 17:
                subscribeToFeatureFlagsUpdates$lambda$107 = Braze.subscribeToFeatureFlagsUpdates$lambda$107();
                return subscribeToFeatureFlagsUpdates$lambda$107;
            case 18:
                subscribeToFeatureFlagsUpdates$lambda$110 = Braze.subscribeToFeatureFlagsUpdates$lambda$110();
                return subscribeToFeatureFlagsUpdates$lambda$110;
            case 19:
                currentUser$lambda$137 = Braze.getCurrentUser$lambda$137();
                return currentUser$lambda$137;
            case 20:
                subscribeToContentCardsUpdates$lambda$106 = Braze.subscribeToContentCardsUpdates$lambda$106();
                return subscribeToContentCardsUpdates$lambda$106;
            case 21:
                instance$lambda$8$lambda$7 = Braze.Companion.getInstance$lambda$8$lambda$7();
                return instance$lambda$8$lambda$7;
            case 22:
                configuredApiKey$lambda$9 = Braze.Companion.getConfiguredApiKey$lambda$9();
                return configuredApiKey$lambda$9;
            case 23:
                _get_isDelayedInitializationEnabled_$lambda$5 = Braze.Companion._get_isDelayedInitializationEnabled_$lambda$5();
                return _get_isDelayedInitializationEnabled_$lambda$5;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                configure$lambda$18$lambda$16 = Braze.Companion.configure$lambda$18$lambda$16();
                return configure$lambda$18$lambda$16;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                _get_isDelayedInitializationEnabled_$lambda$6 = Braze.Companion._get_isDelayedInitializationEnabled_$lambda$6();
                return _get_isDelayedInitializationEnabled_$lambda$6;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                _get_isDisabled_$lambda$2 = Braze.Companion._get_isDisabled_$lambda$2();
                return _get_isDisabled_$lambda$2;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                _get_isDisabled_$lambda$3 = Braze.Companion._get_isDisabled_$lambda$3();
                return _get_isDisabled_$lambda$3;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                _get_isDisabled_$lambda$4 = Braze.Companion._get_isDisabled_$lambda$4();
                return _get_isDisabled_$lambda$4;
            default:
                apiEndpoint$lambda$14$lambda$13$lambda$12 = Braze.Companion.getApiEndpoint$lambda$14$lambda$13$lambda$12();
                return apiEndpoint$lambda$14$lambda$13$lambda$12;
        }
    }
}
