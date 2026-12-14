package B5;

import com.braze.Braze;
import com.braze.BrazeUser;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0176b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1548b;

    public /* synthetic */ C0176b(String str, int i10) {
        this.f1547a = i10;
        this.f1548b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logPushDelivery$lambda$192;
        String changeUser$lambda$136$lambda$131;
        String changeUser$lambda$136$lambda$132;
        String changeUser$lambda$136$lambda$133;
        String changeUser$lambda$136$lambda$135;
        String sdkAuthenticationSignature$lambda$159$lambda$157;
        String logPushNotificationOpened$lambda$62$lambda$60;
        String logBannerClick$lambda$96;
        String logBannerImpression$lambda$95;
        String changeUser$lambda$129;
        String deserializeContentCard$lambda$145;
        String sdkAuthenticationSignature$lambda$156;
        String featureFlag$lambda$81;
        String logPurchase$lambda$51;
        String banner$lambda$94;
        String deserializeInAppMessageString$lambda$147;
        String removeFromCustomAttributeArray$lambda$54;
        String unsetCustomUserAttribute$lambda$60;
        String addToSubscriptionGroup$lambda$29;
        String phoneNumber$lambda$36$lambda$35;
        String country$lambda$20;
        String customUserAttribute$lambda$48;
        String customUserAttribute$lambda$44;
        String phoneNumber$lambda$37;
        String language$lambda$24;
        String firstName$lambda$9;
        String addToCustomAttributeArray$lambda$52;
        String lastName$lambda$11;
        String homeCity$lambda$22;
        String addAlias$lambda$7;
        switch (this.f1547a) {
            case 0:
                logPushDelivery$lambda$192 = Braze.logPushDelivery$lambda$192(this.f1548b);
                return logPushDelivery$lambda$192;
            case 1:
                changeUser$lambda$136$lambda$131 = Braze.changeUser$lambda$136$lambda$131(this.f1548b);
                return changeUser$lambda$136$lambda$131;
            case 2:
                changeUser$lambda$136$lambda$132 = Braze.changeUser$lambda$136$lambda$132(this.f1548b);
                return changeUser$lambda$136$lambda$132;
            case 3:
                changeUser$lambda$136$lambda$133 = Braze.changeUser$lambda$136$lambda$133(this.f1548b);
                return changeUser$lambda$136$lambda$133;
            case 4:
                changeUser$lambda$136$lambda$135 = Braze.changeUser$lambda$136$lambda$135(this.f1548b);
                return changeUser$lambda$136$lambda$135;
            case 5:
                sdkAuthenticationSignature$lambda$159$lambda$157 = Braze.setSdkAuthenticationSignature$lambda$159$lambda$157(this.f1548b);
                return sdkAuthenticationSignature$lambda$159$lambda$157;
            case 6:
                logPushNotificationOpened$lambda$62$lambda$60 = Braze.logPushNotificationOpened$lambda$62$lambda$60(this.f1548b);
                return logPushNotificationOpened$lambda$62$lambda$60;
            case 7:
                logBannerClick$lambda$96 = Braze.logBannerClick$lambda$96(this.f1548b);
                return logBannerClick$lambda$96;
            case 8:
                logBannerImpression$lambda$95 = Braze.logBannerImpression$lambda$95(this.f1548b);
                return logBannerImpression$lambda$95;
            case 9:
                changeUser$lambda$129 = Braze.changeUser$lambda$129(this.f1548b);
                return changeUser$lambda$129;
            case 10:
                deserializeContentCard$lambda$145 = Braze.deserializeContentCard$lambda$145(this.f1548b);
                return deserializeContentCard$lambda$145;
            case 11:
                sdkAuthenticationSignature$lambda$156 = Braze.setSdkAuthenticationSignature$lambda$156(this.f1548b);
                return sdkAuthenticationSignature$lambda$156;
            case 12:
                featureFlag$lambda$81 = Braze.getFeatureFlag$lambda$81(this.f1548b);
                return featureFlag$lambda$81;
            case 13:
                logPurchase$lambda$51 = Braze.logPurchase$lambda$51(this.f1548b);
                return logPurchase$lambda$51;
            case 14:
                banner$lambda$94 = Braze.getBanner$lambda$94(this.f1548b);
                return banner$lambda$94;
            case 15:
                deserializeInAppMessageString$lambda$147 = Braze.deserializeInAppMessageString$lambda$147(this.f1548b);
                return deserializeInAppMessageString$lambda$147;
            case 16:
                removeFromCustomAttributeArray$lambda$54 = BrazeUser.removeFromCustomAttributeArray$lambda$54(this.f1548b);
                return removeFromCustomAttributeArray$lambda$54;
            case 17:
                unsetCustomUserAttribute$lambda$60 = BrazeUser.unsetCustomUserAttribute$lambda$60(this.f1548b);
                return unsetCustomUserAttribute$lambda$60;
            case 18:
                addToSubscriptionGroup$lambda$29 = BrazeUser.addToSubscriptionGroup$lambda$29(this.f1548b);
                return addToSubscriptionGroup$lambda$29;
            case 19:
                phoneNumber$lambda$36$lambda$35 = BrazeUser.setPhoneNumber$lambda$36$lambda$35(this.f1548b);
                return phoneNumber$lambda$36$lambda$35;
            case 20:
                country$lambda$20 = BrazeUser.setCountry$lambda$20(this.f1548b);
                return country$lambda$20;
            case 21:
                customUserAttribute$lambda$48 = BrazeUser.setCustomUserAttribute$lambda$48(this.f1548b);
                return customUserAttribute$lambda$48;
            case 22:
                customUserAttribute$lambda$44 = BrazeUser.setCustomUserAttribute$lambda$44(this.f1548b);
                return customUserAttribute$lambda$44;
            case 23:
                phoneNumber$lambda$37 = BrazeUser.setPhoneNumber$lambda$37(this.f1548b);
                return phoneNumber$lambda$37;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                language$lambda$24 = BrazeUser.setLanguage$lambda$24(this.f1548b);
                return language$lambda$24;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                firstName$lambda$9 = BrazeUser.setFirstName$lambda$9(this.f1548b);
                return firstName$lambda$9;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                addToCustomAttributeArray$lambda$52 = BrazeUser.addToCustomAttributeArray$lambda$52(this.f1548b);
                return addToCustomAttributeArray$lambda$52;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                lastName$lambda$11 = BrazeUser.setLastName$lambda$11(this.f1548b);
                return lastName$lambda$11;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                homeCity$lambda$22 = BrazeUser.setHomeCity$lambda$22(this.f1548b);
                return homeCity$lambda$22;
            default:
                addAlias$lambda$7 = BrazeUser.addAlias$lambda$7(this.f1548b);
                return addAlias$lambda$7;
        }
    }
}
