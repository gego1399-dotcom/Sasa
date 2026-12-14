package La;

import B9.q;
import C2.T;
import Cm.l;
import Em.X;
import Gl.C;
import I2.a0;
import Od.g;
import Od.p;
import Qd.h;
import Rd.A0;
import Sh.n;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.room.I;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.C2268p3;
import com.google.android.gms.internal.measurement.M3;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.listener.BinInfoListener;
import i1.C3642E;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import io.sentry.C3890v0;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryOptions;
import io.sentry.android.core.ScreenshotEventProcessor;
import io.sentry.android.core.i0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md.K;
import md.O;
import mi.AbstractC4307q;
import mi.C4279c;
import mi.C4315u0;
import mi.K0;
import mi.X0;
import mi.Y0;
import org.json.JSONObject;
import tc.C4874j;
import ug.N;
import ug.U;
import ug.h0;
import ug.n0;
import ug.v0;
import vi.C5066c;
import ya.o;
import za.i;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9812a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9813b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9814c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9816e;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f9812a = i10;
        this.f9814c = obj;
        this.f9813b = obj2;
        this.f9815d = obj3;
        this.f9816e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        BufferedWriter bufferedWriter;
        String e10;
        BufferedWriter bufferedWriter2;
        ListenableFuture o3;
        List list;
        boolean z5;
        FlutterError flutterError;
        int i10 = 20;
        int i11 = 1;
        int i12 = 0;
        switch (this.f9812a) {
            case 0:
                JSONObject jSONObject = (JSONObject) this.f9814c;
                String str2 = (String) this.f9813b;
                f fVar = (f) this.f9816e;
                String str3 = (String) this.f9815d;
                try {
                    Context a2 = o.a();
                    try {
                        A0.R();
                        str = o.f58434d;
                        if (str == null) {
                            ApplicationInfo applicationInfo = a2.getApplicationInfo();
                            int i13 = applicationInfo.labelRes;
                            if (i13 == 0) {
                                str = applicationInfo.nonLocalizedLabel.toString();
                            } else {
                                str = a2.getString(i13);
                                Intrinsics.c(str, "context.getString(stringId)");
                            }
                        }
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase = str.toLowerCase();
                    Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
                    float[] C9 = i.C(lowerCase, jSONObject);
                    String R5 = i.R(str2, fVar.f9821d, lowerCase);
                    if (C9 == null) {
                        return;
                    }
                    ConcurrentHashMap concurrentHashMap = Ia.e.f7752a;
                    String[] c2 = Ia.e.c(Ia.c.f7742b, new float[][]{C9}, new String[]{R5});
                    if (c2 == null) {
                        return;
                    }
                    String str4 = c2[0];
                    a.a(str3, str4);
                    if (Intrinsics.areEqual(str4, "other")) {
                        return;
                    }
                    HashSet hashSet = f.f9817e;
                    l.G(str4, str2, C9);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 1:
                BufferedWriter bufferedWriter3 = null;
                Ud.c cVar = (Ud.c) this.f9814c;
                String str5 = (String) this.f9813b;
                Map map = (Map) this.f9815d;
                List list2 = (List) this.f9816e;
                h hVar = (h) cVar.f16224c;
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) cVar.f16229h;
                if (((String) atomicMarkableReference.getReference()) != null) {
                    hVar.h(str5, (String) atomicMarkableReference.getReference());
                }
                if (!map.isEmpty()) {
                    hVar.g(str5, map, false);
                }
                if (list2.isEmpty()) {
                    return;
                }
                File n = hVar.f12852a.n(str5, "rollouts-state");
                if (list2.isEmpty()) {
                    if (n.exists() && n.delete()) {
                        n.getAbsolutePath();
                        return;
                    }
                    return;
                }
                try {
                    try {
                        e10 = h.e(list2);
                        bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(n), h.f12851b));
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter3;
                }
                try {
                    bufferedWriter2.write(e10);
                    bufferedWriter2.flush();
                    g.b(bufferedWriter2, "Failed to close rollouts state file.");
                    return;
                } catch (Exception e12) {
                    e = e12;
                    bufferedWriter3 = bufferedWriter2;
                    Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                    h.f(n);
                    g.b(bufferedWriter3, "Failed to close rollouts state file.");
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter = bufferedWriter2;
                    g.b(bufferedWriter, "Failed to close rollouts state file.");
                    throw th;
                }
            case 2:
                q qVar = (q) this.f9814c;
                String str6 = (String) this.f9813b;
                Q1.a aVar = (Q1.a) this.f9815d;
                Q1.a aVar2 = (Q1.a) this.f9816e;
                try {
                    o2.o oVar = (o2.o) ((Rf.a) qVar.f1758g).f14437b;
                    Objects.requireNonNull(str6);
                    synchronized (oVar.f53371a) {
                        o3 = oVar.f53374d.n(str6);
                    }
                } catch (IllegalStateException e13) {
                    o3 = new O(e13);
                }
                o3.z(new K(0, o3, new io.sentry.internal.debugmeta.b(19, aVar, aVar2)), (ExecutorService) qVar.f1753b);
                return;
            case 3:
                C5066c c5066c = (C5066c) this.f9814c;
                Q1.a aVar3 = (Q1.a) this.f9815d;
                String str7 = (String) this.f9813b;
                Q1.a aVar4 = (Q1.a) this.f9816e;
                c5066c.getClass();
                try {
                    aVar3.accept(c5066c.u(str7));
                    return;
                } catch (IOException e14) {
                    aVar4.accept(e14);
                    return;
                }
            case 4:
                C5066c c5066c2 = (C5066c) this.f9814c;
                String str8 = (String) this.f9813b;
                Qf.d dVar = (Qf.d) this.f9815d;
                Qf.d dVar2 = (Qf.d) this.f9816e;
                c5066c2.getClass();
                try {
                    HttpURLConnection a10 = ((Qf.c) c5066c2.f56856b).a(new URL(str8));
                    try {
                        a10.setRequestMethod("GET");
                        a10.setUseCaches(false);
                        a10.getResponseCode();
                        a10.disconnect();
                        dVar.accept(null);
                        return;
                    } catch (Throwable th4) {
                        a10.disconnect();
                        throw th4;
                    }
                } catch (IOException e15) {
                    dVar2.accept(e15);
                    return;
                }
            case 5:
                Xh.l lVar = (Xh.l) this.f9814c;
                String str9 = (String) this.f9813b;
                String str10 = (String) this.f9815d;
                C4874j c4874j = (C4874j) this.f9816e;
                try {
                    FirebaseAnalytics firebaseAnalytics = lVar.f18383a;
                    if (firebaseAnalytics == null) {
                        Intrinsics.k("analytics");
                        throw null;
                    }
                    M3 m32 = firebaseAnalytics.f33015a;
                    m32.getClass();
                    m32.c(new C2268p3(m32, (String) null, str9, (Object) str10, false));
                    c4874j.b(null);
                    return;
                } catch (Exception e16) {
                    c4874j.a(e16);
                    return;
                }
            case 6:
                Yh.c cVar2 = (Yh.c) this.f9814c;
                Yh.d dVar3 = (Yh.d) this.f9815d;
                String str11 = (String) this.f9813b;
                C4874j c4874j2 = (C4874j) this.f9816e;
                HashMap hashMap = Yh.c.f18910c;
                cVar2.getClass();
                try {
                    FirebaseOptions.Builder builder = new FirebaseOptions.Builder();
                    builder.f33007a = Preconditions.checkNotEmpty(dVar3.f18913a, "ApiKey must be set.");
                    builder.f33008b = Preconditions.checkNotEmpty(dVar3.f18914b, "ApplicationId must be set.");
                    builder.f33009c = dVar3.f18918f;
                    builder.f33011e = dVar3.f18915c;
                    builder.f33013g = dVar3.f18916d;
                    builder.f33012f = dVar3.f18919g;
                    FirebaseOptions.Builder gaTrackingId = builder.setGaTrackingId(dVar3.f18921i);
                    FirebaseOptions firebaseOptions = new FirebaseOptions(gaTrackingId.f33008b, gaTrackingId.f33007a, gaTrackingId.f33009c, gaTrackingId.f33010d, gaTrackingId.f33011e, gaTrackingId.f33012f, gaTrackingId.f33013g);
                    try {
                        Looper.prepare();
                    } catch (Exception unused3) {
                    }
                    String str12 = dVar3.f18917e;
                    if (str12 != null) {
                        Yh.c.f18910c.put(str11, str12);
                    }
                    FirebaseApp g8 = FirebaseApp.g(cVar2.f18911a, firebaseOptions, str11);
                    C4874j c4874j3 = new C4874j();
                    FlutterFirebasePlugin.cachedThreadPool.execute(new Yh.b(cVar2, g8, c4874j3));
                    c4874j2.b((Yh.e) I.J(c4874j3.f55147a));
                    return;
                } catch (Exception e17) {
                    c4874j2.a(e17);
                    return;
                }
            case 7:
                Zh.c cVar3 = (Zh.c) this.f9814c;
                Map map2 = (Map) this.f9813b;
                Handler handler = (Handler) this.f9815d;
                C4874j c4874j4 = (C4874j) this.f9816e;
                try {
                    Kd.d a11 = Kd.d.a();
                    p pVar = a11.f9134a;
                    Object obj = map2.get(SentryEvent.JsonKeys.EXCEPTION);
                    Objects.requireNonNull(obj);
                    String str13 = (String) obj;
                    String str14 = (String) map2.get(Param.REASON);
                    Object obj2 = map2.get("information");
                    Objects.requireNonNull(obj2);
                    String str15 = (String) obj2;
                    Object obj3 = map2.get("fatal");
                    Objects.requireNonNull(obj3);
                    boolean booleanValue = ((Boolean) obj3).booleanValue();
                    Object obj4 = map2.get("buildId");
                    Objects.requireNonNull(obj4);
                    String str16 = (String) obj4;
                    Object obj5 = map2.get("loadingUnits");
                    Objects.requireNonNull(obj5);
                    List list3 = (List) obj5;
                    String str17 = cVar3.f19330d;
                    if (str17 != null) {
                        str16 = str17;
                    }
                    if (str16.length() > 0) {
                        p pVar2 = Kd.d.a().f9134a;
                        list = list3;
                        z5 = booleanValue;
                        pVar2.f11362p.f12446a.a(new Ch.b(pVar2, "com.crashlytics.flutter.build-id.0", str16, 6));
                    } else {
                        list = list3;
                        z5 = booleanValue;
                    }
                    Iterator it = list.iterator();
                    int i14 = 0;
                    while (it.hasNext()) {
                        String str18 = (String) it.next();
                        int i15 = i14 + 1;
                        p pVar3 = Kd.d.a().f9134a;
                        pVar3.f11362p.f12446a.a(new Ch.b(pVar3, j0.f.f(i15, "com.crashlytics.flutter.build-id."), str18, 6));
                        it = it;
                        i14 = i15;
                    }
                    if (str14 != null) {
                        String concat = "thrown ".concat(str14);
                        if (cVar3.f19329c != null) {
                            handler.post(new T2.p(13, cVar3, concat));
                        }
                        pVar.f11362p.f12446a.a(new a0(pVar, "flutter_error_reason", concat, i11));
                        flutterError = new FlutterError(str13 + ". Error thrown " + str14 + ".");
                    } else {
                        flutterError = new FlutterError(str13);
                    }
                    pVar.f11362p.f12446a.a(new a0(pVar, "flutter_error_exception", str13, 1));
                    ArrayList arrayList = new ArrayList();
                    Object obj6 = map2.get("stackTraceElements");
                    Objects.requireNonNull(obj6);
                    Iterator it2 = ((List) obj6).iterator();
                    while (it2.hasNext()) {
                        StackTraceElement b7 = Zh.c.b((Map) it2.next());
                        if (b7 != null) {
                            arrayList.add(b7);
                        }
                    }
                    flutterError.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    if (!str15.isEmpty()) {
                        pVar.f11362p.f12446a.a(new Ha.a(pVar, System.currentTimeMillis() - pVar.f11352d, str15));
                    }
                    if (z5) {
                        AbstractC2083t.F(flutterError);
                    } else {
                        a11.b(flutterError);
                    }
                    c4874j4.b(null);
                    return;
                } catch (Exception e18) {
                    c4874j4.a(e18);
                    return;
                }
            case 8:
                ((OppPaymentProvider) this.f9814c).a((String) this.f9813b, (String) this.f9815d, (BinInfoListener) this.f9816e);
                return;
            case 9:
                ((OppPaymentProvider) this.f9814c).a((Transaction) this.f9815d, (String) this.f9813b, (ITransactionListener) this.f9816e);
                return;
            case 10:
                ((OppPaymentProvider) this.f9814c).a((String) this.f9813b, (String[]) this.f9815d, (ITransactionListener) this.f9816e);
                return;
            case 11:
                i0 i0Var = (i0) this.f9814c;
                IScopes iScopes = (IScopes) this.f9813b;
                C3890v0 c3890v0 = (C3890v0) this.f9815d;
                SentryOptions sentryOptions = (SentryOptions) this.f9816e;
                if (i0Var.f48412l.get()) {
                    return;
                }
                iScopes.captureProfileChunk(c3890v0.a(sentryOptions));
                return;
            case 12:
                ScreenshotEventProcessor screenshotEventProcessor = (ScreenshotEventProcessor) this.f9814c;
                AtomicReference atomicReference = (AtomicReference) this.f9813b;
                Activity activity = (Activity) this.f9815d;
                CountDownLatch countDownLatch = (CountDownLatch) this.f9816e;
                screenshotEventProcessor.getClass();
                try {
                    atomicReference.set(screenshotEventProcessor.d(activity));
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 13:
                X0 x02 = (X0) this.f9814c;
                WebView viewArg = (WebView) this.f9813b;
                Message dontResendArg = (Message) this.f9815d;
                Message resendArg = (Message) this.f9816e;
                Y0 y02 = x02.f51978a;
                K0 k02 = new K0(i11);
                y02.getClass();
                Intrinsics.d(viewArg, "viewArg");
                Intrinsics.d(dontResendArg, "dontResendArg");
                Intrinsics.d(resendArg, "resendArg");
                C c4 = y02.f52071a;
                c4.getClass();
                if (((C4279c) c4.f5825c).d(x02)) {
                    new X((Sh.f) c4.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission", c4.e(), null, 3).p(CollectionsKt.listOf(x02, viewArg, dontResendArg, resendArg), new C4315u0(k02, i12));
                    return;
                }
                Result.Companion companion = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onFormResubmission` failed because native instance was not in the instance manager.", "");
                int i16 = X0.f51977c;
                return;
            case 14:
                X0 x03 = (X0) this.f9814c;
                WebView viewArg2 = (WebView) this.f9813b;
                SslErrorHandler handlerArg = (SslErrorHandler) this.f9815d;
                SslError errorArg = (SslError) this.f9816e;
                Y0 y03 = x03.f51978a;
                K0 k03 = new K0(i11);
                y03.getClass();
                Intrinsics.d(viewArg2, "viewArg");
                Intrinsics.d(handlerArg, "handlerArg");
                Intrinsics.d(errorArg, "errorArg");
                C c10 = y03.f52071a;
                c10.getClass();
                if (((C4279c) c10.f5825c).d(x03)) {
                    new X((Sh.f) c10.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError", c10.e(), null, 3).p(CollectionsKt.listOf(x03, viewArg2, handlerArg, errorArg), new C4315u0(k03, i11));
                    return;
                }
                Result.Companion companion2 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedSslError` failed because native instance was not in the instance manager.", "");
                int i17 = X0.f51977c;
                return;
            case 15:
                X0 x04 = (X0) this.f9814c;
                WebView webViewArg = (WebView) this.f9813b;
                WebResourceRequest requestArg = (WebResourceRequest) this.f9815d;
                WebResourceError errorArg2 = (WebResourceError) this.f9816e;
                Y0 y04 = x04.f51978a;
                K0 k04 = new K0(i11);
                y04.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(requestArg, "requestArg");
                Intrinsics.d(errorArg2, "errorArg");
                C c11 = y04.f52071a;
                c11.getClass();
                if (((C4279c) c11.f5825c).d(x04)) {
                    new X((Sh.f) c11.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError", c11.e(), null, 3).p(CollectionsKt.listOf(x04, webViewArg, requestArg, errorArg2), new C3642E(27, k04));
                    return;
                }
                Result.Companion companion3 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedRequestError` failed because native instance was not in the instance manager.", "");
                int i18 = X0.f51977c;
                return;
            case 16:
                X0 x05 = (X0) this.f9814c;
                WebView webViewArg2 = (WebView) this.f9813b;
                WebResourceRequest requestArg2 = (WebResourceRequest) this.f9815d;
                WebResourceResponse responseArg = (WebResourceResponse) this.f9816e;
                Y0 y05 = x05.f51978a;
                K0 k05 = new K0(i11);
                y05.getClass();
                Intrinsics.d(webViewArg2, "webViewArg");
                Intrinsics.d(requestArg2, "requestArg");
                Intrinsics.d(responseArg, "responseArg");
                C c12 = y05.f52071a;
                c12.getClass();
                if (((C4279c) c12.f5825c).d(x05)) {
                    new X((Sh.f) c12.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError", c12.e(), null, 3).p(CollectionsKt.listOf(x05, webViewArg2, requestArg2, responseArg), new C3642E(i10, k05));
                    return;
                }
                Result.Companion companion4 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedHttpError` failed because native instance was not in the instance manager.", "");
                int i19 = X0.f51977c;
                return;
            case 17:
                T t9 = (T) this.f9814c;
                List list4 = (List) this.f9813b;
                ScanSettings scanSettings = (ScanSettings) this.f9815d;
                ScanCallback scanCallback = (ScanCallback) this.f9816e;
                t9.f2312a = false;
                t9.c(list4, scanSettings, scanCallback);
                return;
            case 18:
                h0 h0Var = (h0) this.f9814c;
                String str19 = (String) this.f9813b;
                String str20 = (String) this.f9815d;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f9816e;
                U u = h0Var.f55670e;
                Intrinsics.checkNotNull(str19);
                u.b(str19, str20, false, bluetoothDevice.getName(), new K0(16));
                return;
            default:
                v0 v0Var = (v0) this.f9814c;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.f9813b;
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.f9815d;
                byte[] bArr = (byte[]) this.f9816e;
                N n3 = v0Var.f55793f;
                if (n3 != null) {
                    String address = bluetoothGatt.getDevice().getAddress();
                    Intrinsics.c(address, "getAddress(...)");
                    String uuid = bluetoothGattCharacteristic.getUuid().toString();
                    Intrinsics.c(uuid, "toString(...)");
                    Long valueOf = Long.valueOf(System.currentTimeMillis());
                    n0 n0Var = new n0(2);
                    String str21 = n3.f55558b;
                    String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBleCallbackChannel.onValueChanged", str21.length() > 0 ? ".".concat(str21) : "");
                    new X(n3.f55557a, p10, (n) N.f55556c.getValue(), null, 3).p(CollectionsKt.listOf(address, uuid, bArr, valueOf), new bh.l(n0Var, p10, i10));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ e(Object obj, Object obj2, String str, Object obj3, int i10) {
        this.f9812a = i10;
        this.f9814c = obj;
        this.f9815d = obj2;
        this.f9813b = str;
        this.f9816e = obj3;
    }

    public /* synthetic */ e(JSONObject jSONObject, String str, f fVar, String str2) {
        this.f9812a = 0;
        this.f9814c = jSONObject;
        this.f9813b = str;
        this.f9816e = fVar;
        this.f9815d = str2;
    }
}
