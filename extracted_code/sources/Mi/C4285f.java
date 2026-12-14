package mi;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.provider.AsyncPaymentWebViewClient;
import h1.AbstractC3533l;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: mi.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4285f implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f52022b;

    public /* synthetic */ C4285f(int i10, Object obj) {
        this.f52021a = i10;
        this.f52022b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Result result = (Result) obj;
        switch (this.f52021a) {
            case 0:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "View", this.f52022b);
                }
                break;
            case 1:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "GeolocationPermissionsCallback", this.f52022b);
                }
                break;
            case 2:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebResourceResponse", this.f52022b);
                }
                break;
            case 3:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "HttpAuthHandler", this.f52022b);
                }
                break;
            case 4:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "AndroidMessage", this.f52022b);
                }
                break;
            case 5:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "ClientCertRequest", this.f52022b);
                }
                break;
            case 6:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "PrivateKey", this.f52022b);
                }
                break;
            case 7:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "X509Certificate", this.f52022b);
                }
                break;
            case 8:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "SslErrorHandler", this.f52022b);
                }
                break;
            case 9:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "SslError", this.f52022b);
                }
                break;
            case 10:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebResourceRequest", this.f52022b);
                }
                break;
            case 11:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "SslCertificateDName", this.f52022b);
                }
                break;
            case 12:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "SslCertificate", this.f52022b);
                }
                break;
            case 13:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "Certificate", this.f52022b);
                }
                break;
            case 14:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebResourceError", this.f52022b);
                }
                break;
            case 15:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebResourceErrorCompat", this.f52022b);
                }
                break;
            case 16:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebViewPoint", this.f52022b);
                }
                break;
            case 17:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "ConsoleMessage", this.f52022b);
                }
                break;
            case 18:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "CookieManager", this.f52022b);
                }
                break;
            case 19:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, AsyncPaymentWebViewClient.LOG_TAG, this.f52022b);
                }
                break;
            case 20:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebSettings", this.f52022b);
                }
                break;
            case 21:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebViewClient", this.f52022b);
                }
                break;
            case 22:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "JavaScriptChannel", this.f52022b);
                }
                break;
            case 23:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "DownloadListener", this.f52022b);
                }
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebChromeClient", this.f52022b);
                }
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "FlutterAssetManager", this.f52022b);
                }
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "WebStorage", this.f52022b);
                }
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "FileChooserParams", this.f52022b);
                }
                break;
            default:
                if (Result.m72isFailureimpl(result.getValue())) {
                    AbstractC3533l.s(result, "PermissionRequest", this.f52022b);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
