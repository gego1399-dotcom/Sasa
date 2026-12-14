package B5;

import android.os.Build;
import com.braze.Braze;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0175a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1544a;

    public /* synthetic */ C0175a(int i10) {
        this.f1544a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String _init_$lambda$0;
        String subscribeToFeatureFlagsUpdates$lambda$109$lambda$108;
        String subscribeToBannersUpdates$lambda$113$lambda$112;
        String refreshFeatureFlags$lambda$79$lambda$78;
        String verifyProperSdkSetup$lambda$207;
        String verifyProperSdkSetup$lambda$208;
        String _set_registeredPushToken_$lambda$36$lambda$34;
        String subscribeToChangeUserEvents$lambda$122$lambda$121;
        String isEphemeralEventKey$lambda$209;
        String lambda$2$lambda$1;
        String requestContentCardsRefreshFromCache$lambda$75;
        String subscribeToNewInAppMessages$lambda$101;
        String _init_$lambda$3;
        String subscribeToContentCardsUpdates$lambda$105$lambda$104;
        String subscribeToChangeUserEvents$lambda$120;
        String subscribeToChangeUserEvents$lambda$123;
        String applyPendingRuntimeConfiguration$lambda$187$lambda$184;
        String applyPendingRuntimeConfiguration$lambda$187$lambda$185;
        String lambda$27$lambda$4;
        String lambda$27$lambda$14;
        String lambda$27$lambda$15;
        String lambda$27$lambda$17;
        String configurationProviderSafe$lambda$215;
        String lambda$27$lambda$18;
        String lambda$27$lambda$19;
        String lambda$27$lambda$20;
        String lambda$27$lambda$21;
        String lambda$27$lambda$22;
        String lambda$27$lambda$23;
        String lambda$27$lambda$24;
        switch (this.f1544a) {
            case 0:
                _init_$lambda$0 = Braze._init_$lambda$0();
                return _init_$lambda$0;
            case 1:
                subscribeToFeatureFlagsUpdates$lambda$109$lambda$108 = Braze.subscribeToFeatureFlagsUpdates$lambda$109$lambda$108();
                return subscribeToFeatureFlagsUpdates$lambda$109$lambda$108;
            case 2:
                subscribeToBannersUpdates$lambda$113$lambda$112 = Braze.subscribeToBannersUpdates$lambda$113$lambda$112();
                return subscribeToBannersUpdates$lambda$113$lambda$112;
            case 3:
                refreshFeatureFlags$lambda$79$lambda$78 = Braze.refreshFeatureFlags$lambda$79$lambda$78();
                return refreshFeatureFlags$lambda$79$lambda$78;
            case 4:
                verifyProperSdkSetup$lambda$207 = Braze.verifyProperSdkSetup$lambda$207();
                return verifyProperSdkSetup$lambda$207;
            case 5:
                verifyProperSdkSetup$lambda$208 = Braze.verifyProperSdkSetup$lambda$208();
                return verifyProperSdkSetup$lambda$208;
            case 6:
                _set_registeredPushToken_$lambda$36$lambda$34 = Braze._set_registeredPushToken_$lambda$36$lambda$34();
                return _set_registeredPushToken_$lambda$36$lambda$34;
            case 7:
                subscribeToChangeUserEvents$lambda$122$lambda$121 = Braze.subscribeToChangeUserEvents$lambda$122$lambda$121();
                return subscribeToChangeUserEvents$lambda$122$lambda$121;
            case 8:
                isEphemeralEventKey$lambda$209 = Braze.isEphemeralEventKey$lambda$209();
                return isEphemeralEventKey$lambda$209;
            case 9:
                String str = Build.MODEL;
                lambda$2$lambda$1 = Braze.lambda$2$lambda$1(Build.MODEL);
                return lambda$2$lambda$1;
            case 10:
                requestContentCardsRefreshFromCache$lambda$75 = Braze.requestContentCardsRefreshFromCache$lambda$75();
                return requestContentCardsRefreshFromCache$lambda$75;
            case 11:
                subscribeToNewInAppMessages$lambda$101 = Braze.subscribeToNewInAppMessages$lambda$101();
                return subscribeToNewInAppMessages$lambda$101;
            case 12:
                _init_$lambda$3 = Braze._init_$lambda$3();
                return _init_$lambda$3;
            case 13:
                subscribeToContentCardsUpdates$lambda$105$lambda$104 = Braze.subscribeToContentCardsUpdates$lambda$105$lambda$104();
                return subscribeToContentCardsUpdates$lambda$105$lambda$104;
            case 14:
                subscribeToChangeUserEvents$lambda$120 = Braze.subscribeToChangeUserEvents$lambda$120();
                return subscribeToChangeUserEvents$lambda$120;
            case 15:
                subscribeToChangeUserEvents$lambda$123 = Braze.subscribeToChangeUserEvents$lambda$123();
                return subscribeToChangeUserEvents$lambda$123;
            case 16:
                applyPendingRuntimeConfiguration$lambda$187$lambda$184 = Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$184();
                return applyPendingRuntimeConfiguration$lambda$187$lambda$184;
            case 17:
                applyPendingRuntimeConfiguration$lambda$187$lambda$185 = Braze.applyPendingRuntimeConfiguration$lambda$187$lambda$185();
                return applyPendingRuntimeConfiguration$lambda$187$lambda$185;
            case 18:
                lambda$27$lambda$4 = Braze.lambda$27$lambda$4();
                return lambda$27$lambda$4;
            case 19:
                lambda$27$lambda$14 = Braze.lambda$27$lambda$14();
                return lambda$27$lambda$14;
            case 20:
                lambda$27$lambda$15 = Braze.lambda$27$lambda$15();
                return lambda$27$lambda$15;
            case 21:
                lambda$27$lambda$17 = Braze.lambda$27$lambda$17();
                return lambda$27$lambda$17;
            case 22:
                configurationProviderSafe$lambda$215 = Braze.getConfigurationProviderSafe$lambda$215();
                return configurationProviderSafe$lambda$215;
            case 23:
                lambda$27$lambda$18 = Braze.lambda$27$lambda$18();
                return lambda$27$lambda$18;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                lambda$27$lambda$19 = Braze.lambda$27$lambda$19();
                return lambda$27$lambda$19;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                lambda$27$lambda$20 = Braze.lambda$27$lambda$20();
                return lambda$27$lambda$20;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                lambda$27$lambda$21 = Braze.lambda$27$lambda$21();
                return lambda$27$lambda$21;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                lambda$27$lambda$22 = Braze.lambda$27$lambda$22();
                return lambda$27$lambda$22;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                lambda$27$lambda$23 = Braze.lambda$27$lambda$23();
                return lambda$27$lambda$23;
            default:
                lambda$27$lambda$24 = Braze.lambda$27$lambda$24();
                return lambda$27$lambda$24;
        }
    }
}
