package B5;

import com.braze.Braze;
import com.braze.BrazeActivityLifecycleCallbackListener;
import com.braze.BrazeUser;
import com.braze.brazeplugin.BrazePlugin;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1510a;

    public /* synthetic */ L(int i10) {
        this.f1510a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String configure$lambda$18$lambda$17;
        String shouldAllowSingletonInitialization$lambda$47;
        String shouldAllowSingletonInitialization$lambda$48;
        String shouldAllowSingletonInitialization$lambda$49;
        String onActivityPaused$lambda$9;
        String onActivityResumed$lambda$6;
        String shouldHandleLifecycleMethodsInActivity$lambda$11;
        String customAttribute$lambda$70;
        String onAttachedToActivity$lambda$1;
        String onMethodCall$lambda$24;
        String onMethodCall$lambda$26;
        String onMethodCall$lambda$6;
        String onMethodCall$lambda$28;
        String onMethodCall$lambda$30;
        String onMethodCall$lambda$32;
        String onMethodCall$lambda$34;
        String onMethodCall$lambda$36;
        String onMethodCall$lambda$7;
        String onMethodCall$lambda$38;
        String onMethodCall$lambda$40;
        String onMethodCall$lambda$42;
        String onMethodCall$lambda$44;
        String onMethodCall$lambda$8;
        String onMethodCall$lambda$55;
        String onMethodCall$lambda$57;
        String onMethodCall$lambda$59;
        String onMethodCall$lambda$17;
        String onMethodCall$lambda$61;
        String onMethodCall$lambda$10;
        String onMethodCall$lambda$12;
        switch (this.f1510a) {
            case 0:
                configure$lambda$18$lambda$17 = Braze.Companion.configure$lambda$18$lambda$17();
                return configure$lambda$18$lambda$17;
            case 1:
                shouldAllowSingletonInitialization$lambda$47 = Braze.Companion.shouldAllowSingletonInitialization$lambda$47();
                return shouldAllowSingletonInitialization$lambda$47;
            case 2:
                shouldAllowSingletonInitialization$lambda$48 = Braze.Companion.shouldAllowSingletonInitialization$lambda$48();
                return shouldAllowSingletonInitialization$lambda$48;
            case 3:
                shouldAllowSingletonInitialization$lambda$49 = Braze.Companion.shouldAllowSingletonInitialization$lambda$49();
                return shouldAllowSingletonInitialization$lambda$49;
            case 4:
                onActivityPaused$lambda$9 = BrazeActivityLifecycleCallbackListener.onActivityPaused$lambda$9();
                return onActivityPaused$lambda$9;
            case 5:
                onActivityResumed$lambda$6 = BrazeActivityLifecycleCallbackListener.onActivityResumed$lambda$6();
                return onActivityResumed$lambda$6;
            case 6:
                shouldHandleLifecycleMethodsInActivity$lambda$11 = BrazeActivityLifecycleCallbackListener.shouldHandleLifecycleMethodsInActivity$lambda$11();
                return shouldHandleLifecycleMethodsInActivity$lambda$11;
            case 7:
                customAttribute$lambda$70 = BrazeUser.setCustomAttribute$lambda$70();
                return customAttribute$lambda$70;
            case 8:
                onAttachedToActivity$lambda$1 = BrazePlugin.onAttachedToActivity$lambda$1();
                return onAttachedToActivity$lambda$1;
            case 9:
                onMethodCall$lambda$24 = BrazePlugin.onMethodCall$lambda$24();
                return onMethodCall$lambda$24;
            case 10:
                onMethodCall$lambda$26 = BrazePlugin.onMethodCall$lambda$26();
                return onMethodCall$lambda$26;
            case 11:
                onMethodCall$lambda$6 = BrazePlugin.onMethodCall$lambda$6();
                return onMethodCall$lambda$6;
            case 12:
                onMethodCall$lambda$28 = BrazePlugin.onMethodCall$lambda$28();
                return onMethodCall$lambda$28;
            case 13:
                onMethodCall$lambda$30 = BrazePlugin.onMethodCall$lambda$30();
                return onMethodCall$lambda$30;
            case 14:
                onMethodCall$lambda$32 = BrazePlugin.onMethodCall$lambda$32();
                return onMethodCall$lambda$32;
            case 15:
                onMethodCall$lambda$34 = BrazePlugin.onMethodCall$lambda$34();
                return onMethodCall$lambda$34;
            case 16:
                onMethodCall$lambda$36 = BrazePlugin.onMethodCall$lambda$36();
                return onMethodCall$lambda$36;
            case 17:
                onMethodCall$lambda$7 = BrazePlugin.onMethodCall$lambda$7();
                return onMethodCall$lambda$7;
            case 18:
                onMethodCall$lambda$38 = BrazePlugin.onMethodCall$lambda$38();
                return onMethodCall$lambda$38;
            case 19:
                onMethodCall$lambda$40 = BrazePlugin.onMethodCall$lambda$40();
                return onMethodCall$lambda$40;
            case 20:
                onMethodCall$lambda$42 = BrazePlugin.onMethodCall$lambda$42();
                return onMethodCall$lambda$42;
            case 21:
                onMethodCall$lambda$44 = BrazePlugin.onMethodCall$lambda$44();
                return onMethodCall$lambda$44;
            case 22:
                onMethodCall$lambda$8 = BrazePlugin.onMethodCall$lambda$8();
                return onMethodCall$lambda$8;
            case 23:
                onMethodCall$lambda$55 = BrazePlugin.onMethodCall$lambda$55();
                return onMethodCall$lambda$55;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                onMethodCall$lambda$57 = BrazePlugin.onMethodCall$lambda$57();
                return onMethodCall$lambda$57;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                onMethodCall$lambda$59 = BrazePlugin.onMethodCall$lambda$59();
                return onMethodCall$lambda$59;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                onMethodCall$lambda$17 = BrazePlugin.onMethodCall$lambda$17();
                return onMethodCall$lambda$17;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                onMethodCall$lambda$61 = BrazePlugin.onMethodCall$lambda$61();
                return onMethodCall$lambda$61;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                onMethodCall$lambda$10 = BrazePlugin.onMethodCall$lambda$10();
                return onMethodCall$lambda$10;
            default:
                onMethodCall$lambda$12 = BrazePlugin.onMethodCall$lambda$12();
                return onMethodCall$lambda$12;
        }
    }
}
