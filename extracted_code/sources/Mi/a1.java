package mi;

import I2.C0484b;
import android.content.Context;
import android.net.http.SslError;
import android.webkit.WebStorage;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class a1 implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public FlutterPlugin$FlutterPluginBinding f51988a;

    /* renamed from: b, reason: collision with root package name */
    public Gl.C f51989b;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Gl.C c2 = this.f51989b;
        if (c2 != null) {
            c2.f5827e = activityPluginBinding.getActivity();
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f51988a = flutterPlugin$FlutterPluginBinding;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        Gl.C c2 = new Gl.C(fVar, context, new C4316v(context.getAssets(), flutterPlugin$FlutterPluginBinding.f47281f));
        this.f51989b = c2;
        ((C0484b) flutterPlugin$FlutterPluginBinding.f47280e).d("plugins.flutter.io/webview", new Qg.c((C4279c) c2.f5825c));
        Gl.C c4 = this.f51989b;
        c4.getClass();
        Lazy lazy = C4283e.f52015b;
        Sh.f fVar2 = (Sh.f) c4.f5824b;
        Vb.c.S(fVar2, (C4279c) c4.f5825c);
        za.f.u0(fVar2, new C4301n(c4));
        P4.y.G0(fVar2, new f1(c4));
        A2.k.Z(fVar2, new T0(c4));
        C4258A c4258a = new C4258A(c4);
        Sh.n e10 = c4.e();
        if (e10 == null) {
            e10 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", e10, null, 3).q(new B5.K(29, c4258a));
        final Y0 y02 = new Y0(c4);
        Sh.n e11 = c4.e();
        if (e11 == null) {
            e11 = new defpackage.g(9);
        }
        Sh.n nVar = e11;
        final int i10 = 2;
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", nVar, null, 3).q(new Sh.b() { // from class: mi.c0
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // Sh.b
            public final void d(Object obj, Rh.J j10) {
                List J10;
                List J11;
                List J12;
                switch (i10) {
                    case 0:
                        E0 e02 = (E0) y02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        int i11 = 0;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type android.net.http.SslError");
                        SslError sslError = (SslError) obj2;
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                        F0 f02 = (F0) obj3;
                        try {
                        } catch (Throwable th2) {
                            J10 = Zl.b.J(th2);
                        }
                        switch (f02.ordinal()) {
                            case 0:
                                i11 = 4;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 1:
                                i11 = 1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 2:
                                i11 = 2;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 3:
                                i11 = 5;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 4:
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 5:
                                i11 = 3;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                            case 6:
                                e02.f52009a.getClass();
                                throw new IllegalArgumentException(f02 + " doesn't represent a native value.");
                            default:
                                i11 = -1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i11)));
                                j10.k(J10);
                                return;
                        }
                    case 1:
                        U0 u02 = (U0) y02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj4 = ((List) obj).get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) u02.f52057a.f5825c).a(((Long) obj4).longValue(), WebStorage.getInstance());
                            J11 = kotlin.collections.o.h(null);
                        } catch (Throwable th3) {
                            J11 = Zl.b.J(th3);
                        }
                        j10.k(J11);
                        return;
                    default:
                        Y0 y03 = (Y0) y02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj5 = ((List) obj).get(0);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) y03.f52071a.f5825c).a(((Long) obj5).longValue(), new X0(y03));
                            J12 = kotlin.collections.o.h(null);
                        } catch (Throwable th4) {
                            J12 = Zl.b.J(th4);
                        }
                        j10.k(J12);
                        return;
                }
            }
        });
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", nVar, null, 3).q(new io.sentry.android.core.performance.d(17, y02));
        C4310s c4310s = new C4310s(c4);
        Sh.n e12 = c4.e();
        if (e12 == null) {
            e12 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", e12, null, 3).q(new B5.K(28, c4310s));
        za.f.v0(fVar2, new N0(c4));
        A2.k.Y(fVar2, new C4318w(c4));
        final U0 u02 = new U0(c4);
        Sh.n e13 = c4.e();
        if (e13 == null) {
            e13 = new defpackage.g(9);
        }
        Sh.n nVar2 = e13;
        final int i11 = 1;
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", nVar2, null, 3).q(new Sh.b() { // from class: mi.c0
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // Sh.b
            public final void d(Object obj, Rh.J j10) {
                List J10;
                List J11;
                List J12;
                switch (i11) {
                    case 0:
                        E0 e02 = (E0) u02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        int i112 = 0;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type android.net.http.SslError");
                        SslError sslError = (SslError) obj2;
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                        F0 f02 = (F0) obj3;
                        try {
                        } catch (Throwable th2) {
                            J10 = Zl.b.J(th2);
                        }
                        switch (f02.ordinal()) {
                            case 0:
                                i112 = 4;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 1:
                                i112 = 1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 2:
                                i112 = 2;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 3:
                                i112 = 5;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 4:
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 5:
                                i112 = 3;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 6:
                                e02.f52009a.getClass();
                                throw new IllegalArgumentException(f02 + " doesn't represent a native value.");
                            default:
                                i112 = -1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                        }
                    case 1:
                        U0 u022 = (U0) u02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj4 = ((List) obj).get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) u022.f52057a.f5825c).a(((Long) obj4).longValue(), WebStorage.getInstance());
                            J11 = kotlin.collections.o.h(null);
                        } catch (Throwable th3) {
                            J11 = Zl.b.J(th3);
                        }
                        j10.k(J11);
                        return;
                    default:
                        Y0 y03 = (Y0) u02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj5 = ((List) obj).get(0);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) y03.f52071a.f5825c).a(((Long) obj5).longValue(), new X0(y03));
                            J12 = kotlin.collections.o.h(null);
                        } catch (Throwable th4) {
                            J12 = Zl.b.J(th4);
                        }
                        j10.k(J12);
                        return;
                }
            }
        });
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", nVar2, null, 3).q(new io.sentry.android.core.performance.d(16, u02));
        C4262E c4262e = new C4262E();
        Sh.n e14 = c4.e();
        if (e14 == null) {
            e14 = new defpackage.g(9);
        }
        Sh.n nVar3 = e14;
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", nVar3, null, 3).q(new io.sentry.android.core.performance.d(10, c4262e));
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", nVar3, null, 3).q(new io.sentry.android.core.performance.d(11, c4262e));
        C4303o c4303o = new C4303o();
        Sh.n e15 = c4.e();
        if (e15 == null) {
            e15 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", e15, null, 3).q(new io.sentry.android.core.performance.d(8, c4303o));
        androidx.room.I.J1(fVar2, new G0(c4));
        C4320x c4320x = new C4320x();
        Sh.n e16 = c4.e();
        if (e16 == null) {
            e16 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", e16, null, 3).q(new io.sentry.android.core.performance.d(9, c4320x));
        P4.y.F0(fVar2, new C4322y(c4));
        C4259B c4259b = new C4259B();
        Sh.n e17 = c4.e();
        if (e17 == null) {
            e17 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", e17, null, 3).q(new io.sentry.android.core.performance.d(6, c4259b));
        androidx.room.I.I1(fVar2, new C4291i(c4));
        D0 d02 = new D0();
        Sh.n e18 = c4.e();
        if (e18 == null) {
            e18 = new defpackage.g(9);
        }
        Sh.n nVar4 = e18;
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", nVar4, null, 3).q(new io.sentry.android.core.performance.d(13, d02));
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", nVar4, null, 3).q(new io.sentry.android.core.performance.d(14, d02));
        final E0 e02 = new E0(c4);
        Sh.n e19 = c4.e();
        if (e19 == null) {
            e19 = new defpackage.g(9);
        }
        Sh.n nVar5 = e19;
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", nVar5, null, 3).q(new io.sentry.android.core.performance.d(12, e02));
        Em.X x10 = new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", nVar5, null, 3);
        final int i12 = 0;
        x10.q(new Sh.b() { // from class: mi.c0
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // Sh.b
            public final void d(Object obj, Rh.J j10) {
                List J10;
                List J11;
                List J12;
                switch (i12) {
                    case 0:
                        E0 e022 = (E0) e02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        List list = (List) obj;
                        int i112 = 0;
                        Object obj2 = list.get(0);
                        Intrinsics.b(obj2, "null cannot be cast to non-null type android.net.http.SslError");
                        SslError sslError = (SslError) obj2;
                        Object obj3 = list.get(1);
                        Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.SslErrorType");
                        F0 f02 = (F0) obj3;
                        try {
                        } catch (Throwable th2) {
                            J10 = Zl.b.J(th2);
                        }
                        switch (f02.ordinal()) {
                            case 0:
                                i112 = 4;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 1:
                                i112 = 1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 2:
                                i112 = 2;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 3:
                                i112 = 5;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 4:
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 5:
                                i112 = 3;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                            case 6:
                                e022.f52009a.getClass();
                                throw new IllegalArgumentException(f02 + " doesn't represent a native value.");
                            default:
                                i112 = -1;
                                J10 = kotlin.collections.o.h(Boolean.valueOf(sslError.hasError(i112)));
                                j10.k(J10);
                                return;
                        }
                    case 1:
                        U0 u022 = (U0) e02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj4 = ((List) obj).get(0);
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) u022.f52057a.f5825c).a(((Long) obj4).longValue(), WebStorage.getInstance());
                            J11 = kotlin.collections.o.h(null);
                        } catch (Throwable th3) {
                            J11 = Zl.b.J(th3);
                        }
                        j10.k(J11);
                        return;
                    default:
                        Y0 y03 = (Y0) e02;
                        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                        Object obj5 = ((List) obj).get(0);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                        try {
                            ((C4279c) y03.f52071a.f5825c).a(((Long) obj5).longValue(), new X0(y03));
                            J12 = kotlin.collections.o.h(null);
                        } catch (Throwable th4) {
                            J12 = Zl.b.J(th4);
                        }
                        j10.k(J12);
                        return;
                }
            }
        });
        Vb.c.T(fVar2, new B0(c4));
        Rd.A0.S(fVar2, new C0(c4));
        C4289h c4289h = new C4289h();
        Sh.n e20 = c4.e();
        if (e20 == null) {
            e20 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", e20, null, 3).q(new io.sentry.android.core.performance.d(7, c4289h));
        S0 s02 = new S0();
        Sh.n e21 = c4.e();
        if (e21 == null) {
            e21 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", e21, null, 3).q(new io.sentry.android.core.performance.d(15, s02));
        Z0 z02 = new Z0();
        Sh.n e22 = c4.e();
        if (e22 == null) {
            e22 = new defpackage.g(9);
        }
        new Em.X(fVar2, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", e22, null, 3).q(new io.sentry.android.core.performance.d(18, z02));
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f51989b.f5827e = this.f51988a.f47276a;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f51989b.f5827e = this.f51988a.f47276a;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Gl.C c2 = this.f51989b;
        if (c2 != null) {
            Lazy lazy = C4283e.f52015b;
            Sh.f fVar = (Sh.f) c2.f5824b;
            Vb.c.S(fVar, null);
            za.f.u0(fVar, null);
            P4.y.G0(fVar, null);
            A2.k.Z(fVar, null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", new defpackage.g(9), null, 3).q(null);
            defpackage.g gVar = new defpackage.g(9);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", gVar, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", gVar, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", new defpackage.g(9), null, 3).q(null);
            za.f.v0(fVar, null);
            A2.k.Y(fVar, null);
            defpackage.g gVar2 = new defpackage.g(9);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", gVar2, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", gVar2, null, 3).q(null);
            defpackage.g gVar3 = new defpackage.g(9);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", gVar3, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", gVar3, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", new defpackage.g(9), null, 3).q(null);
            androidx.room.I.J1(fVar, null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", new defpackage.g(9), null, 3).q(null);
            P4.y.F0(fVar, null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", new defpackage.g(9), null, 3).q(null);
            androidx.room.I.I1(fVar, null);
            defpackage.g gVar4 = new defpackage.g(9);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", gVar4, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", gVar4, null, 3).q(null);
            defpackage.g gVar5 = new defpackage.g(9);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", gVar5, null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", gVar5, null, 3).q(null);
            Vb.c.T(fVar, null);
            Rd.A0.S(fVar, null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", new defpackage.g(9), null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", new defpackage.g(9), null, 3).q(null);
            new Em.X(fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", new defpackage.g(9), null, 3).q(null);
            C4279c c4279c = (C4279c) this.f51989b.f5825c;
            c4279c.f52000g.removeCallbacks(c4279c.f52001h);
            c4279c.f52003j = true;
            this.f51989b = null;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f51989b.f5827e = activityPluginBinding.getActivity();
    }
}
