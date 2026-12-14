package i6;

import com.braze.ui.UserJavascriptInterfaceBase;
import com.braze.ui.actions.UriAction;
import com.braze.ui.actions.brazeactions.BrazeActionParser;
import com.braze.ui.banners.listeners.DefaultBannerWebViewClientListener;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import com.braze.ui.inappmessage.utils.BackgroundInAppMessagePreparer;
import com.braze.ui.inappmessage.views.InAppMessageBaseView;
import com.braze.ui.support.UriUtils;
import kotlin.jvm.functions.Function0;

/* renamed from: i6.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3702d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46971b;

    public /* synthetic */ C3702d(String str, int i10) {
        this.f46970a = i10;
        this.f46971b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String customUserAttributeArray$lambda$19;
        String pushNotificationSubscriptionType$lambda$14;
        String dateOfBirth$lambda$5;
        String dateOfBirth$lambda$6;
        String intentArrayWithConfiguredBackStack$lambda$10;
        String intentArrayWithConfiguredBackStack$lambda$12;
        String webViewActivityIntent$lambda$7;
        String brazeActionVersionAndJson$lambda$8;
        String execute$lambda$2;
        String onOtherUrlAction$lambda$3;
        String onOtherUrlAction$lambda$6;
        String onOtherUrlAction$lambda$7;
        String onOtherUrlAction$lambda$8;
        String prepareInAppMessageWithBitmapDownload$lambda$12;
        String handleLocalImage$lambda$15;
        String handleLocalImage$lambda$16;
        String prepareInAppMessageWithZippedAssetHtml$lambda$4;
        String prepareInAppMessageWithZippedAssetHtml$lambda$7;
        String appropriateImageUrl$lambda$0;
        String isActivityRegisteredInManifest$lambda$3;
        switch (this.f46970a) {
            case 0:
                customUserAttributeArray$lambda$19 = UserJavascriptInterfaceBase.setCustomUserAttributeArray$lambda$19(this.f46971b);
                return customUserAttributeArray$lambda$19;
            case 1:
                pushNotificationSubscriptionType$lambda$14 = UserJavascriptInterfaceBase.setPushNotificationSubscriptionType$lambda$14(this.f46971b);
                return pushNotificationSubscriptionType$lambda$14;
            case 2:
                dateOfBirth$lambda$5 = UserJavascriptInterfaceBase.setDateOfBirth$lambda$5(this.f46971b);
                return dateOfBirth$lambda$5;
            case 3:
                dateOfBirth$lambda$6 = UserJavascriptInterfaceBase.setDateOfBirth$lambda$6(this.f46971b);
                return dateOfBirth$lambda$6;
            case 4:
                intentArrayWithConfiguredBackStack$lambda$10 = UriAction.getIntentArrayWithConfiguredBackStack$lambda$10(this.f46971b);
                return intentArrayWithConfiguredBackStack$lambda$10;
            case 5:
                intentArrayWithConfiguredBackStack$lambda$12 = UriAction.getIntentArrayWithConfiguredBackStack$lambda$12(this.f46971b);
                return intentArrayWithConfiguredBackStack$lambda$12;
            case 6:
                webViewActivityIntent$lambda$7 = UriAction.getWebViewActivityIntent$lambda$7(this.f46971b);
                return webViewActivityIntent$lambda$7;
            case 7:
                brazeActionVersionAndJson$lambda$8 = BrazeActionParser.getBrazeActionVersionAndJson$lambda$8(this.f46971b);
                return brazeActionVersionAndJson$lambda$8;
            case 8:
                execute$lambda$2 = BrazeActionParser.execute$lambda$2(this.f46971b);
                return execute$lambda$2;
            case 9:
                onOtherUrlAction$lambda$3 = DefaultBannerWebViewClientListener.onOtherUrlAction$lambda$3(this.f46971b);
                return onOtherUrlAction$lambda$3;
            case 10:
                onOtherUrlAction$lambda$6 = DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$6(this.f46971b);
                return onOtherUrlAction$lambda$6;
            case 11:
                onOtherUrlAction$lambda$7 = DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$7(this.f46971b);
                return onOtherUrlAction$lambda$7;
            case 12:
                onOtherUrlAction$lambda$8 = DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$8(this.f46971b);
                return onOtherUrlAction$lambda$8;
            case 13:
                prepareInAppMessageWithBitmapDownload$lambda$12 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$12(this.f46971b);
                return prepareInAppMessageWithBitmapDownload$lambda$12;
            case 14:
                handleLocalImage$lambda$15 = BackgroundInAppMessagePreparer.handleLocalImage$lambda$15(this.f46971b);
                return handleLocalImage$lambda$15;
            case 15:
                handleLocalImage$lambda$16 = BackgroundInAppMessagePreparer.handleLocalImage$lambda$16(this.f46971b);
                return handleLocalImage$lambda$16;
            case 16:
                prepareInAppMessageWithZippedAssetHtml$lambda$4 = BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$4(this.f46971b);
                return prepareInAppMessageWithZippedAssetHtml$lambda$4;
            case 17:
                prepareInAppMessageWithZippedAssetHtml$lambda$7 = BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$7(this.f46971b);
                return prepareInAppMessageWithZippedAssetHtml$lambda$7;
            case 18:
                appropriateImageUrl$lambda$0 = InAppMessageBaseView.Companion.getAppropriateImageUrl$lambda$0(this.f46971b);
                return appropriateImageUrl$lambda$0;
            default:
                isActivityRegisteredInManifest$lambda$3 = UriUtils.isActivityRegisteredInManifest$lambda$3(this.f46971b);
                return isActivityRegisteredInManifest$lambda$3;
        }
    }
}
