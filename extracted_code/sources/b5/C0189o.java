package B5;

import android.content.Intent;
import com.braze.Braze;
import com.braze.BrazeFlushPushDeliveryReceiver;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import com.braze.push.NotificationTrampolineActivity;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0189o implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f1588b;

    public /* synthetic */ C0189o(int i10, Intent intent) {
        this.f1587a = i10;
        this.f1588b = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String logPushNotificationOpened$lambda$58;
        String onReceive$lambda$0;
        String routeUserWithNotificationOpenedIntent$lambda$7;
        String sendPushActionIntent$lambda$79;
        String handleAdmRegistrationEventIfEnabled$lambda$4;
        String handlePush$performWork$lambda$0;
        String handlePush$performWork$lambda$1;
        String onResume$lambda$3;
        switch (this.f1587a) {
            case 0:
                logPushNotificationOpened$lambda$58 = Braze.logPushNotificationOpened$lambda$58(this.f1588b);
                return logPushNotificationOpened$lambda$58;
            case 1:
                onReceive$lambda$0 = BrazeFlushPushDeliveryReceiver.onReceive$lambda$0(this.f1588b);
                return onReceive$lambda$0;
            case 2:
                routeUserWithNotificationOpenedIntent$lambda$7 = BrazeNotificationUtils.routeUserWithNotificationOpenedIntent$lambda$7(this.f1588b);
                return routeUserWithNotificationOpenedIntent$lambda$7;
            case 3:
                sendPushActionIntent$lambda$79 = BrazeNotificationUtils.sendPushActionIntent$lambda$79(this.f1588b);
                return sendPushActionIntent$lambda$79;
            case 4:
                handleAdmRegistrationEventIfEnabled$lambda$4 = BrazePushReceiver.Companion.handleAdmRegistrationEventIfEnabled$lambda$4(this.f1588b);
                return handleAdmRegistrationEventIfEnabled$lambda$4;
            case 5:
                handlePush$performWork$lambda$0 = BrazePushReceiver.Companion.handlePush$performWork$lambda$0(this.f1588b);
                return handlePush$performWork$lambda$0;
            case 6:
                handlePush$performWork$lambda$1 = BrazePushReceiver.Companion.handlePush$performWork$lambda$1(this.f1588b);
                return handlePush$performWork$lambda$1;
            default:
                onResume$lambda$3 = NotificationTrampolineActivity.onResume$lambda$3(this.f1588b);
                return onResume$lambda$3;
        }
    }
}
