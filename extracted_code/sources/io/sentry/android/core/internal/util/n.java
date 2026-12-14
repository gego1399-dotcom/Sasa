package io.sentry.android.core.internal.util;

import I2.C0484b;
import Na.C0607c;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.view.Choreographer;
import androidx.room.I;
import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.ndk.NativeScope;
import io.sentry.protocol.User;
import io.sentry.z1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONException;
import org.json.JSONObject;
import ya.C5328b;
import ya.s;
import ya.v;
import ya.x;
import ya.y;
import za.C5410b;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48549a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48550b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48551c;

    public /* synthetic */ n(int i10, Object obj, Object obj2) {
        this.f48549a = i10;
        this.f48550b = obj;
        this.f48551c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int size;
        String str = null;
        int i10 = 0;
        switch (this.f48549a) {
            case 0:
                SentryFrameMetricsCollector sentryFrameMetricsCollector = (SentryFrameMetricsCollector) this.f48550b;
                ILogger iLogger = (ILogger) this.f48551c;
                int i11 = SentryFrameMetricsCollector.f48486r;
                try {
                    sentryFrameMetricsCollector.f48497k = Choreographer.getInstance();
                } catch (Throwable th2) {
                    iLogger.j(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th2);
                }
                try {
                    sentryFrameMetricsCollector.f48498l = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                    sentryFrameMetricsCollector.f48498l.setAccessible(true);
                    return;
                } catch (NoSuchFieldException e10) {
                    iLogger.j(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e10);
                    return;
                }
            case 1:
                io.sentry.android.ndk.c cVar = (io.sentry.android.ndk.c) this.f48550b;
                z1 z1Var = (z1) this.f48551c;
                NativeScope nativeScope = cVar.f48713b;
                String sentryId = z1Var.f49704a.toString();
                String a2 = z1Var.f49705b.a();
                nativeScope.getClass();
                NativeScope.nativeSetTrace(sentryId, a2);
                return;
            case 2:
                io.sentry.android.ndk.c cVar2 = (io.sentry.android.ndk.c) this.f48550b;
                Breadcrumb breadcrumb = (Breadcrumb) this.f48551c;
                SentryOptions sentryOptions = cVar2.f48712a;
                String lowerCase = breadcrumb.getLevel() != null ? breadcrumb.getLevel().name().toLowerCase(Locale.ROOT) : null;
                String E10 = Vb.c.E(breadcrumb.getTimestamp());
                try {
                    Map<String, Object> data = breadcrumb.getData();
                    if (!data.isEmpty()) {
                        str = sentryOptions.getSerializer().e(data);
                    }
                } catch (Throwable th3) {
                    sentryOptions.getLogger().h(SentryLevel.ERROR, th3, "Breadcrumb data is not serializable.", new Object[0]);
                }
                String str2 = str;
                NativeScope nativeScope2 = cVar2.f48713b;
                String message = breadcrumb.getMessage();
                String category = breadcrumb.getCategory();
                String type = breadcrumb.getType();
                nativeScope2.getClass();
                NativeScope.nativeAddBreadcrumb(lowerCase, message, category, type, E10, str2);
                return;
            case 3:
                io.sentry.android.ndk.c cVar3 = (io.sentry.android.ndk.c) this.f48550b;
                User user = (User) this.f48551c;
                NativeScope nativeScope3 = cVar3.f48713b;
                if (user == null) {
                    nativeScope3.getClass();
                    NativeScope.nativeRemoveUser();
                    return;
                }
                String id2 = user.getId();
                String email = user.getEmail();
                String ipAddress = user.getIpAddress();
                String username = user.getUsername();
                nativeScope3.getClass();
                NativeScope.nativeSetUser(id2, email, ipAddress, username);
                return;
            case 4:
                ((Mg.p) this.f48550b).unbindService((o2.q) this.f48551c);
                return;
            case 5:
                ((vh.b) this.f48550b).f56844b.success((ArrayList) this.f48551c);
                return;
            case 6:
                Context context = (Context) this.f48550b;
                String str3 = (String) this.f48551c;
                try {
                    C0607c g12 = I.g1(context);
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                    String j10 = Intrinsics.j("ping", str3);
                    long j11 = sharedPreferences.getLong(j10, 0L);
                    try {
                        HashMap hashMap = Ha.f.f6304a;
                        JSONObject a10 = Ha.f.a(Ha.e.f6301a, g12, A2.k.s(context), ya.o.f(context), context);
                        String format = String.format("%s/activities", Arrays.copyOf(new Object[]{str3}, 1));
                        ya.o.f58445q.getClass();
                        String str4 = v.f58450j;
                        v l10 = C4415t.l(null, format, a10, null);
                        if (j11 == 0 && l10.c().f58472c == null) {
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putLong(j10, System.currentTimeMillis());
                            edit.apply();
                            return;
                        }
                        return;
                    } catch (JSONException e11) {
                        throw new ya.i("An error occurred while publishing install.", e11);
                    }
                } catch (Exception unused) {
                    return;
                }
            case 7:
                ArrayList arrayList = (ArrayList) this.f48550b;
                x requests = (x) this.f48551c;
                Intrinsics.d(requests, "$requests");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    s sVar = (s) pair.first;
                    Object obj = pair.second;
                    Intrinsics.c(obj, "pair.second");
                    sVar.a((y) obj);
                }
                Iterator it2 = requests.f58468d.iterator();
                while (it2.hasNext()) {
                    ((C5328b) it2.next()).a(requests);
                }
                return;
            case 8:
                C5410b accessTokenAppId = (C5410b) this.f48550b;
                za.e eVar = (za.e) this.f48551c;
                Intrinsics.d(accessTokenAppId, "$accessTokenAppId");
                C0484b c0484b = za.h.f59099a;
                synchronized (c0484b) {
                    za.p b7 = c0484b.b(accessTokenAppId);
                    if (b7 != null) {
                        b7.a(eVar);
                    }
                }
                synchronized (za.j.f59114d) {
                }
                C0484b c0484b2 = za.h.f59099a;
                synchronized (c0484b2) {
                    for (za.p pVar : c0484b2.f7155a.values()) {
                        synchronized (pVar) {
                            size = pVar.f59132c.size();
                        }
                        i10 += size;
                    }
                }
                if (i10 > 100) {
                    za.h.a(za.l.f59121c);
                    return;
                } else {
                    if (za.h.f59101c == null) {
                        za.h.f59101c = za.h.f59100b.schedule(za.h.f59102d, 15L, TimeUnit.SECONDS);
                        return;
                    }
                    return;
                }
            case 9:
                za.i.h0((C5410b) this.f48550b, (za.p) this.f48551c);
                return;
            default:
                Context context2 = (Context) this.f48550b;
                za.j jVar = (za.j) this.f48551c;
                Bundle bundle = new Bundle();
                String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
                String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int i14 = i12 + 1;
                    String str5 = strArr[i12];
                    String str6 = strArr2[i12];
                    try {
                        Class.forName(str5);
                        bundle.putInt(str6, 1);
                        i13 |= 1 << i12;
                    } catch (ClassNotFoundException unused2) {
                    }
                    if (i14 > 10) {
                        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                        if (sharedPreferences2.getInt("kitsBitmask", 0) != i13) {
                            sharedPreferences2.edit().putInt("kitsBitmask", i13).apply();
                            jVar.a("fb_sdk_initialize", null, bundle, true, Ha.d.b());
                            return;
                        }
                        return;
                    }
                    i12 = i14;
                }
        }
    }
}
