package t6;

import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: t6.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4859b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55124a;

    public /* synthetic */ C4859b(int i10) {
        this.f55124a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String displayInAppMessage$lambda$48;
        String displayInAppMessage$lambda$38;
        String displayInAppMessage$lambda$39;
        String displayInAppMessage$lambda$40;
        String displayInAppMessage$lambda$41;
        String displayInAppMessage$lambda$42;
        String displayInAppMessage$lambda$43;
        String displayInAppMessage$lambda$44;
        String displayInAppMessage$lambda$45;
        String displayInAppMessage$lambda$46;
        String unregisterInAppMessageManager$lambda$22;
        String resumeWebviewIfNecessary$lambda$63;
        String resetAfterInAppMessageClose$lambda$35;
        String verifyOrientationStatus$lambda$58;
        String verifyOrientationStatus$lambda$59;
        String verifyOrientationStatus$lambda$60;
        String verifyOrientationStatus$lambda$61;
        String unregisterInAppMessageManager$lambda$23;
        String displayInAppMessage$lambda$51$lambda$49;
        String displayInAppMessage$lambda$51$lambda$50;
        String closeInAppMessageView$lambda$26;
        String addInAppMessageViewToViewGroup$lambda$6;
        String addInAppMessageViewToViewGroup$lambda$13;
        String addInAppMessageViewToViewGroup$lambda$14;
        String addInAppMessageViewToViewGroup$lambda$15;
        String addInAppMessageViewToViewGroup$lambda$12$lambda$8;
        String addInAppMessageViewToViewGroup$lambda$12$lambda$9;
        String addInAppMessageViewToViewGroup$lambda$12$lambda$10;
        String close$lambda$3;
        String addInAppMessageViewToViewGroup$lambda$12$lambda$11;
        switch (this.f55124a) {
            case 0:
                displayInAppMessage$lambda$48 = BrazeInAppMessageManager.displayInAppMessage$lambda$48();
                return displayInAppMessage$lambda$48;
            case 1:
                displayInAppMessage$lambda$38 = BrazeInAppMessageManager.displayInAppMessage$lambda$38();
                return displayInAppMessage$lambda$38;
            case 2:
                displayInAppMessage$lambda$39 = BrazeInAppMessageManager.displayInAppMessage$lambda$39();
                return displayInAppMessage$lambda$39;
            case 3:
                displayInAppMessage$lambda$40 = BrazeInAppMessageManager.displayInAppMessage$lambda$40();
                return displayInAppMessage$lambda$40;
            case 4:
                displayInAppMessage$lambda$41 = BrazeInAppMessageManager.displayInAppMessage$lambda$41();
                return displayInAppMessage$lambda$41;
            case 5:
                displayInAppMessage$lambda$42 = BrazeInAppMessageManager.displayInAppMessage$lambda$42();
                return displayInAppMessage$lambda$42;
            case 6:
                displayInAppMessage$lambda$43 = BrazeInAppMessageManager.displayInAppMessage$lambda$43();
                return displayInAppMessage$lambda$43;
            case 7:
                displayInAppMessage$lambda$44 = BrazeInAppMessageManager.displayInAppMessage$lambda$44();
                return displayInAppMessage$lambda$44;
            case 8:
                displayInAppMessage$lambda$45 = BrazeInAppMessageManager.displayInAppMessage$lambda$45();
                return displayInAppMessage$lambda$45;
            case 9:
                displayInAppMessage$lambda$46 = BrazeInAppMessageManager.displayInAppMessage$lambda$46();
                return displayInAppMessage$lambda$46;
            case 10:
                unregisterInAppMessageManager$lambda$22 = BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$22();
                return unregisterInAppMessageManager$lambda$22;
            case 11:
                resumeWebviewIfNecessary$lambda$63 = BrazeInAppMessageManager.resumeWebviewIfNecessary$lambda$63();
                return resumeWebviewIfNecessary$lambda$63;
            case 12:
                resetAfterInAppMessageClose$lambda$35 = BrazeInAppMessageManager.resetAfterInAppMessageClose$lambda$35();
                return resetAfterInAppMessageClose$lambda$35;
            case 13:
                verifyOrientationStatus$lambda$58 = BrazeInAppMessageManager.verifyOrientationStatus$lambda$58();
                return verifyOrientationStatus$lambda$58;
            case 14:
                verifyOrientationStatus$lambda$59 = BrazeInAppMessageManager.verifyOrientationStatus$lambda$59();
                return verifyOrientationStatus$lambda$59;
            case 15:
                verifyOrientationStatus$lambda$60 = BrazeInAppMessageManager.verifyOrientationStatus$lambda$60();
                return verifyOrientationStatus$lambda$60;
            case 16:
                verifyOrientationStatus$lambda$61 = BrazeInAppMessageManager.verifyOrientationStatus$lambda$61();
                return verifyOrientationStatus$lambda$61;
            case 17:
                unregisterInAppMessageManager$lambda$23 = BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$23();
                return unregisterInAppMessageManager$lambda$23;
            case 18:
                displayInAppMessage$lambda$51$lambda$49 = BrazeInAppMessageManager.displayInAppMessage$lambda$51$lambda$49();
                return displayInAppMessage$lambda$51$lambda$49;
            case 19:
                displayInAppMessage$lambda$51$lambda$50 = BrazeInAppMessageManager.displayInAppMessage$lambda$51$lambda$50();
                return displayInAppMessage$lambda$51$lambda$50;
            case 20:
                closeInAppMessageView$lambda$26 = DefaultInAppMessageViewWrapper.closeInAppMessageView$lambda$26();
                return closeInAppMessageView$lambda$26;
            case 21:
                addInAppMessageViewToViewGroup$lambda$6 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$6();
                return addInAppMessageViewToViewGroup$lambda$6;
            case 22:
                addInAppMessageViewToViewGroup$lambda$13 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$13();
                return addInAppMessageViewToViewGroup$lambda$13;
            case 23:
                addInAppMessageViewToViewGroup$lambda$14 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$14();
                return addInAppMessageViewToViewGroup$lambda$14;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                addInAppMessageViewToViewGroup$lambda$15 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$15();
                return addInAppMessageViewToViewGroup$lambda$15;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                addInAppMessageViewToViewGroup$lambda$12$lambda$8 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$8();
                return addInAppMessageViewToViewGroup$lambda$12$lambda$8;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                addInAppMessageViewToViewGroup$lambda$12$lambda$9 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$9();
                return addInAppMessageViewToViewGroup$lambda$12$lambda$9;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                addInAppMessageViewToViewGroup$lambda$12$lambda$10 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$10();
                return addInAppMessageViewToViewGroup$lambda$12$lambda$10;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                close$lambda$3 = DefaultInAppMessageViewWrapper.close$lambda$3();
                return close$lambda$3;
            default:
                addInAppMessageViewToViewGroup$lambda$12$lambda$11 = DefaultInAppMessageViewWrapper.addInAppMessageViewToViewGroup$lambda$12$lambda$11();
                return addInAppMessageViewToViewGroup$lambda$12$lambda$11;
        }
    }
}
