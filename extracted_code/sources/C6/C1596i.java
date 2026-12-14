package c6;

import com.braze.support.r;
import com.braze.ui.BrazeWebViewActivity$createWebViewClient$1;
import com.braze.ui.BrazeWebViewClient;
import com.braze.ui.JavascriptInterfaceBase;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.deliveryhero.perseus.Perseus;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: c6.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1596i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23585b;

    public /* synthetic */ C1596i(String str, int i10) {
        this.f23584a = i10;
        this.f23585b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean updateAsync$lambda$0$5;
        boolean updateAsync$lambda$0$0;
        boolean updateAsync$lambda$0$11;
        boolean updateAsync$lambda$0$1;
        boolean updateAsync$lambda$0$2;
        boolean updateAsync$lambda$0$3;
        boolean updateAsync$lambda$0$4;
        String handleUrlOverride$lambda$0;
        String handleUrlOverride$lambda$7$lambda$6;
        String parseProperties$lambda$2;
        String logPurchaseWithJSON$lambda$0;
        String logPurchaseWithJSON$lambda$1;
        String emailNotificationSubscriptionType$lambda$12;
        String dateOfBirth$lambda$7;
        String customLocationAttribute$lambda$25;
        String customLocationAttribute$lambda$26;
        String incrementCustomUserAttribute$lambda$23;
        String gender$lambda$3;
        switch (this.f23584a) {
            case 0:
                return r.a(this.f23585b);
            case 1:
                updateAsync$lambda$0$5 = Perseus.updateAsync$lambda$0$5(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$5);
            case 2:
                updateAsync$lambda$0$0 = Perseus.updateAsync$lambda$0$0(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$0);
            case 3:
                updateAsync$lambda$0$11 = Perseus.updateAsync$lambda$0$11(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$11);
            case 4:
                updateAsync$lambda$0$1 = Perseus.updateAsync$lambda$0$1(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$1);
            case 5:
                updateAsync$lambda$0$2 = Perseus.updateAsync$lambda$0$2(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$2);
            case 6:
                updateAsync$lambda$0$3 = Perseus.updateAsync$lambda$0$3(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$3);
            case 7:
                updateAsync$lambda$0$4 = Perseus.updateAsync$lambda$0$4(this.f23585b);
                return Boolean.valueOf(updateAsync$lambda$0$4);
            case 8:
                return com.braze.triggers.managers.a.a(this.f23585b);
            case 9:
                return com.braze.triggers.managers.b.c(this.f23585b);
            case 10:
                return com.braze.triggers.managers.b.f(this.f23585b);
            case 11:
                return com.braze.triggers.managers.b.d(this.f23585b);
            case 12:
                return com.braze.triggers.managers.b.e(this.f23585b);
            case 13:
                return com.braze.triggers.managers.b.b(this.f23585b);
            case 14:
                return com.braze.triggers.managers.b.a(this.f23585b);
            case 15:
                return com.braze.triggers.managers.h.a(this.f23585b);
            case 16:
                return com.braze.triggers.managers.h.b(this.f23585b);
            case 17:
                return com.braze.triggers.utils.c.c(this.f23585b);
            case 18:
                return com.braze.triggers.utils.c.b(this.f23585b);
            case 19:
                handleUrlOverride$lambda$0 = BrazeWebViewActivity$createWebViewClient$1.handleUrlOverride$lambda$0(this.f23585b);
                return handleUrlOverride$lambda$0;
            case 20:
                handleUrlOverride$lambda$7$lambda$6 = BrazeWebViewClient.handleUrlOverride$lambda$7$lambda$6(this.f23585b);
                return handleUrlOverride$lambda$7$lambda$6;
            case 21:
                parseProperties$lambda$2 = JavascriptInterfaceBase.parseProperties$lambda$2(this.f23585b);
                return parseProperties$lambda$2;
            case 22:
                logPurchaseWithJSON$lambda$0 = JavascriptInterfaceBase.logPurchaseWithJSON$lambda$0(this.f23585b);
                return logPurchaseWithJSON$lambda$0;
            case 23:
                logPurchaseWithJSON$lambda$1 = JavascriptInterfaceBase.logPurchaseWithJSON$lambda$1(this.f23585b);
                return logPurchaseWithJSON$lambda$1;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                emailNotificationSubscriptionType$lambda$12 = UserJavascriptInterfaceBase.setEmailNotificationSubscriptionType$lambda$12(this.f23585b);
                return emailNotificationSubscriptionType$lambda$12;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                dateOfBirth$lambda$7 = UserJavascriptInterfaceBase.setDateOfBirth$lambda$7(this.f23585b);
                return dateOfBirth$lambda$7;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                customLocationAttribute$lambda$25 = UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$25(this.f23585b);
                return customLocationAttribute$lambda$25;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                customLocationAttribute$lambda$26 = UserJavascriptInterfaceBase.setCustomLocationAttribute$lambda$26(this.f23585b);
                return customLocationAttribute$lambda$26;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                incrementCustomUserAttribute$lambda$23 = UserJavascriptInterfaceBase.incrementCustomUserAttribute$lambda$23(this.f23585b);
                return incrementCustomUserAttribute$lambda$23;
            default:
                gender$lambda$3 = UserJavascriptInterfaceBase.setGender$lambda$3(this.f23585b);
                return gender$lambda$3;
        }
    }
}
