package i1;

import android.os.ProfilingManager;
import android.os.SystemClock;
import android.view.SurfaceControl;
import android.window.OnBackInvokedDispatcher;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d1.C2836g;
import io.sentry.F1;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.SentryAndroid;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import mi.C4275a;
import mi.M0;
import mi.X0;
import mi.e1;

/* renamed from: i1.E, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3642E implements InterfaceC3644G, ICurrentDateProvider, F1, Sentry.OptionsConfiguration, ScopeCallback, Sh.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46577a;

    public /* synthetic */ C3642E(int i10) {
        this.f46577a = i10;
    }

    public static /* bridge */ /* synthetic */ ProfilingManager c(Object obj) {
        return (ProfilingManager) obj;
    }

    public static /* bridge */ /* synthetic */ SurfaceControl.Transaction d(Object obj) {
        return (SurfaceControl.Transaction) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher e(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    @Override // io.sentry.F1
    public void a(ITransaction iTransaction) {
        int i10 = ActivityLifecycleIntegration.f48086w;
        io.sentry.android.core.performance.h.c().f48620v = iTransaction.s();
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        SentryAndroid.lambda$init$0((SentryAndroidOptions) sentryOptions);
    }

    @Override // Sh.c
    public void k(Object obj) {
        switch (this.f46577a) {
            case 10:
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart'.", "");
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj2, (String) obj3, (String) list.get(2)));
                        break;
                    }
                }
            case 11:
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage'.", "");
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj4 = list2.get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj4, (String) obj5, (String) list2.get(2)));
                        break;
                    }
                }
            case 12:
                if (!(obj instanceof List)) {
                    Result.Companion companion7 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView'.", "");
                    int i10 = M0.f51952h;
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() <= 1) {
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i11 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion9 = Result.INSTANCE;
                        Object obj6 = list3.get(0);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj6, (String) obj7, (String) list3.get(2)));
                        int i12 = M0.f51952h;
                        break;
                    }
                }
            case 13:
                if (!(obj instanceof List)) {
                    Result.Companion companion10 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged'.", "");
                    int i13 = M0.f51952h;
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        Result.Companion companion11 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i14 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion12 = Result.INSTANCE;
                        Object obj8 = list4.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i15 = M0.f51952h;
                        break;
                    }
                }
            case 14:
                if (!(obj instanceof List)) {
                    Result.Companion companion13 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest'.", "");
                    int i16 = M0.f51952h;
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        Result.Companion companion14 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i17 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion15 = Result.INSTANCE;
                        Object obj10 = list5.get(0);
                        Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i18 = M0.f51952h;
                        break;
                    }
                }
            case 15:
                if (!(obj instanceof List)) {
                    Result.Companion companion16 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView'.", "");
                    int i19 = M0.f51952h;
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        Result.Companion companion17 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i20 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion18 = Result.INSTANCE;
                        Object obj12 = list6.get(0);
                        Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i21 = M0.f51952h;
                        break;
                    }
                }
            case 16:
                if (!(obj instanceof List)) {
                    Result.Companion companion19 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage'.", "");
                    int i22 = M0.f51952h;
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        Result.Companion companion20 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i23 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion21 = Result.INSTANCE;
                        Object obj14 = list7.get(0);
                        Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i24 = M0.f51952h;
                        break;
                    }
                }
            case 17:
                if (!(obj instanceof List)) {
                    Result.Companion companion22 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt'.", "");
                    int i25 = M0.f51952h;
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        Result.Companion companion23 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i26 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion24 = Result.INSTANCE;
                        Object obj16 = list8.get(0);
                        Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i27 = M0.f51952h;
                        break;
                    }
                }
            case 18:
                if (!(obj instanceof List)) {
                    Result.Companion companion25 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt'.", "");
                    int i28 = M0.f51952h;
                    break;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        Result.Companion companion26 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i29 = M0.f51952h;
                        break;
                    } else {
                        Result.Companion companion27 = Result.INSTANCE;
                        Object obj18 = list9.get(0);
                        Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i30 = M0.f51952h;
                        break;
                    }
                }
            case 19:
                if (!(obj instanceof List)) {
                    Result.Companion companion28 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged'.", "");
                    int i31 = e1.f52017d;
                    break;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        Result.Companion companion29 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i32 = e1.f52017d;
                        break;
                    } else {
                        Result.Companion companion30 = Result.INSTANCE;
                        Object obj20 = list10.get(0);
                        Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj20, (String) obj21, (String) list10.get(2)));
                        int i33 = e1.f52017d;
                        break;
                    }
                }
            case 20:
                if (!(obj instanceof List)) {
                    Result.Companion companion31 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError'.", "");
                    int i34 = X0.f51977c;
                    break;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        Result.Companion companion32 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i35 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion33 = Result.INSTANCE;
                        Object obj22 = list11.get(0);
                        Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj22, (String) obj23, (String) list11.get(2)));
                        int i36 = X0.f51977c;
                        break;
                    }
                }
            case 21:
                if (!(obj instanceof List)) {
                    Result.Companion companion34 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource'.", "");
                    int i37 = X0.f51977c;
                    break;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        Result.Companion companion35 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i38 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion36 = Result.INSTANCE;
                        Object obj24 = list12.get(0);
                        Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj24, (String) obj25, (String) list12.get(2)));
                        int i39 = X0.f51977c;
                        break;
                    }
                }
            case 22:
                if (!(obj instanceof List)) {
                    Result.Companion companion37 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest'.", "");
                    int i40 = X0.f51977c;
                    break;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        Result.Companion companion38 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i41 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion39 = Result.INSTANCE;
                        Object obj26 = list13.get(0);
                        Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj26, (String) obj27, (String) list13.get(2)));
                        int i42 = X0.f51977c;
                        break;
                    }
                }
            case 23:
                if (!(obj instanceof List)) {
                    Result.Companion companion40 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted'.", "");
                    int i43 = X0.f51977c;
                    break;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        Result.Companion companion41 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i44 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion42 = Result.INSTANCE;
                        Object obj28 = list14.get(0);
                        Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i45 = X0.f51977c;
                        break;
                    }
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion43 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest'.", "");
                    int i46 = X0.f51977c;
                    break;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        Result.Companion companion44 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i47 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion45 = Result.INSTANCE;
                        Object obj30 = list15.get(0);
                        Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        Intrinsics.b(obj31, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i48 = X0.f51977c;
                        break;
                    }
                }
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion46 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading'.", "");
                    int i49 = X0.f51977c;
                    break;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        Result.Companion companion47 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i50 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion48 = Result.INSTANCE;
                        Object obj32 = list16.get(0);
                        Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj32, (String) obj33, (String) list16.get(2)));
                        int i51 = X0.f51977c;
                        break;
                    }
                }
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion49 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible'.", "");
                    int i52 = X0.f51977c;
                    break;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        Result.Companion companion50 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i53 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion51 = Result.INSTANCE;
                        Object obj34 = list17.get(0);
                        Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj34, (String) obj35, (String) list17.get(2)));
                        int i54 = X0.f51977c;
                        break;
                    }
                }
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion52 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError'.", "");
                    int i55 = X0.f51977c;
                    break;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        Result.Companion companion53 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i56 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion54 = Result.INSTANCE;
                        Object obj36 = list18.get(0);
                        Intrinsics.b(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj36, (String) obj37, (String) list18.get(2)));
                        int i57 = X0.f51977c;
                        break;
                    }
                }
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                if (!(obj instanceof List)) {
                    Result.Companion companion55 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished'.", "");
                    int i58 = X0.f51977c;
                    break;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        Result.Companion companion56 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i59 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion57 = Result.INSTANCE;
                        Object obj38 = list19.get(0);
                        Intrinsics.b(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        Intrinsics.b(obj39, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj38, (String) obj39, (String) list19.get(2)));
                        int i60 = X0.f51977c;
                        break;
                    }
                }
            default:
                if (!(obj instanceof List)) {
                    Result.Companion companion58 = Result.INSTANCE;
                    AbstractC4307q.l("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest'.", "");
                    int i61 = X0.f51977c;
                    break;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        Result.Companion companion59 = Result.INSTANCE;
                        Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE));
                        int i62 = X0.f51977c;
                        break;
                    } else {
                        Result.Companion companion60 = Result.INSTANCE;
                        Object obj40 = list20.get(0);
                        Intrinsics.b(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        Intrinsics.b(obj41, "null cannot be cast to non-null type kotlin.String");
                        AbstractC4307q.m(new C4275a((String) obj40, (String) obj41, (String) list20.get(2)));
                        int i63 = X0.f51977c;
                        break;
                    }
                }
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope it) {
        switch (this.f46577a) {
            case 6:
                Intrinsics.d(it, "it");
                it.setReplayId(SentryId.EMPTY_ID);
                break;
            default:
                it.withPropagationContext(new io.sentry.android.replay.capture.i(3, it));
                break;
        }
    }

    @Override // i1.InterfaceC3644G
    public C3641D s(C2836g c2836g) {
        return new C3641D(c2836g, p.f46622a);
    }

    public /* synthetic */ C3642E(int i10, Function1 function1) {
        this.f46577a = i10;
    }
}
