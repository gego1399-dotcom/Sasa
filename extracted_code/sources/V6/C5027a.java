package v6;

import com.braze.ui.inappmessage.listeners.DefaultInAppMessageWebViewClientListener;
import com.braze.ui.inappmessage.utils.BackgroundInAppMessagePreparer;
import com.braze.ui.inappmessage.utils.InAppMessageViewUtils;
import com.braze.ui.inappmessage.views.IInAppMessageBackEventListener;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: v6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5027a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56662a;

    public /* synthetic */ C5027a(int i10) {
        this.f56662a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String onOtherUrlAction$lambda$5;
        String onCloseAction$lambda$0;
        String onCloseAction$lambda$1;
        String onCustomEventAction$lambda$2;
        String onCustomEventAction$lambda$3;
        Unit a2;
        String prepareInAppMessage$lambda$0;
        String prepareInAppMessageWithBitmapDownload$lambda$10;
        String prepareInAppMessageWithBitmapDownload$lambda$11;
        String prepareInAppMessageWithBitmapDownload$lambda$13;
        String prepareInAppMessageWithBitmapDownload$lambda$14;
        String prepareInAppMessageWithHtml$lambda$17;
        String prepareInAppMessageWithHtml$lambda$18;
        String prepareInAppMessage$lambda$1;
        String prepareInAppMessage$lambda$2;
        String prepareInAppMessage$lambda$3;
        String prepareInAppMessageWithZippedAssetHtml$lambda$5;
        String prepareInAppMessageWithZippedAssetHtml$lambda$6;
        String prepareInAppMessageWithBitmapDownload$lambda$9;
        String closeInAppMessageOnKeycodeBack$lambda$3;
        String icon$lambda$0;
        String drawableColor$lambda$2;
        String onBackStarted$lambda$0;
        String applyDisplayCutoutMarginsToCloseButton$lambda$6;
        String resetMessageMargins$lambda$3$lambda$2$lambda$1;
        String applyDisplayCutoutMarginsToContentArea$lambda$7;
        switch (this.f56662a) {
            case 0:
                onOtherUrlAction$lambda$5 = DefaultInAppMessageWebViewClientListener.onOtherUrlAction$lambda$5();
                return onOtherUrlAction$lambda$5;
            case 1:
                onCloseAction$lambda$0 = DefaultInAppMessageWebViewClientListener.onCloseAction$lambda$0();
                return onCloseAction$lambda$0;
            case 2:
                onCloseAction$lambda$1 = DefaultInAppMessageWebViewClientListener.onCloseAction$lambda$1();
                return onCloseAction$lambda$1;
            case 3:
                onCustomEventAction$lambda$2 = DefaultInAppMessageWebViewClientListener.onCustomEventAction$lambda$2();
                return onCustomEventAction$lambda$2;
            case 4:
                onCustomEventAction$lambda$3 = DefaultInAppMessageWebViewClientListener.onCustomEventAction$lambda$3();
                return onCustomEventAction$lambda$3;
            case 5:
                return Unit.INSTANCE;
            case 6:
                a2 = CheckoutRememberMe.a();
                return a2;
            case 7:
                return Unit.INSTANCE;
            case 8:
                return Unit.INSTANCE;
            case 9:
                return Unit.INSTANCE;
            case 10:
                prepareInAppMessage$lambda$0 = BackgroundInAppMessagePreparer.prepareInAppMessage$lambda$0();
                return prepareInAppMessage$lambda$0;
            case 11:
                prepareInAppMessageWithBitmapDownload$lambda$10 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$10();
                return prepareInAppMessageWithBitmapDownload$lambda$10;
            case 12:
                prepareInAppMessageWithBitmapDownload$lambda$11 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$11();
                return prepareInAppMessageWithBitmapDownload$lambda$11;
            case 13:
                prepareInAppMessageWithBitmapDownload$lambda$13 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$13();
                return prepareInAppMessageWithBitmapDownload$lambda$13;
            case 14:
                prepareInAppMessageWithBitmapDownload$lambda$14 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$14();
                return prepareInAppMessageWithBitmapDownload$lambda$14;
            case 15:
                prepareInAppMessageWithHtml$lambda$17 = BackgroundInAppMessagePreparer.prepareInAppMessageWithHtml$lambda$17();
                return prepareInAppMessageWithHtml$lambda$17;
            case 16:
                prepareInAppMessageWithHtml$lambda$18 = BackgroundInAppMessagePreparer.prepareInAppMessageWithHtml$lambda$18();
                return prepareInAppMessageWithHtml$lambda$18;
            case 17:
                prepareInAppMessage$lambda$1 = BackgroundInAppMessagePreparer.prepareInAppMessage$lambda$1();
                return prepareInAppMessage$lambda$1;
            case 18:
                prepareInAppMessage$lambda$2 = BackgroundInAppMessagePreparer.prepareInAppMessage$lambda$2();
                return prepareInAppMessage$lambda$2;
            case 19:
                prepareInAppMessage$lambda$3 = BackgroundInAppMessagePreparer.prepareInAppMessage$lambda$3();
                return prepareInAppMessage$lambda$3;
            case 20:
                prepareInAppMessageWithZippedAssetHtml$lambda$5 = BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$5();
                return prepareInAppMessageWithZippedAssetHtml$lambda$5;
            case 21:
                prepareInAppMessageWithZippedAssetHtml$lambda$6 = BackgroundInAppMessagePreparer.prepareInAppMessageWithZippedAssetHtml$lambda$6();
                return prepareInAppMessageWithZippedAssetHtml$lambda$6;
            case 22:
                prepareInAppMessageWithBitmapDownload$lambda$9 = BackgroundInAppMessagePreparer.prepareInAppMessageWithBitmapDownload$lambda$9();
                return prepareInAppMessageWithBitmapDownload$lambda$9;
            case 23:
                closeInAppMessageOnKeycodeBack$lambda$3 = InAppMessageViewUtils.closeInAppMessageOnKeycodeBack$lambda$3();
                return closeInAppMessageOnKeycodeBack$lambda$3;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                icon$lambda$0 = InAppMessageViewUtils.setIcon$lambda$0();
                return icon$lambda$0;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                drawableColor$lambda$2 = InAppMessageViewUtils.setDrawableColor$lambda$2();
                return drawableColor$lambda$2;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                onBackStarted$lambda$0 = IInAppMessageBackEventListener.onBackStarted$lambda$0();
                return onBackStarted$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                applyDisplayCutoutMarginsToCloseButton$lambda$6 = InAppMessageFullView.applyDisplayCutoutMarginsToCloseButton$lambda$6();
                return applyDisplayCutoutMarginsToCloseButton$lambda$6;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                resetMessageMargins$lambda$3$lambda$2$lambda$1 = InAppMessageFullView.resetMessageMargins$lambda$3$lambda$2$lambda$1();
                return resetMessageMargins$lambda$3$lambda$2$lambda$1;
            default:
                applyDisplayCutoutMarginsToContentArea$lambda$7 = InAppMessageFullView.applyDisplayCutoutMarginsToContentArea$lambda$7();
                return applyDisplayCutoutMarginsToContentArea$lambda$7;
        }
    }
}
