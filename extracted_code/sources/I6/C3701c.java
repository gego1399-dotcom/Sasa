package i6;

import com.braze.BrazeUser;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.brazeactions.steps.SetEmailSubscriptionStep;
import com.braze.ui.actions.brazeactions.steps.SetPushNotificationSubscriptionStep;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: i6.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3701c implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NotificationSubscriptionType f46969b;

    public /* synthetic */ C3701c(NotificationSubscriptionType notificationSubscriptionType, int i10) {
        this.f46968a = i10;
        this.f46969b = notificationSubscriptionType;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit emailNotificationSubscriptionType$lambda$13;
        Unit pushNotificationSubscriptionType$lambda$15;
        Unit run$lambda$2;
        Unit run$lambda$22;
        switch (this.f46968a) {
            case 0:
                emailNotificationSubscriptionType$lambda$13 = UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$13(this.f46969b, (BrazeUser) obj);
                return emailNotificationSubscriptionType$lambda$13;
            case 1:
                pushNotificationSubscriptionType$lambda$15 = UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$15(this.f46969b, (BrazeUser) obj);
                return pushNotificationSubscriptionType$lambda$15;
            case 2:
                run$lambda$2 = SetEmailSubscriptionStep.run$lambda$2(this.f46969b, (BrazeUser) obj);
                return run$lambda$2;
            default:
                run$lambda$22 = SetPushNotificationSubscriptionStep.run$lambda$2(this.f46969b, (BrazeUser) obj);
                return run$lambda$22;
        }
    }
}
