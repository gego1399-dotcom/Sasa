package mi;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import wl.C5161l0;

/* renamed from: mi.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4287g extends defpackage.g {

    /* renamed from: b, reason: collision with root package name */
    public final Gl.C f52025b;

    public C4287g(Gl.C c2) {
        super(9);
        this.f52025b = c2;
    }

    public static final void b(String str, Object obj, Throwable th2) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th2);
    }

    @Override // defpackage.g, Sh.t
    public final Object readValueOfType(byte b7, ByteBuffer byteBuffer) {
        if (b7 != Byte.MIN_VALUE) {
            return super.readValueOfType(b7, byteBuffer);
        }
        Object readValue = readValue(byteBuffer);
        Intrinsics.b(readValue, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) readValue).longValue();
        Object e10 = ((C4279c) this.f52025b.f5825c).e(longValue);
        if (e10 == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + longValue);
        }
        return e10;
    }

    @Override // defpackage.g, Sh.t
    public final void writeValue(ByteArrayOutputStream stream, Object obj) {
        Gl.C c2 = this.f52025b;
        Sh.f fVar = (Sh.f) c2.f5824b;
        C4279c c4279c = (C4279c) c2.f5825c;
        Intrinsics.d(stream, "stream");
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof EnumC4312t) || (obj instanceof EnumC4293j) || (obj instanceof EnumC4261D) || (obj instanceof F0) || (obj instanceof EnumC4260C) || (obj instanceof g1) || obj == null) {
            super.writeValue(stream, obj);
            return;
        }
        int i10 = 10;
        if (obj instanceof WebResourceRequest) {
            new Q0(c2).a((WebResourceRequest) obj, new C4285f(i10, obj));
        } else if (obj instanceof WebResourceResponse) {
            new R0(c2).a((WebResourceResponse) obj, new C4285f(2, obj));
        } else {
            int i11 = 14;
            if (obj instanceof WebResourceError) {
                new P0(c2).a((WebResourceError) obj, new C4285f(i11, obj));
            } else {
                int i12 = 15;
                if (obj instanceof C4.p) {
                    new O0(c2).a((C4.p) obj, new C4285f(i12, obj));
                } else if (obj instanceof b1) {
                    new c1(c2).a((b1) obj, new C4285f(16, obj));
                } else {
                    int i13 = 17;
                    if (obj instanceof ConsoleMessage) {
                        new C4297l(c2).a((ConsoleMessage) obj, new C4285f(i13, obj));
                    } else {
                        int i14 = 9;
                        int i15 = 18;
                        Object obj2 = null;
                        if (obj instanceof CookieManager) {
                            CookieManager cookieManager = (CookieManager) obj;
                            C4285f c4285f = new C4285f(i15, obj);
                            if (c4279c.d(cookieManager)) {
                                Result.Companion companion = Result.INSTANCE;
                                c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                            } else {
                                new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", c2.e(), obj2, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(cookieManager))), new io.sentry.android.replay.capture.i(i14, c4285f));
                            }
                        } else {
                            int i16 = 28;
                            int i17 = 19;
                            if (obj instanceof WebView) {
                                WebView webView = (WebView) obj;
                                C4285f c4285f2 = new C4285f(i17, obj);
                                if (c4279c.d(webView)) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    c4285f2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                } else {
                                    new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", c2.e(), obj2, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(webView))), new io.sentry.android.replay.capture.i(i16, c4285f2));
                                }
                            } else {
                                int i18 = 26;
                                int i19 = 20;
                                if (obj instanceof WebSettings) {
                                    WebSettings webSettings = (WebSettings) obj;
                                    C4285f c4285f3 = new C4285f(i19, obj);
                                    if (c4279c.d(webSettings)) {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        c4285f3.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                    } else {
                                        new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", c2.e(), obj2, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(webSettings))), new io.sentry.android.replay.capture.i(i18, c4285f3));
                                    }
                                } else if (obj instanceof C4324z) {
                                    C4285f c4285f4 = new C4285f(22, obj);
                                    if (c4279c.d((C4324z) obj)) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        c4285f4.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                    } else {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        c4285f4.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("new-instance-error", "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.", "")))));
                                    }
                                } else {
                                    int i20 = 21;
                                    if (obj instanceof WebViewClient) {
                                        WebViewClient webViewClient = (WebViewClient) obj;
                                        C4285f c4285f5 = new C4285f(i20, obj);
                                        if (c4279c.d(webViewClient)) {
                                            Result.Companion companion6 = Result.INSTANCE;
                                            c4285f5.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                        } else {
                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", c2.e(), null, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(webViewClient))), new io.sentry.android.replay.capture.i(29, c4285f5));
                                        }
                                    } else {
                                        Object obj3 = null;
                                        if (obj instanceof DownloadListener) {
                                            C4285f c4285f6 = new C4285f(23, obj);
                                            if (c4279c.d((DownloadListener) obj)) {
                                                Result.Companion companion7 = Result.INSTANCE;
                                                c4285f6.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                            } else {
                                                Result.Companion companion8 = Result.INSTANCE;
                                                c4285f6.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("new-instance-error", "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.", "")))));
                                            }
                                        } else if (obj instanceof M0) {
                                            C4285f c4285f7 = new C4285f(24, obj);
                                            if (c4279c.d((M0) obj)) {
                                                Result.Companion companion9 = Result.INSTANCE;
                                                c4285f7.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                            } else {
                                                Result.Companion companion10 = Result.INSTANCE;
                                                c4285f7.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C4275a("new-instance-error", "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method.", "")))));
                                            }
                                        } else {
                                            int i21 = 12;
                                            if (obj instanceof C4316v) {
                                                C4316v c4316v = (C4316v) obj;
                                                C4285f c4285f8 = new C4285f(25, obj);
                                                if (c4279c.d(c4316v)) {
                                                    Result.Companion companion11 = Result.INSTANCE;
                                                    c4285f8.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                } else {
                                                    new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(c4316v))), new io.sentry.android.replay.capture.i(i21, c4285f8));
                                                }
                                            } else {
                                                int i22 = 27;
                                                if (obj instanceof WebStorage) {
                                                    WebStorage webStorage = (WebStorage) obj;
                                                    C4285f c4285f9 = new C4285f(i18, obj);
                                                    if (c4279c.d(webStorage)) {
                                                        Result.Companion companion12 = Result.INSTANCE;
                                                        c4285f9.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                    } else {
                                                        new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(webStorage))), new io.sentry.android.replay.capture.i(i22, c4285f9));
                                                    }
                                                } else if (obj instanceof WebChromeClient.FileChooserParams) {
                                                    new C4314u(c2).a((WebChromeClient.FileChooserParams) obj, new C4285f(i22, obj));
                                                } else if (obj instanceof PermissionRequest) {
                                                    PermissionRequest permissionRequest = (PermissionRequest) obj;
                                                    C4285f c4285f10 = new C4285f(i16, obj);
                                                    if (c4279c.d(permissionRequest)) {
                                                        Result.Companion companion13 = Result.INSTANCE;
                                                        c4285f10.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                    } else {
                                                        long b7 = c4279c.b(permissionRequest);
                                                        new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", c2.e(), obj3, 3).p(CollectionsKt.listOf(Long.valueOf(b7), Arrays.asList(permissionRequest.getResources())), new io.sentry.android.replay.capture.i(i12, c4285f10));
                                                    }
                                                } else {
                                                    int i23 = 1;
                                                    if (obj instanceof WebChromeClient.CustomViewCallback) {
                                                        WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
                                                        C5161l0 c5161l0 = new C5161l0(i23, obj);
                                                        if (c4279c.d(customViewCallback)) {
                                                            Result.Companion companion14 = Result.INSTANCE;
                                                            c5161l0.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                        } else {
                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(customViewCallback))), new io.sentry.android.replay.capture.i(i10, c5161l0));
                                                        }
                                                    } else if (obj instanceof View) {
                                                        View view = (View) obj;
                                                        C4285f c4285f11 = new C4285f(0, obj);
                                                        if (c4279c.d(view)) {
                                                            Result.Companion companion15 = Result.INSTANCE;
                                                            c4285f11.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                        } else {
                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(view))), new io.sentry.android.replay.capture.i(i20, c4285f11));
                                                        }
                                                    } else {
                                                        int i24 = 13;
                                                        if (obj instanceof GeolocationPermissions.Callback) {
                                                            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
                                                            C4285f c4285f12 = new C4285f(i23, obj);
                                                            if (c4279c.d(callback)) {
                                                                Result.Companion companion16 = Result.INSTANCE;
                                                                c4285f12.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                            } else {
                                                                new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(callback))), new io.sentry.android.replay.capture.i(i24, c4285f12));
                                                            }
                                                        } else if (obj instanceof HttpAuthHandler) {
                                                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
                                                            C4285f c4285f13 = new C4285f(3, obj);
                                                            if (c4279c.d(httpAuthHandler)) {
                                                                Result.Companion companion17 = Result.INSTANCE;
                                                                c4285f13.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                            } else {
                                                                new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(httpAuthHandler))), new io.sentry.android.replay.capture.i(14, c4285f13));
                                                            }
                                                        } else {
                                                            int i25 = 5;
                                                            if (obj instanceof Message) {
                                                                Message message = (Message) obj;
                                                                C4285f c4285f14 = new C4285f(4, obj);
                                                                if (c4279c.d(message)) {
                                                                    Result.Companion companion18 = Result.INSTANCE;
                                                                    c4285f14.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                } else {
                                                                    new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(message))), new io.sentry.android.replay.capture.i(i25, c4285f14));
                                                                }
                                                            } else {
                                                                int i26 = 7;
                                                                if (obj instanceof ClientCertRequest) {
                                                                    ClientCertRequest clientCertRequest = (ClientCertRequest) obj;
                                                                    C4285f c4285f15 = new C4285f(i25, obj);
                                                                    if (c4279c.d(clientCertRequest)) {
                                                                        Result.Companion companion19 = Result.INSTANCE;
                                                                        c4285f15.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                    } else {
                                                                        new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(clientCertRequest))), new io.sentry.android.replay.capture.i(i26, c4285f15));
                                                                    }
                                                                } else {
                                                                    int i27 = 6;
                                                                    if (obj instanceof PrivateKey) {
                                                                        new X(c2).a((PrivateKey) obj, new C4285f(i27, obj));
                                                                    } else if (obj instanceof X509Certificate) {
                                                                        new C4325z0(c2).a((X509Certificate) obj, new C4285f(i26, obj));
                                                                    } else if (obj instanceof SslErrorHandler) {
                                                                        SslErrorHandler sslErrorHandler = (SslErrorHandler) obj;
                                                                        C4285f c4285f16 = new C4285f(8, obj);
                                                                        if (c4279c.d(sslErrorHandler)) {
                                                                            Result.Companion companion20 = Result.INSTANCE;
                                                                            c4285f16.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                        } else {
                                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(sslErrorHandler))), new io.sentry.android.replay.capture.i(20, c4285f16));
                                                                        }
                                                                    } else if (obj instanceof SslError) {
                                                                        SslError sslError = (SslError) obj;
                                                                        C4285f c4285f17 = new C4285f(9, obj);
                                                                        if (c4279c.d(sslError)) {
                                                                            Result.Companion companion21 = Result.INSTANCE;
                                                                            c4285f17.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                        } else {
                                                                            String str = "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance";
                                                                            new Em.X(fVar, str, c2.e(), obj3, 3).p(CollectionsKt.listOf(Long.valueOf(c4279c.b(sslError)), sslError.getCertificate(), sslError.getUrl()), new io.sentry.android.replay.capture.i(i17, c4285f17));
                                                                        }
                                                                    } else if (obj instanceof SslCertificate.DName) {
                                                                        SslCertificate.DName dName = (SslCertificate.DName) obj;
                                                                        C4285f c4285f18 = new C4285f(11, obj);
                                                                        if (c4279c.d(dName)) {
                                                                            Result.Companion companion22 = Result.INSTANCE;
                                                                            c4285f18.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                        } else {
                                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(dName))), new io.sentry.android.replay.capture.i(18, c4285f18));
                                                                        }
                                                                    } else if (obj instanceof SslCertificate) {
                                                                        SslCertificate sslCertificate = (SslCertificate) obj;
                                                                        C4285f c4285f19 = new C4285f(i21, obj);
                                                                        if (c4279c.d(sslCertificate)) {
                                                                            Result.Companion companion23 = Result.INSTANCE;
                                                                            c4285f19.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                        } else {
                                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(sslCertificate))), new io.sentry.android.replay.capture.i(17, c4285f19));
                                                                        }
                                                                    } else if (obj instanceof Certificate) {
                                                                        Certificate certificate = (Certificate) obj;
                                                                        C4285f c4285f20 = new C4285f(i24, obj);
                                                                        if (c4279c.d(certificate)) {
                                                                            Result.Companion companion24 = Result.INSTANCE;
                                                                            c4285f20.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                                                        } else {
                                                                            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", c2.e(), obj3, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(certificate))), new io.sentry.android.replay.capture.i(i27, c4285f20));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (c4279c.d(obj)) {
            stream.write(128);
            c4279c.f();
            Long l10 = (Long) c4279c.f51995b.get(new C4277b(obj));
            if (l10 != null) {
                c4279c.f51997d.put(l10, obj);
            }
            writeValue(stream, l10);
            return;
        }
        throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
    }
}
