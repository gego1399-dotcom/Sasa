package V5;

import com.braze.models.push.BrazeNotificationPayload;
import com.braze.push.BrazeNotificationFactory;
import com.braze.push.BrazeNotificationUtils;
import com.braze.push.BrazePushReceiver;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16758a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeNotificationPayload f16759b;

    public /* synthetic */ c(BrazeNotificationPayload brazeNotificationPayload, int i10) {
        this.f16758a = i10;
        this.f16759b = brazeNotificationPayload;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String populateNotificationBuilder$lambda$0;
        String publicVersionIfPresentAndSupported$lambda$57;
        String handlePushNotificationPayload$lambda$21;
        switch (this.f16758a) {
            case 0:
                populateNotificationBuilder$lambda$0 = BrazeNotificationFactory.Companion.populateNotificationBuilder$lambda$0(this.f16759b);
                return populateNotificationBuilder$lambda$0;
            case 1:
                publicVersionIfPresentAndSupported$lambda$57 = BrazeNotificationUtils.setPublicVersionIfPresentAndSupported$lambda$57(this.f16759b);
                return publicVersionIfPresentAndSupported$lambda$57;
            default:
                handlePushNotificationPayload$lambda$21 = BrazePushReceiver.Companion.handlePushNotificationPayload$lambda$21(this.f16759b);
                return handlePushNotificationPayload$lambda$21;
        }
    }
}
