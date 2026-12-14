package M5;

import com.braze.managers.g0;
import com.braze.push.BrazeNotificationUtils;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.deliveryhero.perseus.Perseus;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f10168b;

    public /* synthetic */ g(int i10, Integer num) {
        this.f10167a = i10;
        this.f10168b = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String notificationId$lambda$16;
        String notificationPriority$lambda$21$lambda$20;
        String visibilityIfPresentAndSupported$lambda$56;
        boolean updateAsync$lambda$0$7;
        String resetAfterInAppMessageClose$lambda$36;
        switch (this.f10167a) {
            case 0:
                return g0.b(this.f10168b);
            case 1:
                notificationId$lambda$16 = BrazeNotificationUtils.getNotificationId$lambda$16(this.f10168b);
                return notificationId$lambda$16;
            case 2:
                notificationPriority$lambda$21$lambda$20 = BrazeNotificationUtils.getNotificationPriority$lambda$21$lambda$20(this.f10168b);
                return notificationPriority$lambda$21$lambda$20;
            case 3:
                visibilityIfPresentAndSupported$lambda$56 = BrazeNotificationUtils.setVisibilityIfPresentAndSupported$lambda$56(this.f10168b);
                return visibilityIfPresentAndSupported$lambda$56;
            case 4:
                updateAsync$lambda$0$7 = Perseus.updateAsync$lambda$0$7(this.f10168b);
                return Boolean.valueOf(updateAsync$lambda$0$7);
            default:
                resetAfterInAppMessageClose$lambda$36 = BrazeInAppMessageManager.resetAfterInAppMessageClose$lambda$36(this.f10168b);
                return resetAfterInAppMessageClose$lambda$36;
        }
    }
}
