package com.shakebugs.shake;

import Gg.a;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.m0;
import com.shakebugs.shake.chat.ChatNotification;
import com.shakebugs.shake.chat.UnreadChatMessagesListener;
import com.shakebugs.shake.internal.AbstractC2750i1;
import com.shakebugs.shake.internal.AbstractC2792t0;
import com.shakebugs.shake.internal.C2718a1;
import com.shakebugs.shake.internal.C2720b;
import com.shakebugs.shake.internal.C2722b1;
import com.shakebugs.shake.internal.C2724c;
import com.shakebugs.shake.internal.C2725c0;
import com.shakebugs.shake.internal.C2730d1;
import com.shakebugs.shake.internal.C2732e;
import com.shakebugs.shake.internal.C2734e1;
import com.shakebugs.shake.internal.C2737f0;
import com.shakebugs.shake.internal.C2738f1;
import com.shakebugs.shake.internal.C2741g0;
import com.shakebugs.shake.internal.C2757k0;
import com.shakebugs.shake.internal.C2761l0;
import com.shakebugs.shake.internal.C2764m;
import com.shakebugs.shake.internal.C2765m0;
import com.shakebugs.shake.internal.C2767m2;
import com.shakebugs.shake.internal.C2768n;
import com.shakebugs.shake.internal.C2769n0;
import com.shakebugs.shake.internal.C2770n1;
import com.shakebugs.shake.internal.C2772o;
import com.shakebugs.shake.internal.C2778p1;
import com.shakebugs.shake.internal.C2780q;
import com.shakebugs.shake.internal.C2785r1;
import com.shakebugs.shake.internal.C2786r2;
import com.shakebugs.shake.internal.C2794t2;
import com.shakebugs.shake.internal.C2796u0;
import com.shakebugs.shake.internal.C2799v0;
import com.shakebugs.shake.internal.C2801w;
import com.shakebugs.shake.internal.C2804x;
import com.shakebugs.shake.internal.C2806x1;
import com.shakebugs.shake.internal.C2808y0;
import com.shakebugs.shake.internal.C2809y1;
import com.shakebugs.shake.internal.C2810z;
import com.shakebugs.shake.internal.a4;
import com.shakebugs.shake.internal.a6;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.aa;
import com.shakebugs.shake.internal.b4;
import com.shakebugs.shake.internal.b5;
import com.shakebugs.shake.internal.b6;
import com.shakebugs.shake.internal.b7;
import com.shakebugs.shake.internal.b8;
import com.shakebugs.shake.internal.b9;
import com.shakebugs.shake.internal.ba;
import com.shakebugs.shake.internal.c3;
import com.shakebugs.shake.internal.c4;
import com.shakebugs.shake.internal.c5;
import com.shakebugs.shake.internal.ca;
import com.shakebugs.shake.internal.d7;
import com.shakebugs.shake.internal.d8;
import com.shakebugs.shake.internal.da;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;
import com.shakebugs.shake.internal.e6;
import com.shakebugs.shake.internal.e8;
import com.shakebugs.shake.internal.ea;
import com.shakebugs.shake.internal.f5;
import com.shakebugs.shake.internal.f6;
import com.shakebugs.shake.internal.f7;
import com.shakebugs.shake.internal.f8;
import com.shakebugs.shake.internal.g5;
import com.shakebugs.shake.internal.g7;
import com.shakebugs.shake.internal.g8;
import com.shakebugs.shake.internal.h5;
import com.shakebugs.shake.internal.h7;
import com.shakebugs.shake.internal.h8;
import com.shakebugs.shake.internal.h9;
import com.shakebugs.shake.internal.ha;
import com.shakebugs.shake.internal.helpers.BackgroundObserver;
import com.shakebugs.shake.internal.i5;
import com.shakebugs.shake.internal.j5;
import com.shakebugs.shake.internal.j7;
import com.shakebugs.shake.internal.j9;
import com.shakebugs.shake.internal.ja;
import com.shakebugs.shake.internal.k5;
import com.shakebugs.shake.internal.k7;
import com.shakebugs.shake.internal.l3;
import com.shakebugs.shake.internal.l4;
import com.shakebugs.shake.internal.l6;
import com.shakebugs.shake.internal.la;
import com.shakebugs.shake.internal.m3;
import com.shakebugs.shake.internal.m6;
import com.shakebugs.shake.internal.n4;
import com.shakebugs.shake.internal.n6;
import com.shakebugs.shake.internal.n7;
import com.shakebugs.shake.internal.o3;
import com.shakebugs.shake.internal.o4;
import com.shakebugs.shake.internal.o6;
import com.shakebugs.shake.internal.o7;
import com.shakebugs.shake.internal.o8;
import com.shakebugs.shake.internal.o9;
import com.shakebugs.shake.internal.p3;
import com.shakebugs.shake.internal.p7;
import com.shakebugs.shake.internal.p8;
import com.shakebugs.shake.internal.q6;
import com.shakebugs.shake.internal.q7;
import com.shakebugs.shake.internal.q9;
import com.shakebugs.shake.internal.r;
import com.shakebugs.shake.internal.r4;
import com.shakebugs.shake.internal.r8;
import com.shakebugs.shake.internal.s3;
import com.shakebugs.shake.internal.s8;
import com.shakebugs.shake.internal.shake.theme.ShakeThemeLoader;
import com.shakebugs.shake.internal.t3;
import com.shakebugs.shake.internal.t7;
import com.shakebugs.shake.internal.t8;
import com.shakebugs.shake.internal.u2;
import com.shakebugs.shake.internal.u5;
import com.shakebugs.shake.internal.u7;
import com.shakebugs.shake.internal.u8;
import com.shakebugs.shake.internal.v7;
import com.shakebugs.shake.internal.w4;
import com.shakebugs.shake.internal.w8;
import com.shakebugs.shake.internal.wa;
import com.shakebugs.shake.internal.x6;
import com.shakebugs.shake.internal.x8;
import com.shakebugs.shake.internal.xa;
import com.shakebugs.shake.internal.y3;
import com.shakebugs.shake.internal.y6;
import com.shakebugs.shake.internal.z7;
import com.shakebugs.shake.internal.z8;
import com.shakebugs.shake.network.NetworkRequestBuilder;
import com.shakebugs.shake.privacy.NetworkRequestsFilter;
import com.shakebugs.shake.privacy.NotificationEventsFilter;
import com.shakebugs.shake.report.ShakeReportData;
import java.net.HttpURLConnection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class Shake {
    private static final String TAG = "Shake";

    private Shake() {
    }

    public static void addPrivateView(View... viewArr) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not add private view. Please start Shake SDK before usage.");
        } else {
            B10.c().a(viewArr);
        }
    }

    public static void clearMetadata() {
        AbstractC2750i1.a();
    }

    public static void clearPrivateViews() {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not clear private views. Please start Shake SDK before usage.");
        } else {
            B10.c().a();
            B10.b().a();
        }
    }

    private static void emitLifecycleEvents(Activity activity, t3 t3Var) {
        if (t3Var != null) {
            t3Var.onActivityStarted(activity);
            t3Var.onActivityResumed(activity);
        }
    }

    public static ShakeGlobalReportConfiguration getReportConfiguration() {
        return AbstractC2792t0.e();
    }

    public static boolean getShowIntroMessage() {
        return AbstractC2792t0.g();
    }

    public static void handleError(Throwable th2, String str) {
        if (AbstractC2792t0.k()) {
            C2738f1 i10 = t7.i();
            if (i10 == null) {
                Log.w(TAG, "Can not handle error. Please start Shake SDK before usage.");
            } else {
                i10.b(th2, str);
            }
        }
    }

    public static void handleNetworkRequest(HttpURLConnection httpURLConnection, String str, String str2) {
        o4 r5 = t7.r();
        if (r5 == null) {
            Log.w(TAG, "Can not handle network request. Please start Shake SDK before usage.");
        } else {
            r5.a(httpURLConnection, str, str2);
        }
    }

    @Deprecated
    public static void handleTouchEvent(MotionEvent motionEvent, Activity activity) {
        ba a02 = t7.a0();
        if (a02 == null) {
            Log.w(TAG, "Can not handle touch event. Please start Shake SDK before usage.");
        } else {
            a02.a(motionEvent, activity);
        }
    }

    public static void insertNetworkRequest(NetworkRequestBuilder networkRequestBuilder) {
        o4 r5 = t7.r();
        if (r5 == null) {
            Log.w(TAG, "Can not insert network request. Please start Shake SDK before usage.");
        } else {
            r5.a(networkRequestBuilder.build(), true);
        }
    }

    public static void insertNotificationEvent(String str, String str2) {
        c5 t9 = t7.t();
        if (t9 == null) {
            Log.w(TAG, "Can not insert notification event. Please start Shake SDK before usage.");
        } else {
            t9.a(new NotificationEvent(-1, str, str2));
        }
    }

    public static boolean isAskForCrashDescription() {
        return AbstractC2792t0.j();
    }

    public static boolean isCrashReportingEnabled() {
        return AbstractC2792t0.k();
    }

    public static boolean isUserFeedbackEnabled() {
        return AbstractC2792t0.p();
    }

    public static void log(LogLevel logLevel, String str) {
        c4 q5 = t7.q();
        if (q5 == null) {
            Log.w(TAG, "Can not insert log event. Please start Shake SDK before usage.");
        } else {
            q5.a(logLevel, str);
        }
    }

    public static void onPrepareData(ShakeReportData shakeReportData) {
        AbstractC2750i1.a(shakeReportData);
    }

    public static void registerUser(String str) {
        if (AbstractC2792t0.i()) {
            return;
        }
        la c0 = t7.c0();
        if (c0 == null) {
            Log.w(TAG, "Cannot register user. Please start Shake SDK before usage.");
        } else {
            c0.a(new f6.a(str));
        }
    }

    public static void removePrivateView(View... viewArr) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not remove private view. Please start Shake SDK before usage.");
        } else {
            B10.c().b(viewArr);
        }
    }

    public static void setAskForCrashDescription(boolean z5) {
        AbstractC2792t0.a(z5);
    }

    public static void setCrashReportingEnabled(boolean z5) {
        AbstractC2792t0.b(z5);
    }

    public static void setMetadata(String str, String str2) {
        AbstractC2750i1.a(str, str2);
    }

    public static void setNetworkRequestsFilter(NetworkRequestsFilter networkRequestsFilter) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not set network requests filter. Please start Shake SDK before usage.");
        } else {
            B10.a().a(networkRequestsFilter);
        }
    }

    public static void setNotificationEventsFilter(NotificationEventsFilter notificationEventsFilter) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not set notification events filter. Please start Shake SDK before usage.");
        } else {
            B10.a().a(notificationEventsFilter);
        }
    }

    public static void setPushNotificationsToken(String str) {
        if (AbstractC2792t0.i()) {
            return;
        }
        u7 b0 = t7.b0();
        if (b0 == null) {
            Log.w(TAG, "Cannot update firebase token. Please start Shake SDK before usage.");
        } else {
            b0.a(new u7.a(str));
        }
    }

    private static void setShakeInfo(ShakeInfo shakeInfo) {
        AbstractC2792t0.a(shakeInfo);
    }

    public static void setShowIntroMessage(boolean z5) {
        AbstractC2792t0.i(z5);
    }

    public static void setUnreadChatMessagesListener(UnreadChatMessagesListener unreadChatMessagesListener) {
        AbstractC2792t0.b(unreadChatMessagesListener);
    }

    public static void setUserFeedbackEnabled(boolean z5) {
        AbstractC2792t0.j(z5);
    }

    public static void show(ShakeScreen shakeScreen) {
        if (!AbstractC2792t0.p() || AbstractC2792t0.m() || AbstractC2792t0.n()) {
            return;
        }
        g8 N4 = t7.N();
        if (N4 == null) {
            Log.w(TAG, "Can not show Shake screen. Please start Shake SDK before usage.");
            return;
        }
        int i10 = a.f5737a[shakeScreen.ordinal()];
        if (i10 == 1) {
            N4.a(AbstractC2792t0.e().isScreenshotIncluded(), true, true);
        } else if (i10 == 2) {
            N4.a();
        } else {
            if (i10 != 3) {
                return;
            }
            N4.b();
        }
    }

    public static void showChatNotification(ChatNotification chatNotification) {
        o8 Q7 = t7.Q();
        if (Q7 == null) {
            Log.w(TAG, "Cannot show notification. Please start Shake SDK before usage.");
        } else {
            Q7.a(new o8.a(chatNotification));
        }
    }

    public static void silentReport(String str, ShakeReportData shakeReportData, ShakeReportConfiguration shakeReportConfiguration) {
        if (AbstractC2792t0.p()) {
            p8 R5 = t7.R();
            if (R5 == null) {
                Log.w(TAG, "Can not send silent report. Please start Shake SDK before usage.");
            } else {
                R5.a(str, shakeReportData, AbstractC2750i1.c(), shakeReportConfiguration);
            }
        }
    }

    public static void start(Application application, String str) {
        if (application == null) {
            Log.w(TAG, "Shake not started. Application is null.");
            return;
        }
        if (t8.b(str)) {
            Log.w(TAG, "Shake not started. Api key is empty.");
            return;
        }
        if (AbstractC2792t0.l()) {
            return;
        }
        if (AbstractC2792t0.f() == null) {
            ShakeInfo shakeInfo = new ShakeInfo();
            shakeInfo.setPlatform("Android");
            shakeInfo.setVersionName("17.0.2");
            shakeInfo.setVersionCode("1700021658");
            AbstractC2792t0.a(shakeInfo);
        }
        b4 b4Var = new b4();
        t7.a(new o3(a4.a(application), b4Var));
        m3 m3Var = new m3(application, new l3(application, new DeviceInfo(application)));
        t7.a(m3Var);
        AbstractC2792t0.c(true);
        AbstractC2792t0.a(application);
        AbstractC2792t0.b(application.getPackageName());
        AbstractC2792t0.a(str);
        AbstractC2792t0.d(a6.a(application, "is_archived"));
        if (a6.d(application, "app_uuid").equals("")) {
            a6.a(application, "app_uuid", UUID.randomUUID().toString());
        }
        C2767m2 c2767m2 = new C2767m2(application);
        c2767m2.a();
        q9 q9Var = new q9();
        t7.a(q9Var);
        C2796u0 c2796u0 = new C2796u0();
        t7.a(c2796u0);
        n6 n6Var = new n6();
        l6.f40806b = n6Var;
        z7 z7Var = new z7();
        t7.a(z7Var);
        y6 y6Var = new y6();
        t7.a(y6Var);
        t7.a(new ShakeThemeLoader(application));
        r8 r8Var = new r8(application, new C2770n1());
        t7.a(r8Var);
        v7 a2 = l4.a();
        j9 j9Var = new j9(q9Var);
        t7.a(j9Var);
        m6 m6Var = new m6(q9Var);
        t7.a(m6Var);
        ha haVar = new ha();
        t7.a(new C2725c0());
        t7.a(new C2810z());
        t7.a(new u5());
        t7.a(new h9());
        n4 n4Var = new n4(application);
        t7.a(n4Var);
        t7.a(new C2778p1(application));
        C2809y1 c2809y1 = new C2809y1(application);
        C2768n c2768n = new C2768n(application);
        C2772o c2772o = new C2772o(application);
        C2786r2 c2786r2 = new C2786r2(application);
        o9 o9Var = new o9(r8Var, a2, j9Var);
        t7.a(o9Var);
        C2780q c2780q = new C2780q(a2, c2772o, c2768n);
        t7.a(c2780q);
        ja jaVar = new ja(r8Var, a2, haVar, c2786r2);
        t7.a(jaVar);
        l6 l6Var = new l6(application);
        t7.a(l6Var);
        o8 o8Var = new o8(application, jaVar);
        C2765m0 c2765m0 = new C2765m0(application);
        t7.a(new C2769n0(application));
        C2806x1 c2806x1 = new C2806x1(c2809y1, o9Var, jaVar, c2786r2, o8Var);
        t7.a(c2806x1);
        p7 p7Var = new p7(l6Var);
        t7.a(p7Var);
        t7.a(new s8(o9Var, p7Var, c2806x1));
        c3 c3Var = new c3(c2806x1, o9Var);
        C2761l0 c2761l0 = new C2761l0("https://ws.shakebugs.com/", new w4(c2806x1), new C2741g0(c2806x1));
        C2799v0 c2799v0 = new C2799v0(c2761l0, jaVar);
        C2785r1 c2785r1 = new C2785r1(c2761l0, jaVar);
        t7.a(new k5(jaVar));
        ca caVar = new ca(jaVar, o9Var, c2809y1, c2785r1, c2765m0);
        t7.a(caVar);
        x8 x8Var = new x8(jaVar, c2799v0, c2806x1);
        t7.a(x8Var);
        f6 f6Var = new f6(jaVar, caVar, x8Var);
        t7.a(f6Var);
        da daVar = new da(jaVar, x8Var);
        t7.a(daVar);
        ea eaVar = new ea(jaVar, x8Var);
        t7.a(eaVar);
        la laVar = new la(f6Var, eaVar, daVar, x8Var, caVar);
        t7.a(laVar);
        t7.a(new u7(c2786r2, x8Var));
        t7.a(new n7(o9Var, jaVar));
        t7.a(new w8(o9Var, jaVar));
        t7.a(new o7(o9Var, jaVar));
        t7.a(new u2(o9Var, jaVar));
        t7.a(new C2794t2(jaVar));
        t7.a(new f5(o9Var, jaVar));
        t7.a(new g5(o9Var, jaVar));
        t7.a(new i5(o9Var, jaVar));
        t7.a(new j5(o9Var));
        t7.a(new h5(l6Var, m6Var, n6Var));
        t7.a(new xa(b4Var));
        t7.a(new wa(application, b4Var));
        t7.a(new C2804x(application, n4Var));
        e6 e6Var = new e6(c2780q, laVar);
        t7.a(e6Var);
        y3 y3Var = new y3(o9Var);
        t7.a(y3Var);
        AbstractC2792t0.g(a6.a(application, "app_is_registered"));
        if (!AbstractC2792t0.o()) {
            e6Var.a((Unit) null);
        }
        b6 b6Var = new b6();
        t7.a(b6Var);
        q7 q7Var = new q7();
        t7.a(q7Var);
        ba baVar = new ba(r8Var, c2796u0, b6Var);
        t7.a(baVar);
        aa aaVar = new aa(application, baVar);
        aaVar.c();
        t7.a(aaVar);
        o4 o4Var = new o4(r8Var, c2796u0, b6Var, new q6(), q7Var);
        t7.a(o4Var);
        C2764m c2764m = new C2764m();
        t7.a(c2764m);
        c5 c5Var = new c5(r8Var, c2764m, c2796u0, b6Var, Executors.newCachedThreadPool(), q7Var, new b5(c2764m));
        t7.a(c5Var);
        c4 c4Var = new c4(r8Var, c2764m, c2796u0, Executors.newCachedThreadPool());
        t7.a(c4Var);
        C2808y0 c2808y0 = new C2808y0(r8Var);
        t7.a(c2808y0);
        b9 b9Var = new b9(c2796u0, r8Var, Executors.newCachedThreadPool());
        t7.a(b9Var);
        b9Var.a();
        z8 z8Var = new z8(b9Var, new BackgroundObserver());
        z8Var.c();
        t7.a(z8Var);
        C2720b c2720b = new C2720b(r8Var, c2796u0);
        t7.a(c2720b);
        C2724c c2724c = new C2724c(application, c2720b);
        c2724c.c();
        t7.a(c2724c);
        e8 e8Var = new e8();
        t7.a(e8Var);
        k7 k7Var = new k7(application.getApplicationContext(), b6Var);
        t7.a(k7Var);
        C2801w c2801w = new C2801w(application, c2796u0);
        t7.a(c2801w);
        c2801w.a();
        x6 x6Var = new x6(application, y6Var);
        t7.a(x6Var);
        x6Var.c();
        DeviceInfo deviceInfo = new DeviceInfo(application);
        ShakeInfo f6 = AbstractC2792t0.f();
        f7 f7Var = new f7(c2767m2.c());
        f7 f7Var2 = new f7(c2767m2.e());
        b7 b7Var = new b7(f7Var);
        a7 a7Var = new a7(application, c2796u0, f7Var2, f7Var);
        t7.a(a7Var);
        d7 d7Var = new d7(application, a7Var, c2796u0, new BackgroundObserver());
        d7Var.c();
        t7.a(d7Var);
        g7 g7Var = new g7(c2767m2, k7Var);
        new C2757k0(new BackgroundObserver(), o9Var, jaVar).c();
        d8 d8Var = new d8(c2796u0, f6, deviceInfo, c2801w, new C2732e(b9Var, baVar, o4Var, c2720b, c4Var, c2808y0, c5Var, c2796u0), y6Var, e8Var, jaVar);
        f8 f8Var = new f8(y6Var, g7Var, a7Var, d8Var);
        t7.a(f8Var);
        g8 g8Var = new g8(y6Var, c2796u0, baVar, a7Var, z7Var, f8Var, e6Var, jaVar);
        t7.a(g8Var);
        h7 h7Var = new h7(c2796u0, g8Var);
        b8 b8Var = new b8(application, y6Var, c2796u0, a7Var, g8Var, AbstractC2792t0.e(), h7Var);
        t7.a(b8Var);
        t7.a(new C2737f0(c2796u0, jaVar, g8Var));
        t7.a(new o8(application, jaVar));
        g8Var.a(b8Var);
        h8 h8Var = new h8(baVar, l6Var);
        t7.a(h8Var);
        p3 p3Var = new p3(c2796u0, z7Var, b8Var);
        t7.a(new p8(y6Var, c2796u0, l6Var, p3Var, f8Var, a7Var));
        C2734e1 c2734e1 = new C2734e1(application, new o6());
        C2722b1 c2722b1 = new C2722b1(c2734e1, b7Var, c2796u0, p3Var, g8Var, h8Var);
        t7.a(c2722b1);
        C2738f1 c2738f1 = new C2738f1(application, y6Var, c2796u0, baVar, g7Var, d8Var, l6Var, new C2718a1(), new C2730d1(application), c2734e1, c2722b1, a7Var);
        c2738f1.a();
        c2738f1.b();
        t7.a(c2738f1);
        p3Var.a(c2722b1);
        s3 s3Var = new s3(application, p3Var);
        t7.a(s3Var);
        s3Var.c();
        if (Build.VERSION.SDK_INT >= 34) {
            j7 j7Var = new j7(application, h7Var);
            t7.a(j7Var);
            j7Var.c();
        }
        t7.a(new r(application, c2767m2));
        t7.a(new m0());
        t7.a(new u8(f8Var, z7Var));
        r4.d(application);
        m3Var.b();
        l6Var.f();
        y3Var.a((Unit) null);
        c3Var.a((Unit) null);
        c2799v0.a((Unit) null);
        laVar.a();
    }

    private static void startFromWrapper(Activity activity, String str) {
        if (AbstractC2792t0.l()) {
            return;
        }
        start(activity, str);
        emitLifecycleEvents(activity, t7.o());
        emitLifecycleEvents(activity, t7.a());
        emitLifecycleEvents(activity, t7.E());
        emitLifecycleEvents(activity, t7.H());
        emitLifecycleEvents(activity, t7.Z());
        emitLifecycleEvents(activity, t7.h());
        emitLifecycleEvents(activity, t7.G());
    }

    public static void unregisterUser() {
        la c0 = t7.c0();
        if (c0 == null) {
            Log.w(TAG, "Cannot unregister user. Please start Shake SDK before usage.");
        } else {
            c0.b();
        }
    }

    public static void updateUserId(String str) {
        if (AbstractC2792t0.i()) {
            return;
        }
        la c0 = t7.c0();
        if (c0 == null) {
            Log.w(TAG, "Cannot update user id. Please start Shake SDK before usage.");
        } else {
            c0.a(new da.a(str));
        }
    }

    public static void updateUserMetadata(Map<String, String> map) {
        if (AbstractC2792t0.i()) {
            return;
        }
        la c0 = t7.c0();
        if (c0 == null) {
            Log.w(TAG, "Cannot update user metadata. Please start Shake SDK before usage.");
        } else {
            c0.a(new ea.a(map));
        }
    }

    public static void addPrivateView(Activity... activityArr) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not add private view. Please start Shake SDK before usage.");
            return;
        }
        for (Activity activity : activityArr) {
            Window window = activity.getWindow();
            if (window != null) {
                B10.b().a(window.getDecorView());
            }
        }
    }

    private static void insertNetworkRequest(NetworkRequest networkRequest) {
        o4 r5 = t7.r();
        if (r5 == null) {
            Log.w(TAG, "Can not insert network request. Please start Shake SDK before usage.");
        } else {
            r5.a(networkRequest, false);
        }
    }

    private static void insertNotificationEvent(NotificationEvent notificationEvent) {
        c5 t9 = t7.t();
        if (t9 == null) {
            Log.w(TAG, "Can not insert notification event. Please start Shake SDK before usage.");
        } else {
            t9.b(notificationEvent);
        }
    }

    public static void removePrivateView(Activity... activityArr) {
        b6 B10 = t7.B();
        if (B10 == null) {
            Log.w(TAG, "Can not remove private view. Please start Shake SDK before usage.");
            return;
        }
        for (Activity activity : activityArr) {
            Window window = activity.getWindow();
            if (window != null) {
                B10.b().b(window.getDecorView());
            }
        }
    }

    public static void show() {
        show(ShakeScreen.NEW);
    }

    public static void start(Activity activity, String str) {
        if (activity == null) {
            Log.w(TAG, "Shake not started. Activity is null.");
        } else {
            start(activity.getApplication(), str);
        }
    }
}
