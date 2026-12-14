package C5;

import com.braze.brazeplugin.BrazePlugin;
import com.braze.configuration.BrazeConfig;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.configuration.CachedConfigurationProvider;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2611a;

    public /* synthetic */ o(int i10) {
        this.f2611a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onMethodCall$lambda$15;
        String onMethodCall$lambda$20;
        String onMethodCall$lambda$22;
        String processFeatureFlags$lambda$13;
        String processContentCards$lambda$2;
        String apiKey$lambda$0;
        String defaultNotificationChannelName$lambda$1;
        String defaultNotificationChannelDescription$lambda$2;
        String _get_brazeApiKey_$lambda$1;
        String _get_versionCode_$lambda$11;
        String _get_sdkFlavor_$lambda$14;
        String _get_brazeApiKey_$lambda$2;
        String _get_brazeApiKey_$lambda$3;
        String _get_brazeApiKey_$lambda$4;
        String _get_brazeApiKey_$lambda$5;
        String _get_brazeApiKey_$lambda$6;
        String _get_brazeApiKey_$lambda$7;
        String _get_brazeApiKey_$lambda$8;
        String _get_brazeApiKey_$lambda$9;
        String _get_brazeApiKey_$lambda$10;
        String readResourceValue$lambda$3;
        String resetCache$lambda$5;
        switch (this.f2611a) {
            case 0:
                onMethodCall$lambda$15 = BrazePlugin.onMethodCall$lambda$15();
                return onMethodCall$lambda$15;
            case 1:
                onMethodCall$lambda$20 = BrazePlugin.onMethodCall$lambda$20();
                return onMethodCall$lambda$20;
            case 2:
                onMethodCall$lambda$22 = BrazePlugin.onMethodCall$lambda$22();
                return onMethodCall$lambda$22;
            case 3:
                processFeatureFlags$lambda$13 = BrazePlugin.Companion.processFeatureFlags$lambda$13();
                return processFeatureFlags$lambda$13;
            case 4:
                processContentCards$lambda$2 = BrazePlugin.Companion.processContentCards$lambda$2();
                return processContentCards$lambda$2;
            case 5:
                return com.braze.communication.e.a();
            case 6:
                return com.braze.communication.e.b();
            case 7:
                return com.braze.communication.g.a();
            case 8:
                return com.braze.communication.g.b();
            case 9:
                apiKey$lambda$0 = BrazeConfig.Builder.setApiKey$lambda$0();
                return apiKey$lambda$0;
            case 10:
                defaultNotificationChannelName$lambda$1 = BrazeConfig.Builder.setDefaultNotificationChannelName$lambda$1();
                return defaultNotificationChannelName$lambda$1;
            case 11:
                defaultNotificationChannelDescription$lambda$2 = BrazeConfig.Builder.setDefaultNotificationChannelDescription$lambda$2();
                return defaultNotificationChannelDescription$lambda$2;
            case 12:
                _get_brazeApiKey_$lambda$1 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$1();
                return _get_brazeApiKey_$lambda$1;
            case 13:
                _get_versionCode_$lambda$11 = BrazeConfigurationProvider._get_versionCode_$lambda$11();
                return _get_versionCode_$lambda$11;
            case 14:
                _get_sdkFlavor_$lambda$14 = BrazeConfigurationProvider._get_sdkFlavor_$lambda$14();
                return _get_sdkFlavor_$lambda$14;
            case 15:
                _get_brazeApiKey_$lambda$2 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$2();
                return _get_brazeApiKey_$lambda$2;
            case 16:
                _get_brazeApiKey_$lambda$3 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$3();
                return _get_brazeApiKey_$lambda$3;
            case 17:
                _get_brazeApiKey_$lambda$4 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$4();
                return _get_brazeApiKey_$lambda$4;
            case 18:
                _get_brazeApiKey_$lambda$5 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$5();
                return _get_brazeApiKey_$lambda$5;
            case 19:
                _get_brazeApiKey_$lambda$6 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$6();
                return _get_brazeApiKey_$lambda$6;
            case 20:
                _get_brazeApiKey_$lambda$7 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$7();
                return _get_brazeApiKey_$lambda$7;
            case 21:
                _get_brazeApiKey_$lambda$8 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$8();
                return _get_brazeApiKey_$lambda$8;
            case 22:
                _get_brazeApiKey_$lambda$9 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$9();
                return _get_brazeApiKey_$lambda$9;
            case 23:
                _get_brazeApiKey_$lambda$10 = BrazeConfigurationProvider._get_brazeApiKey_$lambda$10();
                return _get_brazeApiKey_$lambda$10;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                readResourceValue$lambda$3 = CachedConfigurationProvider.readResourceValue$lambda$3();
                return readResourceValue$lambda$3;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                resetCache$lambda$5 = CachedConfigurationProvider.resetCache$lambda$5();
                return resetCache$lambda$5;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.dispatch.f.d();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.dispatch.f.e();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.dispatch.g.a();
            default:
                return com.braze.dispatch.h.c();
        }
    }
}
