package V5;

import P9.m;
import W.g;
import am.C1213b;
import am.r;
import com.braze.push.BrazePushReceiver;
import com.braze.push.NotificationTrampolineActivity;
import com.braze.push.support.HtmlUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import h0.C;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.collections.u;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16762a;

    public /* synthetic */ f(int i10) {
        this.f16762a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String handlePushNotificationPayload$lambda$14;
        String handlePushNotificationPayload$lambda$17;
        String handlePushNotificationPayload$lambda$18;
        String handlePushNotificationPayload$lambda$19;
        String handlePushNotificationPayload$lambda$20;
        String handleAdmRegistrationEventIfEnabled$lambda$5;
        String handleAdmRegistrationEventIfEnabled$lambda$6;
        String handleAdmRegistrationIntent$lambda$10;
        String handlePush$performWork$lambda$2;
        String handlePushNotificationPayload$lambda$11;
        String handlePushNotificationPayload$lambda$22;
        String handlePushNotificationPayload$lambda$24;
        String handlePushNotificationPayload$lambda$26;
        String onResume$lambda$1;
        String onResume$lambda$2;
        String onResume$lambda$5;
        String onResume$lambda$6;
        String onCreate$lambda$0;
        String onPause$lambda$7;
        String htmlSpannedTextIfEnabled$lambda$0;
        switch (this.f16762a) {
            case 0:
                handlePushNotificationPayload$lambda$14 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$14();
                return handlePushNotificationPayload$lambda$14;
            case 1:
                handlePushNotificationPayload$lambda$17 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$17();
                return handlePushNotificationPayload$lambda$17;
            case 2:
                handlePushNotificationPayload$lambda$18 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$18();
                return handlePushNotificationPayload$lambda$18;
            case 3:
                handlePushNotificationPayload$lambda$19 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$19();
                return handlePushNotificationPayload$lambda$19;
            case 4:
                handlePushNotificationPayload$lambda$20 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$20();
                return handlePushNotificationPayload$lambda$20;
            case 5:
                handleAdmRegistrationEventIfEnabled$lambda$5 = BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$5();
                return handleAdmRegistrationEventIfEnabled$lambda$5;
            case 6:
                handleAdmRegistrationEventIfEnabled$lambda$6 = BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$6();
                return handleAdmRegistrationEventIfEnabled$lambda$6;
            case 7:
                handleAdmRegistrationIntent$lambda$10 = BrazePushReceiver.Companion.handleAdmRegistrationIntent$lambda$10();
                return handleAdmRegistrationIntent$lambda$10;
            case 8:
                handlePush$performWork$lambda$2 = BrazePushReceiver.Companion.handlePush$performWork$lambda$2();
                return handlePush$performWork$lambda$2;
            case 9:
                handlePushNotificationPayload$lambda$11 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$11();
                return handlePushNotificationPayload$lambda$11;
            case 10:
                handlePushNotificationPayload$lambda$22 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$22();
                return handlePushNotificationPayload$lambda$22;
            case 11:
                handlePushNotificationPayload$lambda$24 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$24();
                return handlePushNotificationPayload$lambda$24;
            case 12:
                handlePushNotificationPayload$lambda$26 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$26();
                return handlePushNotificationPayload$lambda$26;
            case 13:
                onResume$lambda$1 = NotificationTrampolineActivity.onResume$lambda$1();
                return onResume$lambda$1;
            case 14:
                onResume$lambda$2 = NotificationTrampolineActivity.onResume$lambda$2();
                return onResume$lambda$2;
            case 15:
                onResume$lambda$5 = NotificationTrampolineActivity.onResume$lambda$5();
                return onResume$lambda$5;
            case 16:
                onResume$lambda$6 = NotificationTrampolineActivity.onResume$lambda$6();
                return onResume$lambda$6;
            case 17:
                onCreate$lambda$0 = NotificationTrampolineActivity.onCreate$lambda$0();
                return onCreate$lambda$0;
            case 18:
                onPause$lambda$7 = NotificationTrampolineActivity.onPause$lambda$7();
                return onPause$lambda$7;
            case 19:
                return Unit.INSTANCE;
            case 20:
                return new V9.b(new m(1), new m(2));
            case 21:
                C c2 = g.f17211a;
                return null;
            case 22:
                htmlSpannedTextIfEnabled$lambda$0 = HtmlUtils.getHtmlSpannedTextIfEnabled$lambda$0();
                return htmlSpannedTextIfEnabled$lambda$0;
            case 23:
                return Unit.INSTANCE;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new C1213b("drawable:cko_ic_check", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_check.xml", -1L, -1L)));
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new C1213b("drawable:cko_ic_cross", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_cross.xml", -1L, -1L)));
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new C1213b("drawable:cko_ic_info", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_info.xml", -1L, -1L)));
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new C1213b("drawable:cko_ic_phone", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_phone.xml", -1L, -1L)));
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new C1213b("drawable:cko_ic_shield", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_shield.xml", -1L, -1L)));
            default:
                return new C1213b("drawable:cko_ic_thunder", o.i(new r(u.f50854a, "composeResources/com.checkout.components.kmp.rememberme.generated.resources/drawable/cko_ic_thunder.xml", -1L, -1L)));
        }
    }
}
