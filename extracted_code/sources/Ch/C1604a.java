package ch;

import Jl.d;
import Rd.A0;
import Vb.c;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.huawei.hms.push.constant.RemoteMessageConst;
import g3.n;
import io.sentry.protocol.User;
import java.util.ArrayDeque;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import nc.C4384g0;
import nc.C4390i0;
import nc.O0;
import nc.V0;
import nc.X0;
import nc.Y0;
import nc.o1;
import nc.q1;
import nc.r;

/* renamed from: ch.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1604a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23735a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23736b;

    public /* synthetic */ C1604a(int i10, Object obj) {
        this.f23735a = i10;
        this.f23736b = obj;
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity, Bundle bundle) {
    }

    private final void e(Activity activity) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[Catch: all -> 0x0028, RuntimeException -> 0x002b, TryCatch #1 {RuntimeException -> 0x002b, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:12:0x0048, B:15:0x004f, B:19:0x0061, B:23:0x006e, B:31:0x002d, B:33:0x0034, B:35:0x0040), top: B:2:0x0005, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(com.google.android.gms.internal.measurement.zzdd r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f23736b
            r1 = r0
            nc.O0 r1 = (nc.O0) r1
            java.lang.Object r0 = r1.f50144b     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.i0 r0 = (nc.C4390i0) r0     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.S r2 = r0.f52673g     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.C4390i0.m(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            Kl.b r2 = r2.f52434o     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            java.lang.String r3 = "onActivityCreated"
            r2.b(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            android.content.Intent r2 = r9.f30542c     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r2 == 0) goto L7d
            android.net.Uri r3 = r2.getData()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r3 == 0) goto L2d
            boolean r4 = r3.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r4 != 0) goto L26
            goto L2d
        L26:
            r5 = r3
            goto L46
        L28:
            r0 = move-exception
            goto L9f
        L2b:
            r0 = move-exception
            goto L8a
        L2d:
            android.os.Bundle r3 = r2.getExtras()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            r4 = 0
            if (r3 == 0) goto L45
            java.lang.String r5 = "com.android.vending.referral_url"
            java.lang.String r3 = r3.getString(r5)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            boolean r5 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r5 != 0) goto L45
            android.net.Uri r3 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            goto L26
        L45:
            r5 = r4
        L46:
            if (r5 == 0) goto L7d
            boolean r3 = r5.isHierarchical()     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r3 != 0) goto L4f
            goto L7d
        L4f:
            nc.K1 r3 = r0.f52676j     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.C4390i0.k(r3)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            boolean r2 = nc.K1.C0(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r2 == 0) goto L5e
            java.lang.String r2 = "gs"
        L5c:
            r6 = r2
            goto L61
        L5e:
            java.lang.String r2 = "auto"
            goto L5c
        L61:
            java.lang.String r2 = "referrer"
            java.lang.String r7 = r5.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            if (r10 != 0) goto L6c
            r2 = 1
        L6a:
            r4 = r2
            goto L6e
        L6c:
            r2 = 0
            goto L6a
        L6e:
            nc.g0 r0 = r0.f52674h     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.C4390i0.m(r0)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            nc.C0 r2 = new nc.C0     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            r3 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            r0.K(r2)     // Catch: java.lang.Throwable -> L28 java.lang.RuntimeException -> L2b
            goto L9a
        L7d:
            java.lang.Object r0 = r1.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
        L81:
            nc.Y0 r0 = r0.m
            nc.C4390i0.l(r0)
            r0.I(r9, r10)
            return
        L8a:
            java.lang.Object r2 = r1.f50144b     // Catch: java.lang.Throwable -> L28
            nc.i0 r2 = (nc.C4390i0) r2     // Catch: java.lang.Throwable -> L28
            nc.S r2 = r2.f52673g     // Catch: java.lang.Throwable -> L28
            nc.C4390i0.m(r2)     // Catch: java.lang.Throwable -> L28
            Kl.b r2 = r2.f52428g     // Catch: java.lang.Throwable -> L28
            java.lang.String r3 = "Throwable caught in onActivityCreated"
            r2.c(r0, r3)     // Catch: java.lang.Throwable -> L28
        L9a:
            java.lang.Object r0 = r1.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
            goto L81
        L9f:
            java.lang.Object r1 = r1.f50144b
            nc.i0 r1 = (nc.C4390i0) r1
            nc.Y0 r1 = r1.m
            nc.C4390i0.l(r1)
            r1.I(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ch.C1604a.i(com.google.android.gms.internal.measurement.zzdd, android.os.Bundle):void");
    }

    public void j(zzdd zzddVar) {
        Y0 y02 = ((C4390i0) ((O0) this.f23736b).f50144b).m;
        C4390i0.l(y02);
        synchronized (y02.m) {
            try {
                if (Objects.equals(y02.f52530h, zzddVar)) {
                    y02.f52530h = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((C4390i0) y02.f50144b).f52671e.Q()) {
            y02.f52529g.remove(Integer.valueOf(zzddVar.f30540a));
        }
    }

    public void k(zzdd zzddVar) {
        C4390i0 c4390i0 = (C4390i0) ((O0) this.f23736b).f50144b;
        Y0 y02 = c4390i0.m;
        C4390i0.l(y02);
        synchronized (y02.m) {
            y02.f52534l = false;
            y02.f52531i = true;
        }
        C4390i0 c4390i02 = (C4390i0) y02.f50144b;
        long elapsedRealtime = c4390i02.f52678l.elapsedRealtime();
        if (c4390i02.f52671e.Q()) {
            V0 L10 = y02.L(zzddVar);
            y02.f52527e = y02.f52526d;
            y02.f52526d = null;
            C4384g0 c4384g0 = c4390i02.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new X0(y02, L10, elapsedRealtime));
        } else {
            y02.f52526d = null;
            C4384g0 c4384g02 = c4390i02.f52674h;
            C4390i0.m(c4384g02);
            c4384g02.K(new com.shakebugs.shake.internal.Y0(y02, elapsedRealtime));
        }
        q1 q1Var = c4390i0.f52675i;
        C4390i0.l(q1Var);
        C4390i0 c4390i03 = (C4390i0) q1Var.f50144b;
        long elapsedRealtime2 = c4390i03.f52678l.elapsedRealtime();
        C4384g0 c4384g03 = c4390i03.f52674h;
        C4390i0.m(c4384g03);
        c4384g03.K(new o1(q1Var, elapsedRealtime2, 1));
    }

    public void l(zzdd zzddVar) {
        C4390i0 c4390i0 = (C4390i0) ((O0) this.f23736b).f50144b;
        q1 q1Var = c4390i0.f52675i;
        C4390i0.l(q1Var);
        C4390i0 c4390i02 = (C4390i0) q1Var.f50144b;
        long elapsedRealtime = c4390i02.f52678l.elapsedRealtime();
        C4384g0 c4384g0 = c4390i02.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new o1(q1Var, elapsedRealtime, 0));
        Y0 y02 = c4390i0.m;
        C4390i0.l(y02);
        Object obj = y02.m;
        synchronized (obj) {
            try {
                y02.f52534l = true;
                if (!Objects.equals(zzddVar, y02.f52530h)) {
                    synchronized (obj) {
                        y02.f52530h = zzddVar;
                        y02.f52531i = false;
                        C4390i0 c4390i03 = (C4390i0) y02.f50144b;
                        if (c4390i03.f52671e.Q()) {
                            y02.f52532j = null;
                            C4384g0 c4384g02 = c4390i03.f52674h;
                            C4390i0.m(c4384g02);
                            c4384g02.K(new d(y02));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4390i0 c4390i04 = (C4390i0) y02.f50144b;
        if (!c4390i04.f52671e.Q()) {
            y02.f52526d = y02.f52532j;
            C4384g0 c4384g03 = c4390i04.f52674h;
            C4390i0.m(c4384g03);
            c4384g03.K(new n(y02));
            return;
        }
        y02.J(zzddVar.f30541b, y02.L(zzddVar), false);
        r rVar = ((C4390i0) y02.f50144b).f52679o;
        C4390i0.j(rVar);
        C4390i0 c4390i05 = (C4390i0) rVar.f50144b;
        long elapsedRealtime2 = c4390i05.f52678l.elapsedRealtime();
        C4384g0 c4384g04 = c4390i05.f52674h;
        C4390i0.m(c4384g04);
        c4384g04.K(new o1(rVar, elapsedRealtime2));
    }

    public void m(zzdd zzddVar, Bundle bundle) {
        V0 v02;
        Y0 y02 = ((C4390i0) ((O0) this.f23736b).f50144b).m;
        C4390i0.l(y02);
        if (!((C4390i0) y02.f50144b).f52671e.Q() || bundle == null || (v02 = (V0) y02.f52529g.get(Integer.valueOf(zzddVar.f30540a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(User.JsonKeys.ID, v02.f52464c);
        bundle2.putString("name", v02.f52462a);
        bundle2.putString("referrer_name", v02.f52463b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                ((Application) ((Zg.a) this.f23736b).f19319b).unregisterActivityLifecycleCallbacks(this);
                if (bundle != null) {
                    c.f16992d = 0L;
                    c.f16994f = "App started with saved state";
                    c.f16993e = 0L;
                    c.f16995g = "App started with saved state";
                    break;
                }
                break;
            case 1:
                Intent intent = activity.getIntent();
                if (intent != null) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f23736b;
                    Bundle bundle2 = null;
                    try {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("google.message_id");
                            if (string == null) {
                                string = extras.getString("message_id");
                            }
                            if (!TextUtils.isEmpty(string)) {
                                if (arrayDeque.contains(string)) {
                                    break;
                                } else {
                                    arrayDeque.add(string);
                                }
                            }
                            bundle2 = extras.getBundle("gcm.n.analytics_data");
                        }
                    } catch (RuntimeException e10) {
                        Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e10);
                    }
                    if (bundle2 == null ? false : "1".equals(bundle2.getString("google.c.a.e"))) {
                        if (bundle2 != null) {
                            if ("1".equals(bundle2.getString("google.c.a.tc"))) {
                                AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.d().get(AnalyticsConnector.class);
                                Log.isLoggable("FirebaseMessaging", 3);
                                if (analyticsConnector != null) {
                                    String string2 = bundle2.getString("google.c.a.c_id");
                                    analyticsConnector.setUserProperty(AppMeasurement.FCM_ORIGIN, "_ln", string2);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("source", "Firebase");
                                    bundle3.putString(Constants.MEDIUM, RemoteMessageConst.NOTIFICATION);
                                    bundle3.putString("campaign", string2);
                                    analyticsConnector.logEvent(AppMeasurement.FCM_ORIGIN, "_cmp", bundle3);
                                } else {
                                    Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                                }
                            } else {
                                Log.isLoggable("FirebaseMessaging", 3);
                            }
                        }
                        A0.E(bundle2, "_no");
                        break;
                    }
                }
                break;
            default:
                i(zzdd.f(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                break;
            case 1:
                break;
            default:
                j(zzdd.f(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                break;
            case 1:
                break;
            default:
                k(zzdd.f(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                break;
            case 1:
                break;
            default:
                l(zzdd.f(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                Intrinsics.d(outState, "outState");
                break;
            case 1:
                break;
            default:
                m(zzdd.f(activity), outState);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f23735a) {
            case 0:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    public C1604a() {
        this.f23735a = 1;
        this.f23736b = new ArrayDeque(10);
    }
}
