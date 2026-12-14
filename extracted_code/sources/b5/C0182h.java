package B5;

import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.managers.l0;
import com.braze.push.BrazeFirebaseMessagingService;
import com.braze.storage.e1;
import com.braze.storage.f1;
import com.braze.storage.k2;
import com.braze.storage.w2;
import com.braze.support.JsonUtils;
import com.braze.support.PermissionUtils;
import com.braze.support.ValidationUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: B5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0182h implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1568a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1569b;

    public /* synthetic */ C0182h(String str, int i10) {
        this.f1568a = i10;
        this.f1569b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String verifyProperSdkSetup$lambda$206;
        String _set_registeredPushToken_$lambda$36$lambda$33;
        String _set_registeredPushToken_$lambda$36$lambda$35;
        String logCustomEvent$lambda$44;
        String _set_registeredPushToken_$lambda$32;
        String customUserAttribute$lambda$47;
        String customUserAttribute$lambda$43;
        String fromString$lambda$1;
        String handleOnNewToken$lambda$0;
        String handleOnNewToken$lambda$1;
        String handleOnNewToken$lambda$2;
        String mergeJsonObjects$lambda$3$lambda$2;
        String mergeJsonObjects$lambda$5$lambda$4;
        String hasPermission$lambda$0;
        String isValidLogCustomEventInput$lambda$9;
        switch (this.f1568a) {
            case 0:
                verifyProperSdkSetup$lambda$206 = Braze.verifyProperSdkSetup$lambda$206(this.f1569b);
                return verifyProperSdkSetup$lambda$206;
            case 1:
                _set_registeredPushToken_$lambda$36$lambda$33 = Braze._set_registeredPushToken_$lambda$36$lambda$33(this.f1569b);
                return _set_registeredPushToken_$lambda$36$lambda$33;
            case 2:
                _set_registeredPushToken_$lambda$36$lambda$35 = Braze._set_registeredPushToken_$lambda$36$lambda$35(this.f1569b);
                return _set_registeredPushToken_$lambda$36$lambda$35;
            case 3:
                logCustomEvent$lambda$44 = Braze.logCustomEvent$lambda$44(this.f1569b);
                return logCustomEvent$lambda$44;
            case 4:
                _set_registeredPushToken_$lambda$32 = Braze._set_registeredPushToken_$lambda$32(this.f1569b);
                return _set_registeredPushToken_$lambda$32;
            case 5:
                customUserAttribute$lambda$47 = BrazeUser.setCustomUserAttribute$lambda$47(this.f1569b);
                return customUserAttribute$lambda$47;
            case 6:
                customUserAttribute$lambda$43 = BrazeUser.setCustomUserAttribute$lambda$43(this.f1569b);
                return customUserAttribute$lambda$43;
            case 7:
                return com.braze.configuration.e.a(this.f1569b);
            case 8:
                fromString$lambda$1 = DelayedInitializationAnalyticsBehavior.Companion.fromString$lambda$1(this.f1569b);
                return fromString$lambda$1;
            case 9:
                return com.braze.enums.b.b(this.f1569b);
            case 10:
                return com.braze.managers.j.d(this.f1569b);
            case 11:
                return l0.b(this.f1569b);
            case 12:
                return com.braze.managers.x.a(this.f1569b);
            case 13:
                handleOnNewToken$lambda$0 = BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$0(this.f1569b);
                return handleOnNewToken$lambda$0;
            case 14:
                handleOnNewToken$lambda$1 = BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$1(this.f1569b);
                return handleOnNewToken$lambda$1;
            case 15:
                handleOnNewToken$lambda$2 = BrazeFirebaseMessagingService.Companion.handleOnNewToken$lambda$2(this.f1569b);
                return handleOnNewToken$lambda$2;
            case 16:
                return com.braze.requests.d.a(this.f1569b);
            case 17:
                return com.braze.requests.l.b(this.f1569b);
            case 18:
                return e1.a(this.f1569b);
            case 19:
                return f1.a(this.f1569b);
            case 20:
                return com.braze.storage.j.a(this.f1569b);
            case 21:
                return k2.a(this.f1569b, "40.1.1");
            case 22:
                return com.braze.storage.p.d(this.f1569b);
            case 23:
                return w2.a(this.f1569b);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                mergeJsonObjects$lambda$3$lambda$2 = JsonUtils.mergeJsonObjects$lambda$3$lambda$2(this.f1569b);
                return mergeJsonObjects$lambda$3$lambda$2;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                mergeJsonObjects$lambda$5$lambda$4 = JsonUtils.mergeJsonObjects$lambda$5$lambda$4(this.f1569b);
                return mergeJsonObjects$lambda$5$lambda$4;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                hasPermission$lambda$0 = PermissionUtils.hasPermission$lambda$0(this.f1569b);
                return hasPermission$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                isValidLogCustomEventInput$lambda$9 = ValidationUtils.isValidLogCustomEventInput$lambda$9(this.f1569b);
                return isValidLogCustomEventInput$lambda$9;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.support.d.b(this.f1569b);
            default:
                return com.braze.support.j.a(this.f1569b);
        }
    }
}
