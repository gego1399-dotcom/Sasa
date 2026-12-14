package Q5;

import b9.C1481A;
import com.braze.models.inappmessage.InAppMessageImmersiveBase;
import com.braze.models.inappmessage.InAppMessageSlideup;
import com.braze.models.inappmessage.MessageButton;
import com.braze.models.inappmessage.b;
import com.braze.models.outgoing.BrazeLocation;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.push.BrazeNotificationPayload;
import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.push.BrazeNotificationActionUtils;
import com.braze.push.BrazeNotificationFactory;
import com.braze.push.BrazeNotificationStyleFactory;
import com.checkout.components.interfaces.model.contact.Country;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;
import wl.C5146e;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12786a;

    public /* synthetic */ a(int i10) {
        this.f12786a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logButtonClick$lambda$3;
        String logButtonClick$lambda$1;
        String enableDarkTheme$lambda$0;
        String forJsonPut$lambda$2;
        String enableDarkTheme$lambda$2$lambda$1;
        String forJsonPut$lambda$1;
        String addProperty$lambda$1;
        String templateFieldAtIndex$lambda$1;
        String templateFieldAtIndex$lambda$0;
        String invokeFallbackFirebaseService$lambda$12;
        String handleBrazeRemoteMessage$lambda$5;
        String handleBrazeRemoteMessage$lambda$6;
        String handleNotificationActionClicked$lambda$3;
        String handleNotificationActionClicked$lambda$4;
        String handleNotificationActionClicked$lambda$5;
        String handleNotificationActionClicked$lambda$6;
        String addNotificationActions$lambda$0;
        String addNotificationActions$lambda$1;
        String addNotificationAction$lambda$7;
        String createNotification$lambda$0;
        String populateNotificationBuilder$lambda$1;
        String populateNotificationBuilder$lambda$2;
        String styleIfSupported$lambda$0;
        String conversationalPushStyle$lambda$23;
        String inlineImageStyle$lambda$11;
        String inlineImageStyle$lambda$12;
        switch (this.f12786a) {
            case 0:
                logButtonClick$lambda$3 = InAppMessageImmersiveBase.logButtonClick$lambda$3();
                return logButtonClick$lambda$3;
            case 1:
                logButtonClick$lambda$1 = InAppMessageImmersiveBase.logButtonClick$lambda$1();
                return logButtonClick$lambda$1;
            case 2:
                enableDarkTheme$lambda$0 = InAppMessageSlideup.enableDarkTheme$lambda$0();
                return enableDarkTheme$lambda$0;
            case 3:
                forJsonPut$lambda$2 = InAppMessageSlideup.forJsonPut$lambda$2();
                return forJsonPut$lambda$2;
            case 4:
                enableDarkTheme$lambda$2$lambda$1 = MessageButton.enableDarkTheme$lambda$2$lambda$1();
                return enableDarkTheme$lambda$2$lambda$1;
            case 5:
                return b.a();
            case 6:
                forJsonPut$lambda$1 = BrazeLocation.forJsonPut$lambda$1();
                return forJsonPut$lambda$1;
            case 7:
                addProperty$lambda$1 = BrazeProperties.addProperty$lambda$1();
                return addProperty$lambda$1;
            case 8:
                return new C5146e(C1481A.f22882a);
            case 9:
                return com.braze.models.outgoing.event.a.a();
            case 10:
                templateFieldAtIndex$lambda$1 = BrazeNotificationPayload.Companion.getTemplateFieldAtIndex$lambda$1();
                return templateFieldAtIndex$lambda$1;
            case 11:
                templateFieldAtIndex$lambda$0 = BrazeNotificationPayload.Companion.getTemplateFieldAtIndex$lambda$0();
                return templateFieldAtIndex$lambda$0;
            case 12:
                return Country.getEntries();
            case 13:
                invokeFallbackFirebaseService$lambda$12 = BrazeFirebaseMessagingService.Companion.invokeFallbackFirebaseService$lambda$12();
                return invokeFallbackFirebaseService$lambda$12;
            case 14:
                handleBrazeRemoteMessage$lambda$5 = BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$5();
                return handleBrazeRemoteMessage$lambda$5;
            case 15:
                handleBrazeRemoteMessage$lambda$6 = BrazeFirebaseMessagingService.Companion.handleBrazeRemoteMessage$lambda$6();
                return handleBrazeRemoteMessage$lambda$6;
            case 16:
                handleNotificationActionClicked$lambda$3 = BrazeNotificationActionUtils.handleNotificationActionClicked$lambda$3();
                return handleNotificationActionClicked$lambda$3;
            case 17:
                handleNotificationActionClicked$lambda$4 = BrazeNotificationActionUtils.handleNotificationActionClicked$lambda$4();
                return handleNotificationActionClicked$lambda$4;
            case 18:
                handleNotificationActionClicked$lambda$5 = BrazeNotificationActionUtils.handleNotificationActionClicked$lambda$5();
                return handleNotificationActionClicked$lambda$5;
            case 19:
                handleNotificationActionClicked$lambda$6 = BrazeNotificationActionUtils.handleNotificationActionClicked$lambda$6();
                return handleNotificationActionClicked$lambda$6;
            case 20:
                addNotificationActions$lambda$0 = BrazeNotificationActionUtils.addNotificationActions$lambda$0();
                return addNotificationActions$lambda$0;
            case 21:
                addNotificationActions$lambda$1 = BrazeNotificationActionUtils.addNotificationActions$lambda$1();
                return addNotificationActions$lambda$1;
            case 22:
                addNotificationAction$lambda$7 = BrazeNotificationActionUtils.addNotificationAction$lambda$7();
                return addNotificationAction$lambda$7;
            case 23:
                createNotification$lambda$0 = BrazeNotificationFactory.createNotification$lambda$0();
                return createNotification$lambda$0;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                populateNotificationBuilder$lambda$1 = BrazeNotificationFactory.Companion.populateNotificationBuilder$lambda$1();
                return populateNotificationBuilder$lambda$1;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                populateNotificationBuilder$lambda$2 = BrazeNotificationFactory.Companion.populateNotificationBuilder$lambda$2();
                return populateNotificationBuilder$lambda$2;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                styleIfSupported$lambda$0 = BrazeNotificationStyleFactory.Companion.setStyleIfSupported$lambda$0();
                return styleIfSupported$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                conversationalPushStyle$lambda$23 = BrazeNotificationStyleFactory.Companion.getConversationalPushStyle$lambda$23();
                return conversationalPushStyle$lambda$23;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                inlineImageStyle$lambda$11 = BrazeNotificationStyleFactory.Companion.getInlineImageStyle$lambda$11();
                return inlineImageStyle$lambda$11;
            default:
                inlineImageStyle$lambda$12 = BrazeNotificationStyleFactory.Companion.getInlineImageStyle$lambda$12();
                return inlineImageStyle$lambda$12;
        }
    }
}
