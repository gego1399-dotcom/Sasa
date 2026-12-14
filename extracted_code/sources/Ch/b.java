package Ch;

import C2.C0223p;
import C2.P;
import Em.C0311p;
import Em.InterfaceC0304i;
import Em.V;
import Em.X;
import I2.C;
import I2.C0487e;
import K2.C0557w;
import K2.H;
import Sh.f;
import U.g;
import W2.C1029f;
import W2.I;
import W2.InterfaceC1028e;
import W2.r;
import W2.t;
import Y.i;
import ai.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.fragment.app.A0;
import androidx.fragment.app.C1298d;
import androidx.fragment.app.C1315n;
import androidx.fragment.app.H0;
import androidx.fragment.app.v0;
import com.bumptech.glide.n;
import com.bumptech.glide.p;
import com.facebook.FacebookRequestError;
import com.facebook.login.CustomTabLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.facebook.login.NativeAppLoginMethodHandler;
import com.google.android.gms.location.GeofencingEvent;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.oppwa.mobile.connect.provider.ITransactionListener;
import com.oppwa.mobile.connect.provider.IdealBanksListener;
import com.oppwa.mobile.connect.provider.OppPaymentProvider;
import com.oppwa.mobile.connect.provider.listener.ResponseListener;
import flutter.plugins.country_geofence_notifications.CountryGeofenceBroadcastReceiver;
import hi.C3602b;
import i1.C3642E;
import io.sentry.C3890v0;
import io.sentry.IScopes;
import io.sentry.ProfileChunk;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.C3817h;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeScope;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s;
import mi.AbstractC4307q;
import mi.C4279c;
import mi.K0;
import mi.X0;
import mi.Y0;
import tc.C4874j;
import ya.q;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2714b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2715c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2716d;

    public /* synthetic */ b(CountryGeofenceBroadcastReceiver countryGeofenceBroadcastReceiver, Context context, GeofencingEvent geofencingEvent, BroadcastReceiver.PendingResult pendingResult) {
        this.f2713a = 0;
        this.f2714b = context;
        this.f2715c = geofencingEvent;
        this.f2716d = pendingResult;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        int i10 = 1;
        switch (this.f2713a) {
            case 0:
                Context context2 = (Context) this.f2714b;
                GeofencingEvent geofencingEvent = (GeofencingEvent) this.f2715c;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f2716d;
                try {
                    CountryGeofenceBroadcastReceiver.a(context2, geofencingEvent);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                i iVar = (i) this.f2714b;
                InterfaceC0304i interfaceC0304i = (InterfaceC0304i) this.f2715c;
                V v10 = (V) this.f2716d;
                C0311p c0311p = (C0311p) iVar.f18535b;
                if (c0311p.f4454b.x0()) {
                    interfaceC0304i.T(c0311p, new IOException("Canceled"));
                    return;
                } else {
                    interfaceC0304i.N(c0311p, v10);
                    return;
                }
            case 2:
                ((InterfaceC0304i) this.f2715c).T((C0311p) ((i) this.f2714b).f18535b, (Throwable) this.f2716d);
                return;
            case 3:
                C0557w c0557w = (C0557w) this.f2714b;
                androidx.media3.common.b bVar = (androidx.media3.common.b) this.f2715c;
                C0487e c0487e = (C0487e) this.f2716d;
                C c2 = c0557w.f9056b;
                String str = P.f2293a;
                J2.d dVar = c2.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1009, new J2.c(k10, bVar, c0487e, 20));
                return;
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.f2714b;
                Handler handler = (Handler) this.f2715c;
                C0223p c0223p = (C0223p) this.f2716d;
                int i11 = 9;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new A2.b(i11, c0223p));
                    }
                    synchronized (H.f8815p) {
                        try {
                            int i12 = H.f8817r - 1;
                            H.f8817r = i12;
                            if (i12 == 0) {
                                ScheduledExecutorService scheduledExecutorService = H.f8816q;
                                scheduledExecutorService.getClass();
                                scheduledExecutorService.shutdown();
                                H.f8816q = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new A2.b(i11, c0223p));
                    }
                    synchronized (H.f8815p) {
                        try {
                            int i13 = H.f8817r - 1;
                            H.f8817r = i13;
                            if (i13 == 0) {
                                ScheduledExecutorService scheduledExecutorService2 = H.f8816q;
                                scheduledExecutorService2.getClass();
                                scheduledExecutorService2.shutdown();
                                H.f8816q = null;
                            }
                            throw th2;
                        } finally {
                        }
                    }
                }
            case 5:
                ImageView imageView = (ImageView) this.f2714b;
                String str2 = (String) this.f2715c;
                Mg.e eVar = (Mg.e) this.f2716d;
                try {
                    p d7 = com.bumptech.glide.b.d(imageView);
                    d7.getClass();
                    Intrinsics.checkNotNull(new n(d7.f25559a, d7, Drawable.class, d7.f25560b).y(str2).a(eVar.f10284a).v(imageView));
                    return;
                } catch (Exception e10) {
                    Log.e("GlideBrazeImageLoader", "Error loading image: ".concat(str2), e10);
                    return;
                }
            case 6:
                ((Od.p) this.f2714b).f11356h.h((String) this.f2715c, (String) this.f2716d);
                return;
            case 7:
                g gVar = (g) this.f2714b;
                U.d dVar2 = (U.d) this.f2715c;
                U.e eVar2 = (U.e) this.f2716d;
                ActionMode startActionMode = gVar.f15918a.startActionMode(new U.p(dVar2), 1);
                Intrinsics.areEqual(gVar.f15925h, startActionMode);
                if (startActionMode == null) {
                    eVar2.close();
                    return;
                }
                return;
            case 8:
                CustomTabLoginMethodHandler customTabLoginMethodHandler = (CustomTabLoginMethodHandler) this.f2714b;
                LoginClient.Request request = (LoginClient.Request) this.f2715c;
                Bundle bundle = (Bundle) this.f2716d;
                try {
                    customTabLoginMethodHandler.i(request, bundle);
                    customTabLoginMethodHandler.n(request, bundle, null);
                    return;
                } catch (ya.i e11) {
                    customTabLoginMethodHandler.n(request, null, e11);
                    return;
                }
            case 9:
                NativeAppLoginMethodHandler nativeAppLoginMethodHandler = (NativeAppLoginMethodHandler) this.f2714b;
                LoginClient.Request request2 = (LoginClient.Request) this.f2715c;
                Bundle bundle2 = (Bundle) this.f2716d;
                try {
                    nativeAppLoginMethodHandler.i(request2, bundle2);
                    nativeAppLoginMethodHandler.o(request2, bundle2);
                    return;
                } catch (q e12) {
                    FacebookRequestError facebookRequestError = e12.f58447b;
                    nativeAppLoginMethodHandler.n(request2, facebookRequestError.f26765d, facebookRequestError.a(), String.valueOf(facebookRequestError.f26763b));
                    return;
                } catch (ya.i e13) {
                    nativeAppLoginMethodHandler.n(request2, null, e13.getMessage(), null);
                    return;
                }
            case 10:
                C1029f c1029f = (C1029f) this.f2714b;
                String str3 = (String) this.f2715c;
                InterfaceC1028e interfaceC1028e = (InterfaceC1028e) this.f2716d;
                r rVar = (r) c1029f.f17332c.f16959b;
                t tVar = rVar.f17414d;
                rVar.f17413c = str3;
                I v11 = interfaceC1028e.v();
                if (v11 != null) {
                    tVar.f17424d.f17390i.f17250c.put(Integer.valueOf(interfaceC1028e.f()), v11);
                    tVar.f17439v = true;
                }
                tVar.n();
                return;
            case 11:
                Zh.c cVar = (Zh.c) this.f2714b;
                Map map = (Map) this.f2715c;
                C4874j c4874j = (C4874j) this.f2716d;
                try {
                    Object obj = map.get("enabled");
                    Objects.requireNonNull(obj);
                    Kd.d.a().c((Boolean) obj);
                    Dl.e eVar3 = new Dl.e();
                    eVar3.put("isCrashlyticsCollectionEnabled", Boolean.valueOf(Zh.c.a(cVar, FirebaseApp.d())));
                    c4874j.b(eVar3);
                    return;
                } catch (Exception e14) {
                    c4874j.a(e14);
                    return;
                }
            case 12:
                s sVar = (s) this.f2714b;
                Task task = (Task) this.f2715c;
                Xh.c cVar2 = (Xh.c) this.f2716d;
                HashMap hashMap = m.f19969g;
                if (sVar.f50898a || task.l()) {
                    return;
                }
                sVar.f50898a = true;
                System.out.println((Object) "Firebase Database setPriority timeout - calling callback anyway");
                Result.Companion companion = Result.INSTANCE;
                cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                return;
            case 13:
                ViewGroup container = (ViewGroup) this.f2714b;
                View view = (View) this.f2715c;
                C1298d this$0 = (C1298d) this.f2716d;
                Intrinsics.d(container, "$container");
                Intrinsics.d(this$0, "this$0");
                container.endViewTransition(view);
                this$0.f21489c.f21510a.c(this$0);
                return;
            case 14:
                H0 h02 = (H0) this.f2714b;
                H0 h03 = (H0) this.f2715c;
                C1315n c1315n = (C1315n) this.f2716d;
                androidx.fragment.app.I inFragment = h02.f21437c;
                androidx.fragment.app.I outFragment = h03.f21437c;
                boolean z5 = c1315n.f21573o;
                A0 a02 = v0.f21635a;
                Intrinsics.d(inFragment, "inFragment");
                Intrinsics.d(outFragment, "outFragment");
                if (z5) {
                    outFragment.getEnterTransitionCallback();
                    return;
                } else {
                    inFragment.getEnterTransitionCallback();
                    return;
                }
            case 15:
                ((OppPaymentProvider) this.f2714b).a((String) this.f2715c, (IdealBanksListener) this.f2716d);
                return;
            case 16:
                ((OppPaymentProvider) this.f2714b).a((String[]) this.f2715c, (ITransactionListener) this.f2716d);
                return;
            case 17:
                ((OppPaymentProvider) this.f2714b).a((String) this.f2715c, (ResponseListener) this.f2716d);
                return;
            case 18:
                ((OppPaymentProvider) this.f2714b).a((String) this.f2715c, (ITransactionListener) this.f2716d);
                return;
            case 19:
                C3602b c3602b = (C3602b) this.f2714b;
                String str4 = (String) this.f2715c;
                Long l10 = (Long) this.f2716d;
                G2.e eVar4 = c3602b.f46390a;
                Set set = c3602b.f46391b;
                try {
                    try {
                        Iterator it = C3602b.b(C3602b.a(str4, eVar4), str4).iterator();
                        while (it.hasNext()) {
                            C3602b.d((String) it.next(), eVar4, l10);
                        }
                    } catch (Exception e15) {
                        Log.e("HlsCacheManager", "Exception: " + e15);
                    }
                    return;
                } finally {
                    set.remove(str4);
                }
            case 20:
                hi.r rVar2 = (hi.r) this.f2714b;
                String str5 = (String) this.f2715c;
                Long l11 = (Long) this.f2716d;
                Gl.C c4 = rVar2.f46424c;
                if (c4 == null || (context = (Context) c4.f5824b) == null) {
                    return;
                }
                C3602b c10 = C3602b.c(context);
                c10.getClass();
                if (P.I(Uri.parse(str5)) == 2 && c10.f46391b.add(str5)) {
                    C3602b.f46389d.submit(new b(c10, str5, l11, 19));
                    return;
                }
                return;
            case 21:
                C0557w c0557w2 = (C0557w) this.f2714b;
                androidx.media3.common.b bVar2 = (androidx.media3.common.b) this.f2715c;
                C0487e c0487e2 = (C0487e) this.f2716d;
                C c11 = c0557w2.f9056b;
                String str6 = P.f2293a;
                I2.I i14 = c11.f6940a;
                i14.f6975W = bVar2;
                J2.d dVar3 = i14.f7011t;
                J2.a k11 = dVar3.k();
                dVar3.l(k11, 1017, new J2.c(k11, bVar2, c0487e2, 18));
                return;
            case 22:
                Ud.c cVar3 = (Ud.c) this.f2714b;
                Runnable runnable = (Runnable) this.f2715c;
                String str7 = (String) this.f2716d;
                cVar3.getClass();
                try {
                    runnable.run();
                    return;
                } catch (Throwable unused) {
                    if (str7 != null) {
                        ((SentryAndroidOptions) cVar3.f16224c).getLogger().n(SentryLevel.WARNING, "Failed to execute ".concat(str7), new Object[0]);
                        return;
                    }
                    return;
                }
            case 23:
                C3817h c3817h = (C3817h) this.f2714b;
                SentryOptions sentryOptions = (SentryOptions) this.f2715c;
                IScopes iScopes = (IScopes) this.f2716d;
                ArrayList arrayList = c3817h.m;
                if (c3817h.f48382p.get()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                AutoClosableReentrantLock autoClosableReentrantLock = c3817h.f48388w;
                autoClosableReentrantLock.a();
                try {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C3890v0) it2.next()).a(sentryOptions));
                    }
                    arrayList.clear();
                    autoClosableReentrantLock.close();
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        iScopes.captureProfileChunk((ProfileChunk) it3.next());
                    }
                    return;
                } catch (Throwable th3) {
                    try {
                        autoClosableReentrantLock.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                AnrIntegration anrIntegration = (AnrIntegration) this.f2714b;
                IScopes iScopes2 = (IScopes) this.f2715c;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f2716d;
                AutoClosableReentrantLock autoClosableReentrantLock2 = anrIntegration.f48109c;
                autoClosableReentrantLock2.a();
                try {
                    if (!anrIntegration.f48108b) {
                        anrIntegration.a(iScopes2, sentryAndroidOptions);
                    }
                    autoClosableReentrantLock2.close();
                    return;
                } finally {
                }
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                io.sentry.android.ndk.c cVar4 = (io.sentry.android.ndk.c) this.f2714b;
                String str8 = (String) this.f2715c;
                String str9 = (String) this.f2716d;
                cVar4.f48713b.getClass();
                NativeScope.nativeSetExtra(str8, str9);
                return;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                io.sentry.android.ndk.c cVar5 = (io.sentry.android.ndk.c) this.f2714b;
                byte[] bArr = (byte[]) this.f2715c;
                String str10 = (String) this.f2716d;
                cVar5.f48713b.getClass();
                NativeScope.nativeAddAttachmentBytes(bArr, str10);
                return;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                io.sentry.android.replay.screenshot.i iVar2 = (io.sentry.android.replay.screenshot.i) this.f2714b;
                View view2 = (View) this.f2715c;
                List masks = (List) this.f2716d;
                io.sentry.android.replay.util.b bVar3 = iVar2.f48906d;
                if (bVar3.getCallback() == null) {
                    view2.getOverlay().add(bVar3);
                }
                Intrinsics.d(masks, "masks");
                bVar3.f48944c = masks;
                bVar3.invalidateSelf();
                view2.postInvalidate();
                return;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                X0 x02 = (X0) this.f2714b;
                WebView viewArg = (WebView) this.f2715c;
                ClientCertRequest requestArg = (ClientCertRequest) this.f2716d;
                Y0 y02 = x02.f51978a;
                K0 k02 = new K0(i10);
                y02.getClass();
                Intrinsics.d(viewArg, "viewArg");
                Intrinsics.d(requestArg, "requestArg");
                Gl.C c12 = y02.f52071a;
                c12.getClass();
                if (((C4279c) c12.f5825c).d(x02)) {
                    new X((f) c12.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", c12.e(), null, 3).p(CollectionsKt.listOf(x02, viewArg, requestArg), new C3642E(24, k02));
                    return;
                }
                Result.Companion companion2 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", "");
                int i15 = X0.f51977c;
                return;
            default:
                X0 x03 = (X0) this.f2714b;
                WebView webViewArg = (WebView) this.f2715c;
                WebResourceRequest requestArg2 = (WebResourceRequest) this.f2716d;
                Y0 y03 = x03.f51978a;
                K0 k03 = new K0(i10);
                y03.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(requestArg2, "requestArg");
                Gl.C c13 = y03.f52071a;
                c13.getClass();
                if (((C4279c) c13.f5825c).d(x03)) {
                    new X((f) c13.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", c13.e(), null, 3).p(CollectionsKt.listOf(x03, webViewArg, requestArg2), new C3642E(25, k03));
                    return;
                }
                Result.Companion companion3 = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", "");
                int i16 = X0.f51977c;
                return;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f2713a = i10;
        this.f2714b = obj;
        this.f2715c = obj2;
        this.f2716d = obj3;
    }
}
