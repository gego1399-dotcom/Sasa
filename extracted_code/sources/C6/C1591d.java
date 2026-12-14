package c6;

import com.braze.support.BrazeImageUtils;
import com.braze.support.IntentUtils;
import com.braze.support.JsonUtils;
import com.braze.support.PermissionUtils;
import com.braze.support.ReflectionUtils;
import com.braze.support.ValidationUtils;
import com.braze.support.WebContentUtils;
import com.braze.support.n;
import com.braze.support.o;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.Random;
import kotlin.jvm.functions.Function0;

/* renamed from: c6.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1591d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23577a;

    public /* synthetic */ C1591d(int i10) {
        this.f23577a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String localBitmap$lambda$16;
        Random random_delegate$lambda$0;
        String prettyPrintedString$lambda$6;
        String parseJsonObjectIntoBundle$lambda$10;
        String colorIntegerOrNull$lambda$8;
        String wouldPushPermissionPromptDisplay$lambda$5;
        String requestPushPermissionPrompt$lambda$3;
        String wouldPushPermissionPromptDisplay$lambda$6;
        String wouldPushPermissionPromptDisplay$lambda$8;
        String wouldPushPermissionPromptDisplay$lambda$10;
        String requestPushPermissionPrompt$lambda$1;
        String requestPushPermissionPrompt$lambda$2;
        String requestPushPermissionPrompt$lambda$4;
        String invokeMethodQuietly$lambda$5;
        String declaredMethodQuietly$lambda$4;
        String constructObjectQuietly$lambda$6;
        String isValidPushStoryClickInput$lambda$11;
        String isValidPushStoryClickInput$lambda$10;
        String isValidLogPurchaseInput$lambda$5;
        String isValidLogPurchaseInput$lambda$3;
        String isValidLogPurchaseInput$lambda$1;
        String localHtmlUrlFromRemoteUrl$lambda$0;
        String localHtmlUrlFromRemoteUrl$lambda$4;
        String unpackZipIntoDirectory$lambda$6;
        switch (this.f23577a) {
            case 0:
                localBitmap$lambda$16 = BrazeImageUtils.getLocalBitmap$lambda$16();
                return localBitmap$lambda$16;
            case 1:
                random_delegate$lambda$0 = IntentUtils.random_delegate$lambda$0();
                return random_delegate$lambda$0;
            case 2:
                prettyPrintedString$lambda$6 = JsonUtils.getPrettyPrintedString$lambda$6();
                return prettyPrintedString$lambda$6;
            case 3:
                parseJsonObjectIntoBundle$lambda$10 = JsonUtils.parseJsonObjectIntoBundle$lambda$10();
                return parseJsonObjectIntoBundle$lambda$10;
            case 4:
                colorIntegerOrNull$lambda$8 = JsonUtils.getColorIntegerOrNull$lambda$8();
                return colorIntegerOrNull$lambda$8;
            case 5:
                wouldPushPermissionPromptDisplay$lambda$5 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$5();
                return wouldPushPermissionPromptDisplay$lambda$5;
            case 6:
                requestPushPermissionPrompt$lambda$3 = PermissionUtils.requestPushPermissionPrompt$lambda$3();
                return requestPushPermissionPrompt$lambda$3;
            case 7:
                wouldPushPermissionPromptDisplay$lambda$6 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$6();
                return wouldPushPermissionPromptDisplay$lambda$6;
            case 8:
                wouldPushPermissionPromptDisplay$lambda$8 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$8();
                return wouldPushPermissionPromptDisplay$lambda$8;
            case 9:
                wouldPushPermissionPromptDisplay$lambda$10 = PermissionUtils.wouldPushPermissionPromptDisplay$lambda$10();
                return wouldPushPermissionPromptDisplay$lambda$10;
            case 10:
                requestPushPermissionPrompt$lambda$1 = PermissionUtils.requestPushPermissionPrompt$lambda$1();
                return requestPushPermissionPrompt$lambda$1;
            case 11:
                requestPushPermissionPrompt$lambda$2 = PermissionUtils.requestPushPermissionPrompt$lambda$2();
                return requestPushPermissionPrompt$lambda$2;
            case 12:
                requestPushPermissionPrompt$lambda$4 = PermissionUtils.requestPushPermissionPrompt$lambda$4();
                return requestPushPermissionPrompt$lambda$4;
            case 13:
                invokeMethodQuietly$lambda$5 = ReflectionUtils.invokeMethodQuietly$lambda$5();
                return invokeMethodQuietly$lambda$5;
            case 14:
                declaredMethodQuietly$lambda$4 = ReflectionUtils.getDeclaredMethodQuietly$lambda$4();
                return declaredMethodQuietly$lambda$4;
            case 15:
                constructObjectQuietly$lambda$6 = ReflectionUtils.constructObjectQuietly$lambda$6();
                return constructObjectQuietly$lambda$6;
            case 16:
                isValidPushStoryClickInput$lambda$11 = ValidationUtils.isValidPushStoryClickInput$lambda$11();
                return isValidPushStoryClickInput$lambda$11;
            case 17:
                isValidPushStoryClickInput$lambda$10 = ValidationUtils.isValidPushStoryClickInput$lambda$10();
                return isValidPushStoryClickInput$lambda$10;
            case 18:
                isValidLogPurchaseInput$lambda$5 = ValidationUtils.isValidLogPurchaseInput$lambda$5();
                return isValidLogPurchaseInput$lambda$5;
            case 19:
                isValidLogPurchaseInput$lambda$3 = ValidationUtils.isValidLogPurchaseInput$lambda$3();
                return isValidLogPurchaseInput$lambda$3;
            case 20:
                isValidLogPurchaseInput$lambda$1 = ValidationUtils.isValidLogPurchaseInput$lambda$1();
                return isValidLogPurchaseInput$lambda$1;
            case 21:
                localHtmlUrlFromRemoteUrl$lambda$0 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$0();
                return localHtmlUrlFromRemoteUrl$lambda$0;
            case 22:
                localHtmlUrlFromRemoteUrl$lambda$4 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$4();
                return localHtmlUrlFromRemoteUrl$lambda$4;
            case 23:
                unpackZipIntoDirectory$lambda$6 = WebContentUtils.unpackZipIntoDirectory$lambda$6();
                return unpackZipIntoDirectory$lambda$6;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return com.braze.support.c.a();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.support.d.d();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.support.d.b();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.support.d.a();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return n.a();
            default:
                return o.b();
        }
    }
}
