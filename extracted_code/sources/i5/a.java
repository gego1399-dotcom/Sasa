package I5;

import com.braze.enums.Month;
import com.braze.managers.n;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import com.braze.support.PermissionUtils;
import com.braze.support.ValidationUtils;
import com.braze.support.o;
import com.braze.triggers.managers.c;
import com.braze.ui.contentcards.adapters.ContentCardAdapter;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView;
import com.braze.ui.inappmessage.views.InAppMessageImmersiveBaseView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7508b;

    public /* synthetic */ a(int i10, int i11) {
        this.f7507a = i11;
        this.f7508b = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String month$lambda$2$lambda$1;
        String _set_durationInMilliseconds_$lambda$0;
        String _set_durationInMilliseconds_$lambda$1;
        String notificationId$lambda$19;
        String notificationDurationAlarm$lambda$15;
        String cancelNotification$lambda$63;
        String handleCancelNotificationAction$lambda$61;
        String handlePushNotificationPayload$lambda$12;
        String incrementPermissionRequestCount$lambda$11;
        String wouldPushPermissionPromptDisplay$lambda$7;
        String wouldPushPermissionPromptDisplay$lambda$9;
        String isValidLogPurchaseInput$lambda$6;
        String isValidLogPurchaseInput$lambda$7;
        String onViewAttachedToWindow$lambda$1;
        String onViewDetachedFromWindow$lambda$2;
        String addInAppMessageViewToViewGroup$lambda$7;
        String open$lambda$1;
        String _get_messageWebView_$lambda$2;
        String str;
        switch (this.f7507a) {
            case 0:
                month$lambda$2$lambda$1 = Month.Companion.getMonth$lambda$2$lambda$1(this.f7508b);
                return month$lambda$2$lambda$1;
            case 1:
                return n.b(this.f7508b);
            case 2:
                return n.a(this.f7508b);
            case 3:
                _set_durationInMilliseconds_$lambda$0 = InAppMessageBase._set_durationInMilliseconds_$lambda$0(this.f7508b);
                return _set_durationInMilliseconds_$lambda$0;
            case 4:
                _set_durationInMilliseconds_$lambda$1 = InAppMessageBase._set_durationInMilliseconds_$lambda$1(this.f7508b);
                return _set_durationInMilliseconds_$lambda$1;
            case 5:
                notificationId$lambda$19 = BrazeNotificationUtils.getNotificationId$lambda$19(this.f7508b);
                return notificationId$lambda$19;
            case 6:
                notificationDurationAlarm$lambda$15 = BrazeNotificationUtils.setNotificationDurationAlarm$lambda$15(this.f7508b);
                return notificationDurationAlarm$lambda$15;
            case 7:
                cancelNotification$lambda$63 = BrazeNotificationUtils.cancelNotification$lambda$63(this.f7508b);
                return cancelNotification$lambda$63;
            case 8:
                handleCancelNotificationAction$lambda$61 = BrazeNotificationUtils.handleCancelNotificationAction$lambda$61(this.f7508b);
                return handleCancelNotificationAction$lambda$61;
            case 9:
                handlePushNotificationPayload$lambda$12 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$12(this.f7508b);
                return handlePushNotificationPayload$lambda$12;
            case 10:
                incrementPermissionRequestCount$lambda$11 = PermissionUtils.incrementPermissionRequestCount$lambda$11(this.f7508b);
                return incrementPermissionRequestCount$lambda$11;
            case 11:
                wouldPushPermissionPromptDisplay$lambda$7 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$7(this.f7508b);
                return wouldPushPermissionPromptDisplay$lambda$7;
            case 12:
                wouldPushPermissionPromptDisplay$lambda$9 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$9(this.f7508b);
                return wouldPushPermissionPromptDisplay$lambda$9;
            case 13:
                isValidLogPurchaseInput$lambda$6 = ValidationUtils.isValidLogPurchaseInput$lambda$6(this.f7508b);
                return isValidLogPurchaseInput$lambda$6;
            case 14:
                isValidLogPurchaseInput$lambda$7 = ValidationUtils.isValidLogPurchaseInput$lambda$7(this.f7508b);
                return isValidLogPurchaseInput$lambda$7;
            case 15:
                return o.a(this.f7508b);
            case 16:
                return c.a(this.f7508b);
            case 17:
                onViewAttachedToWindow$lambda$1 = ContentCardAdapter.onViewAttachedToWindow$lambda$1(this.f7508b);
                return onViewAttachedToWindow$lambda$1;
            case 18:
                onViewDetachedFromWindow$lambda$2 = ContentCardAdapter.onViewDetachedFromWindow$lambda$2(this.f7508b);
                return onViewDetachedFromWindow$lambda$2;
            case 19:
                addInAppMessageViewToViewGroup$lambda$7 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$7(this.f7508b);
                return addInAppMessageViewToViewGroup$lambda$7;
            case 20:
                open$lambda$1 = DefaultInAppMessageViewWrapper.open$lambda$1(this.f7508b);
                return open$lambda$1;
            case 21:
                _get_messageWebView_$lambda$2 = InAppMessageHtmlBaseView._get_messageWebView_$lambda$2(this.f7508b);
                return _get_messageWebView_$lambda$2;
            default:
                str = InAppMessageImmersiveBaseView.setupDirectionalNavigation$lambda$1(this.f7508b);
                return str;
        }
    }
}
