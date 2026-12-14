package b6;

import com.braze.storage.t;
import com.braze.storage.v1;
import com.braze.storage.y1;
import com.braze.storage.z0;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeImageUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.ReflectionUtils;
import com.braze.support.ValidationUtils;
import com.braze.support.WebContentUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22875a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22876b;

    public /* synthetic */ m(String str, int i10) {
        this.f22875a = i10;
        this.f22876b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String downloadFileToPath$lambda$7;
        String downloadFileToPath$lambda$14;
        String remoteBitmap$lambda$17;
        String w$lambda$5;
        String e$lambda$6;
        String parseDate$lambda$2;
        String declaredMethodQuietly$lambda$3;
        String isValidLogPurchaseInput$lambda$2;
        String isValidLogPurchaseInput$lambda$4;
        String localHtmlUrlFromRemoteUrl$lambda$5;
        String localHtmlUrlFromRemoteUrl$lambda$2;
        String replacePrefetchedUrlsWithLocalAssets$lambda$12;
        switch (this.f22875a) {
            case 0:
                return com.braze.storage.p.h(this.f22876b);
            case 1:
                return com.braze.storage.p.k(this.f22876b);
            case 2:
                return com.braze.storage.p.l(this.f22876b);
            case 3:
                return com.braze.storage.p.m(this.f22876b);
            case 4:
                return com.braze.storage.p.c(this.f22876b);
            case 5:
                return com.braze.storage.p.j(this.f22876b);
            case 6:
                return com.braze.storage.p.o(this.f22876b);
            case 7:
                return com.braze.storage.p.p(this.f22876b);
            case 8:
                return com.braze.storage.p.n(this.f22876b);
            case 9:
                return t.a(this.f22876b);
            case 10:
                return v1.b(this.f22876b);
            case 11:
                return y1.a(this.f22876b);
            case 12:
                return y1.b(this.f22876b);
            case 13:
                return y1.c(this.f22876b);
            case 14:
                return z0.a(this.f22876b);
            case 15:
                downloadFileToPath$lambda$7 = BrazeFileUtils.downloadFileToPath$lambda$7(this.f22876b);
                return downloadFileToPath$lambda$7;
            case 16:
                downloadFileToPath$lambda$14 = BrazeFileUtils.downloadFileToPath$lambda$14(this.f22876b);
                return downloadFileToPath$lambda$14;
            case 17:
                remoteBitmap$lambda$17 = BrazeImageUtils.getRemoteBitmap$lambda$17(this.f22876b);
                return remoteBitmap$lambda$17;
            case 18:
                w$lambda$5 = BrazeLogger.w$lambda$5(this.f22876b);
                return w$lambda$5;
            case 19:
                e$lambda$6 = BrazeLogger.e$lambda$6(this.f22876b);
                return e$lambda$6;
            case 20:
                parseDate$lambda$2 = DateTimeUtils.parseDate$lambda$2(this.f22876b);
                return parseDate$lambda$2;
            case 21:
                declaredMethodQuietly$lambda$3 = ReflectionUtils.getDeclaredMethodQuietly$lambda$3(this.f22876b);
                return declaredMethodQuietly$lambda$3;
            case 22:
                isValidLogPurchaseInput$lambda$2 = ValidationUtils.isValidLogPurchaseInput$lambda$2(this.f22876b);
                return isValidLogPurchaseInput$lambda$2;
            case 23:
                isValidLogPurchaseInput$lambda$4 = ValidationUtils.isValidLogPurchaseInput$lambda$4(this.f22876b);
                return isValidLogPurchaseInput$lambda$4;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                localHtmlUrlFromRemoteUrl$lambda$5 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$5(this.f22876b);
                return localHtmlUrlFromRemoteUrl$lambda$5;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                localHtmlUrlFromRemoteUrl$lambda$2 = WebContentUtils.getLocalHtmlUrlFromRemoteUrl$lambda$2(this.f22876b);
                return localHtmlUrlFromRemoteUrl$lambda$2;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                replacePrefetchedUrlsWithLocalAssets$lambda$12 = WebContentUtils.replacePrefetchedUrlsWithLocalAssets$lambda$12(this.f22876b);
                return replacePrefetchedUrlsWithLocalAssets$lambda$12;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.support.c.a(this.f22876b);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.support.d.a(this.f22876b);
            default:
                return com.braze.support.p.b(this.f22876b);
        }
    }
}
