package P;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.ui.inappmessage.factories.DefaultInAppMessageFullViewFactory;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.common.util.concurrent.ListenableFuture;
import di.C2997b;
import h1.InterfaceC3529h;
import i1.C3642E;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mi.AbstractC4307q;
import mi.C4279c;
import mi.K0;
import mi.X0;
import mi.Y0;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONObject;
import q1.InterfaceC4633e;
import r0.AbstractC4681f;
import r0.C4677b;

/* renamed from: P.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0674s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11944b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11945c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11948f;

    public /* synthetic */ RunnableC0674s(C2997b c2997b, Boolean bool, di.i iVar, UserRecoverableAuthException userRecoverableAuthException, String str) {
        this.f11943a = 4;
        this.f11945c = c2997b;
        this.f11946d = bool;
        this.f11947e = iVar;
        this.f11948f = userRecoverableAuthException;
        this.f11944b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4677b C9;
        int i10 = this.f11943a;
        Intent intent = null;
        int i11 = 1;
        Object obj = this.f11948f;
        Object obj2 = this.f11947e;
        Object obj3 = this.f11944b;
        Object obj4 = this.f11946d;
        Object obj5 = this.f11945c;
        switch (i10) {
            case 0:
                d1.M m = (d1.M) obj5;
                q1.t tVar = (q1.t) obj4;
                String str = (String) obj3;
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) obj2;
                InterfaceC3529h interfaceC3529h = (InterfaceC3529h) obj;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    AbstractC4681f k10 = r0.n.k();
                    C4677b c4677b = k10 instanceof C4677b ? (C4677b) k10 : null;
                    if (c4677b == null || (C9 = c4677b.C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        AbstractC4681f j10 = C9.j();
                        try {
                            new l1.d(str, d1.D.h(m, tVar), CollectionsKt.emptyList(), CollectionsKt.emptyList(), interfaceC3529h, interfaceC4633e).g();
                            Unit unit = Unit.INSTANCE;
                            C9.w().a();
                            return;
                        } finally {
                            AbstractC4681f.q(j10);
                        }
                    } finally {
                    }
                } finally {
                    Trace.endSection();
                }
            case 1:
                URL openIdKeyUrl = (URL) obj5;
                Ref.ObjectRef result = (Ref.ObjectRef) obj4;
                String kid = (String) obj3;
                ReentrantLock lock = (ReentrantLock) obj2;
                Condition condition = (Condition) obj;
                Intrinsics.d(openIdKeyUrl, "$openIdKeyUrl");
                Intrinsics.d(result, "$result");
                Intrinsics.d(kid, "$kid");
                Intrinsics.d(lock, "$lock");
                URLConnection openConnection = openIdKeyUrl.openConnection();
                if (openConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        Intrinsics.c(inputStream, "connection.inputStream");
                        String O6 = Vb.c.O(new BufferedReader(new InputStreamReader(inputStream, kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE));
                        httpURLConnection.getInputStream().close();
                        result.f50892a = new JSONObject(O6).optString(kid);
                        httpURLConnection.disconnect();
                        lock.lock();
                    } catch (Exception e10) {
                        e10.getMessage();
                        httpURLConnection.disconnect();
                        lock.lock();
                        try {
                            condition.signal();
                            Unit unit2 = Unit.INSTANCE;
                        } finally {
                        }
                    }
                    try {
                        condition.signal();
                        Unit unit3 = Unit.INSTANCE;
                        return;
                    } finally {
                    }
                } catch (Throwable th2) {
                    httpURLConnection.disconnect();
                    lock.lock();
                    try {
                        condition.signal();
                        Unit unit4 = Unit.INSTANCE;
                        throw th2;
                    } finally {
                    }
                }
            case 2:
                String str2 = (String) obj3;
                Ve.a aVar = (Ve.a) obj5;
                String str3 = (String) obj4;
                W7.h hVar = (W7.h) obj2;
                W8.c cVar = (W8.c) obj;
                try {
                    Bitmap p10 = Rj.J.p(str2);
                    if (p10 != null) {
                        Bitmap J10 = Rj.J.J(p10);
                        if (!Intrinsics.areEqual(J10, p10)) {
                            p10.recycle();
                        }
                        ((Handler) aVar.f17033b).post(new T2.p(9, hVar, J10));
                        return;
                    }
                    Log.w("VendorImageLoader", "Vendor image download returned null for orderId=" + str3 + " url=" + str2);
                    ((Handler) aVar.f17033b).post(new Fa.b(cVar, 6));
                    return;
                } catch (Throwable th3) {
                    Log.e("VendorImageLoader", A.B.B("Unexpected error loading vendor image for orderId=", str3, " url=", str2), th3);
                    ((Handler) aVar.f17033b).post(new Fa.b(cVar, 7));
                    return;
                }
            case 3:
                ai.s sVar = (ai.s) obj4;
                Yd.k kVar = (Yd.k) obj3;
                CountDownLatch countDownLatch = (CountDownLatch) obj2;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) obj;
                Sh.f binaryMessenger = ((ai.m) obj5).f19972c;
                Object obj6 = null;
                if (binaryMessenger == null) {
                    Intrinsics.k("messenger");
                    throw null;
                }
                Intrinsics.d(binaryMessenger, "binaryMessenger");
                long j11 = sVar.f19990b;
                Object value = ((le.r) kVar.f18735a.f29522b).p0(kVar.f18736b).getValue();
                W7.h hVar2 = new W7.h(4, countDownLatch, objectRef);
                String p11 = Rh.C.p("dev.flutter.pigeon.firebase_database_platform_interface.FirebaseDatabaseFlutterApi.callTransactionHandler", "".length() > 0 ? ".".concat("") : "");
                new Em.X(binaryMessenger, p11, (Sh.n) ai.g.f19958a.getValue(), obj6, 3).p(CollectionsKt.listOf(Long.valueOf(j11), value), new Ag.b(15, hVar2, p11));
                return;
            case 4:
                C2997b c2997b = (C2997b) obj5;
                di.i iVar = (di.i) obj2;
                UserRecoverableAuthException userRecoverableAuthException = (UserRecoverableAuthException) obj;
                String str4 = (String) obj3;
                if (!((Boolean) obj4).booleanValue() || c2997b.f42666e != null) {
                    iVar.a(new di.d("user_recoverable_auth", userRecoverableAuthException.getLocalizedMessage()));
                    return;
                }
                Activity activity = c2997b.f42663b;
                if (activity == null) {
                    iVar.a(new di.d("user_recoverable_auth", "Cannot recover auth because app is not in foreground. " + userRecoverableAuthException.getLocalizedMessage()));
                    return;
                }
                c2997b.b("getTokens", null, null, null, iVar, str4);
                Intent intent2 = userRecoverableAuthException.f28583a;
                if (intent2 == null) {
                    int ordinal = userRecoverableAuthException.f28584b.ordinal();
                    if (ordinal == 0) {
                        Log.w("Auth", "Make sure that an intent was provided to class instantiation.");
                    } else if (ordinal == 1) {
                        Log.e("Auth", "This shouldn't happen. Gms API throwing this exception should support the recovery Intent.");
                    } else if (ordinal == 2) {
                        Log.e("Auth", "this instantiation of UserRecoverableAuthException doesn't support an Intent.");
                    }
                } else {
                    intent = new Intent(intent2);
                }
                activity.startActivityForResult(intent, 53294);
                return;
            case 5:
                AtomicReference atomicReference = (AtomicReference) obj5;
                View view = (View) obj4;
                List list = (List) obj3;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj2;
                ILogger iLogger = (ILogger) obj;
                try {
                    ArrayList arrayList = new ArrayList(1);
                    io.sentry.protocol.z zVar = new io.sentry.protocol.z("android_view_system", arrayList);
                    io.sentry.protocol.A e11 = ViewHierarchyEventProcessor.e(view);
                    arrayList.add(e11);
                    ViewHierarchyEventProcessor.d(view, e11, list);
                    atomicReference.set(zVar);
                    countDownLatch2.countDown();
                    return;
                } catch (Throwable th4) {
                    iLogger.j(SentryLevel.ERROR, "Failed to process view hierarchy.", th4);
                    return;
                }
            case 6:
                md.c0 c0Var = (md.c0) obj5;
                md.Z z5 = (md.Z) obj4;
                ListenableFuture listenableFuture = (ListenableFuture) obj3;
                ListenableFuture listenableFuture2 = (ListenableFuture) obj2;
                md.F f6 = (md.F) obj;
                if (c0Var.isDone()) {
                    z5.n(listenableFuture);
                    return;
                } else {
                    if (listenableFuture2.isCancelled()) {
                        int i12 = md.F.f51790e;
                        if (f6.compareAndSet(md.E.f51786a, md.E.f51787b)) {
                            c0Var.cancel(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 7:
                X0 x02 = (X0) obj5;
                WebView viewArg = (WebView) obj4;
                String realmArg = (String) obj3;
                String str5 = (String) obj2;
                String argsArg = (String) obj;
                Y0 y02 = x02.f51978a;
                K0 k02 = new K0(i11);
                y02.getClass();
                Intrinsics.d(viewArg, "viewArg");
                Intrinsics.d(realmArg, "realmArg");
                Intrinsics.d(argsArg, "argsArg");
                Gl.C c2 = y02.f52071a;
                c2.getClass();
                if (((C4279c) c2.f5825c).d(x02)) {
                    new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest", c2.e(), null, 3).p(CollectionsKt.listOf(x02, viewArg, realmArg, str5, argsArg), new C3642E(22, k02));
                    return;
                }
                Result.Companion companion = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedLoginRequest` failed because native instance was not in the instance manager.", "");
                int i13 = X0.f51977c;
                return;
            case 8:
                X0 x03 = (X0) obj5;
                WebView webViewArg = (WebView) obj4;
                HttpAuthHandler handlerArg = (HttpAuthHandler) obj2;
                String hostArg = (String) obj3;
                String realmArg2 = (String) obj;
                Y0 y03 = x03.f51978a;
                K0 k03 = new K0(i11);
                y03.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(handlerArg, "handlerArg");
                Intrinsics.d(hostArg, "hostArg");
                Intrinsics.d(realmArg2, "realmArg");
                Gl.C c4 = y03.f52071a;
                c4.getClass();
                if (((C4279c) c4.f5825c).d(x03)) {
                    new Em.X((Sh.f) c4.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest", c4.e(), null, 3).p(CollectionsKt.listOf(x03, webViewArg, handlerArg, hostArg, realmArg2), new C3642E(29, k03));
                    return;
                }
                Result.Companion companion2 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpAuthRequest` failed because native instance was not in the instance manager.", "");
                int i14 = X0.f51977c;
                return;
            default:
                DefaultInAppMessageFullViewFactory.createInAppMessageView$lambda$4((View) obj5, (InAppMessageFullView) obj4, (InAppMessageFull) obj3, (Context) obj2, (View) obj);
                return;
        }
    }

    public /* synthetic */ RunnableC0674s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.f11943a = i10;
        this.f11945c = obj;
        this.f11946d = obj2;
        this.f11944b = obj3;
        this.f11947e = obj4;
        this.f11948f = obj5;
    }

    public /* synthetic */ RunnableC0674s(String str, Ve.a aVar, String str2, W7.h hVar, W8.c cVar) {
        this.f11943a = 2;
        this.f11944b = str;
        this.f11945c = aVar;
        this.f11946d = str2;
        this.f11947e = hVar;
        this.f11948f = cVar;
    }

    public /* synthetic */ RunnableC0674s(X0 x02, WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        this.f11943a = 8;
        this.f11945c = x02;
        this.f11946d = webView;
        this.f11947e = httpAuthHandler;
        this.f11944b = str;
        this.f11948f = str2;
    }
}
