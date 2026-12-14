package V5;

import android.os.Bundle;
import com.braze.push.BrazeNotificationActionUtils;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16754a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f16755b;

    public /* synthetic */ a(Bundle bundle, int i10) {
        this.f16754a = i10;
        this.f16755b = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String addNotificationAction$lambda$10;
        String handlePushNotificationPayload$lambda$13;
        switch (this.f16754a) {
            case 0:
                addNotificationAction$lambda$10 = BrazeNotificationActionUtils.addNotificationAction$lambda$10(this.f16755b);
                return addNotificationAction$lambda$10;
            default:
                handlePushNotificationPayload$lambda$13 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$13(this.f16755b);
                return handlePushNotificationPayload$lambda$13;
        }
    }
}
