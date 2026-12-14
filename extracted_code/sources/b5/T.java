package B5;

import D.l0;
import D.x0;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.checkout.components.ui.model.CardScheme;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class T implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1526a;

    public /* synthetic */ T(int i10) {
        this.f1526a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String locationCustomAttribute$lambda$63;
        String language$lambda$23;
        String firstName$lambda$8;
        String addToCustomAttributeArray$lambda$51;
        String lastName$lambda$10;
        String homeCity$lambda$21;
        String removeFromSubscriptionGroup$lambda$30;
        String attributionData$lambda$61;
        String lastKnownLocation$lambda$62;
        String addAlias$lambda$4;
        String addAlias$lambda$5;
        String lineId$lambda$38;
        String email$lambda$12;
        String removeFromCustomAttributeArray$lambda$53;
        String month$lambda$64;
        String handleSdkAuthenticationError$lambda$62;
        String processInAppMessage$lambda$0;
        String processPushNotificationEvent$lambda$6;
        String processBanners$lambda$4;
        switch (this.f1526a) {
            case 0:
                locationCustomAttribute$lambda$63 = BrazeUser.setLocationCustomAttribute$lambda$63();
                return locationCustomAttribute$lambda$63;
            case 1:
                language$lambda$23 = BrazeUser.setLanguage$lambda$23();
                return language$lambda$23;
            case 2:
                firstName$lambda$8 = BrazeUser.setFirstName$lambda$8();
                return firstName$lambda$8;
            case 3:
                addToCustomAttributeArray$lambda$51 = BrazeUser.addToCustomAttributeArray$lambda$51();
                return addToCustomAttributeArray$lambda$51;
            case 4:
                lastName$lambda$10 = BrazeUser.setLastName$lambda$10();
                return lastName$lambda$10;
            case 5:
                homeCity$lambda$21 = BrazeUser.setHomeCity$lambda$21();
                return homeCity$lambda$21;
            case 6:
                removeFromSubscriptionGroup$lambda$30 = BrazeUser.removeFromSubscriptionGroup$lambda$30();
                return removeFromSubscriptionGroup$lambda$30;
            case 7:
                attributionData$lambda$61 = BrazeUser.setAttributionData$lambda$61();
                return attributionData$lambda$61;
            case 8:
                lastKnownLocation$lambda$62 = BrazeUser.setLastKnownLocation$lambda$62();
                return lastKnownLocation$lambda$62;
            case 9:
                addAlias$lambda$4 = BrazeUser.addAlias$lambda$4();
                return addAlias$lambda$4;
            case 10:
                addAlias$lambda$5 = BrazeUser.addAlias$lambda$5();
                return addAlias$lambda$5;
            case 11:
                lineId$lambda$38 = BrazeUser.setLineId$lambda$38();
                return lineId$lambda$38;
            case 12:
                email$lambda$12 = BrazeUser.setEmail$lambda$12();
                return email$lambda$12;
            case 13:
                removeFromCustomAttributeArray$lambda$53 = BrazeUser.removeFromCustomAttributeArray$lambda$53();
                return removeFromCustomAttributeArray$lambda$53;
            case 14:
                return com.braze.d.a();
            case 15:
                return com.braze.d.b();
            case 16:
                return Unit.INSTANCE;
            case 17:
                return new LinkedHashMap();
            case 18:
                month$lambda$64 = BrazePlugin.getMonth$lambda$64();
                return month$lambda$64;
            case 19:
                handleSdkAuthenticationError$lambda$62 = BrazePlugin.handleSdkAuthenticationError$lambda$62();
                return handleSdkAuthenticationError$lambda$62;
            case 20:
                processInAppMessage$lambda$0 = BrazePlugin.Companion.processInAppMessage$lambda$0();
                return processInAppMessage$lambda$0;
            case 21:
                processPushNotificationEvent$lambda$6 = BrazePlugin.Companion.processPushNotificationEvent$lambda$6();
                return processPushNotificationEvent$lambda$6;
            case 22:
                processBanners$lambda$4 = BrazePlugin.Companion.processBanners$lambda$4();
                return processBanners$lambda$4;
            case 23:
                return CollectionsKt.listOf(CardScheme.VISA, CardScheme.MASTERCARD, CardScheme.CARTES_BANCAIRES);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                h0.C c2 = androidx.compose.foundation.c.f20697a;
                return D.F.f2818a;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new l0();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new x0(0);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return Unit.INSTANCE;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.communication.dust.d.a();
            default:
                return com.braze.communication.dust.h.a();
        }
    }
}
