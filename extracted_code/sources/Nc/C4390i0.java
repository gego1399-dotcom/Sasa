package nc;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import ch.C1604a;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.AbstractC2170f5;
import com.google.android.gms.internal.measurement.AbstractC2319u5;
import com.google.android.gms.internal.measurement.AbstractC2339w5;
import com.google.android.gms.internal.measurement.C2230l5;
import com.google.android.gms.internal.measurement.C2309t5;
import com.google.android.gms.internal.measurement.C2369z5;
import com.google.android.gms.internal.measurement.G5;
import com.google.android.gms.internal.measurement.J5;
import com.google.android.gms.internal.measurement.zzdb;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: nc.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4390i0 implements InterfaceC4409p0 {

    /* renamed from: G, reason: collision with root package name */
    public static volatile C4390i0 f52661G;

    /* renamed from: A, reason: collision with root package name */
    public volatile boolean f52662A;

    /* renamed from: B, reason: collision with root package name */
    public int f52663B;

    /* renamed from: C, reason: collision with root package name */
    public int f52664C;

    /* renamed from: E, reason: collision with root package name */
    public final long f52666E;

    /* renamed from: F, reason: collision with root package name */
    public final long f52667F;

    /* renamed from: b, reason: collision with root package name */
    public final Context f52668b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f52669c;

    /* renamed from: d, reason: collision with root package name */
    public final W4.f f52670d;

    /* renamed from: e, reason: collision with root package name */
    public final C4380f f52671e;

    /* renamed from: f, reason: collision with root package name */
    public final Z f52672f;

    /* renamed from: g, reason: collision with root package name */
    public final S f52673g;

    /* renamed from: h, reason: collision with root package name */
    public final C4384g0 f52674h;

    /* renamed from: i, reason: collision with root package name */
    public final q1 f52675i;

    /* renamed from: j, reason: collision with root package name */
    public final K1 f52676j;

    /* renamed from: k, reason: collision with root package name */
    public final C4364L f52677k;

    /* renamed from: l, reason: collision with root package name */
    public final Clock f52678l;
    public final Y0 m;
    public final O0 n;

    /* renamed from: o, reason: collision with root package name */
    public final r f52679o;

    /* renamed from: p, reason: collision with root package name */
    public final R0 f52680p;

    /* renamed from: q, reason: collision with root package name */
    public final String f52681q;

    /* renamed from: r, reason: collision with root package name */
    public C4363K f52682r;

    /* renamed from: s, reason: collision with root package name */
    public C4394j1 f52683s;

    /* renamed from: t, reason: collision with root package name */
    public C4404n f52684t;
    public C4360H u;

    /* renamed from: v, reason: collision with root package name */
    public S0 f52685v;

    /* renamed from: x, reason: collision with root package name */
    public Boolean f52687x;

    /* renamed from: y, reason: collision with root package name */
    public long f52688y;

    /* renamed from: z, reason: collision with root package name */
    public volatile Boolean f52689z;

    /* renamed from: w, reason: collision with root package name */
    public boolean f52686w = false;

    /* renamed from: D, reason: collision with root package name */
    public final AtomicInteger f52665D = new AtomicInteger(0);

    public C4390i0(C4428z0 c4428z0) {
        Context context;
        boolean z5 = false;
        Preconditions.checkNotNull(c4428z0);
        Context context2 = c4428z0.f53001a;
        W4.f fVar = new W4.f(15);
        this.f52670d = fVar;
        AbstractC4418u0.f52855j = fVar;
        this.f52668b = context2;
        this.f52669c = c4428z0.f53005e;
        this.f52689z = c4428z0.f53002b;
        this.f52681q = c4428z0.f53008h;
        boolean z6 = true;
        this.f52662A = true;
        int i10 = 2;
        if (G5.f29687b == null && context2 != null) {
            Object obj = G5.f29686a;
            synchronized (obj) {
                try {
                    if (G5.f29687b == null) {
                        synchronized (obj) {
                            C2309t5 c2309t5 = G5.f29687b;
                            Context applicationContext = context2.getApplicationContext();
                            if (applicationContext == null) {
                                applicationContext = context2;
                            }
                            if (c2309t5 != null) {
                                if (c2309t5.f30431a != applicationContext) {
                                }
                            }
                            if (c2309t5 != null) {
                                AbstractC2319u5.a();
                                J5.a();
                            }
                            G5.f29687b = new C2309t5(applicationContext, Vb.c.K(new A5(applicationContext, i10)));
                            G5.f29688c.incrementAndGet();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                } finally {
                }
            }
        }
        this.f52678l = DefaultClock.getInstance();
        Api api = AbstractC2170f5.f30201a;
        new C2230l5(context2, AbstractC2170f5.f30201a, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS).doRead(TaskApiCall.builder().run(new Rh.J(10, "com.google.android.gms.measurement#".concat(String.valueOf(context2.getPackageName())), new String[0], z5)).build());
        AtomicReference atomicReference = C2369z5.f30520k;
        if (atomicReference.get() == null) {
            try {
                context = context2.getApplicationContext();
            } catch (NullPointerException unused) {
                C2369z5.b();
                AbstractC2339w5.e(Level.WARNING, (Executor) C2369z5.m.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                context = null;
            }
            if (context != null) {
                while (!atomicReference.compareAndSet(null, context) && atomicReference.get() == null) {
                }
            }
        }
        Long l10 = c4428z0.f53006f;
        this.f52666E = l10 != null ? l10.longValue() : this.f52678l.currentTimeMillis();
        Long l11 = c4428z0.f53007g;
        this.f52667F = l11 != null ? l11.longValue() : this.f52678l.elapsedRealtime();
        C4380f c4380f = new C4380f(this);
        c4380f.f52612e = C4374d.f52597b;
        this.f52671e = c4380f;
        Z z10 = new Z(this);
        z10.E();
        this.f52672f = z10;
        S s6 = new S(this);
        s6.E();
        this.f52673g = s6;
        K1 k12 = new K1(this);
        k12.E();
        this.f52676j = k12;
        this.f52677k = new C4364L(new C4426y0(c4428z0, this));
        this.f52679o = new r(this);
        Y0 y02 = new Y0(this);
        y02.D();
        this.m = y02;
        O0 o02 = new O0(this);
        o02.D();
        this.n = o02;
        q1 q1Var = new q1(this);
        q1Var.D();
        this.f52675i = q1Var;
        R0 r02 = new R0(this);
        r02.E();
        this.f52680p = r02;
        C4384g0 c4384g0 = new C4384g0(this);
        c4384g0.E();
        this.f52674h = c4384g0;
        zzdb zzdbVar = c4428z0.f53004d;
        if (zzdbVar != null && zzdbVar.f30536b != 0) {
            z6 = false;
        }
        if (this.f52668b.getApplicationContext() instanceof Application) {
            l(o02);
            if (((C4390i0) o02.f50144b).f52668b.getApplicationContext() instanceof Application) {
                Application application = (Application) ((C4390i0) o02.f50144b).f52668b.getApplicationContext();
                if (o02.f52400d == null) {
                    o02.f52400d = new C1604a(i10, o02);
                }
                if (z6) {
                    application.unregisterActivityLifecycleCallbacks(o02.f52400d);
                    application.registerActivityLifecycleCallbacks(o02.f52400d);
                    S s10 = ((C4390i0) o02.f50144b).f52673g;
                    m(s10);
                    s10.f52434o.b("Registered activity lifecycle callback");
                }
            }
        } else {
            m(s6);
            s6.f52431j.b("Application context is not an Application");
        }
        c4384g0.K(new Eb.h(8, this, c4428z0, z5));
    }

    public static final void j(AbstractC4423x abstractC4423x) {
        if (abstractC4423x == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void k(ji.y yVar) {
        if (yVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void l(AbstractC4354B abstractC4354B) {
        if (abstractC4354B == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC4354B.f52248c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC4354B.getClass())));
        }
    }

    public static final void m(AbstractC4407o0 abstractC4407o0) {
        if (abstractC4407o0 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC4407o0.f52767c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC4407o0.getClass())));
        }
    }

    public static C4390i0 s(Context context, zzdb zzdbVar, Long l10, Long l11) {
        Bundle bundle;
        if (zzdbVar != null) {
            Bundle bundle2 = zzdbVar.f30538d;
            zzdbVar = new zzdb(zzdbVar.f30535a, zzdbVar.f30536b, zzdbVar.f30537c, bundle2, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f52661G == null) {
            synchronized (C4390i0.class) {
                try {
                    if (f52661G == null) {
                        f52661G = new C4390i0(new C4428z0(context, zzdbVar, l10, l11));
                    }
                } finally {
                }
            }
        } else if (zzdbVar != null && (bundle = zzdbVar.f30538d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(f52661G);
            f52661G.f52689z = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(f52661G);
        return f52661G;
    }

    @Override // nc.InterfaceC4409p0
    public final W4.f a() {
        return this.f52670d;
    }

    @Override // nc.InterfaceC4409p0
    public final S b() {
        S s6 = this.f52673g;
        m(s6);
        return s6;
    }

    @Override // nc.InterfaceC4409p0
    public final C4384g0 c() {
        C4384g0 c4384g0 = this.f52674h;
        m(c4384g0);
        return c4384g0;
    }

    @Override // nc.InterfaceC4409p0
    public final Context d() {
        return this.f52668b;
    }

    @Override // nc.InterfaceC4409p0
    public final Clock e() {
        return this.f52678l;
    }

    public final boolean f() {
        return g() == 0;
    }

    public final int g() {
        C4384g0 c4384g0 = this.f52674h;
        m(c4384g0);
        c4384g0.B();
        C4380f c4380f = this.f52671e;
        if (c4380f.P()) {
            return 1;
        }
        m(c4384g0);
        c4384g0.B();
        if (!this.f52662A) {
            return 8;
        }
        Z z5 = this.f52672f;
        k(z5);
        z5.B();
        Boolean valueOf = z5.F().contains("measurement_enabled") ? Boolean.valueOf(z5.F().getBoolean("measurement_enabled", true)) : null;
        if (valueOf != null) {
            return valueOf.booleanValue() ? 0 : 3;
        }
        W4.f fVar = ((C4390i0) c4380f.f50144b).f52670d;
        Boolean O6 = c4380f.O("firebase_analytics_collection_enabled");
        return O6 != null ? O6.booleanValue() ? 0 : 4 : (this.f52689z == null || this.f52689z.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r1.enabled != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h() {
        /*
            r7 = this;
            boolean r0 = r7.f52686w
            if (r0 == 0) goto La5
            nc.g0 r0 = r7.f52674h
            m(r0)
            r0.B()
            java.lang.Boolean r0 = r7.f52687x
            com.google.android.gms.common.util.Clock r1 = r7.f52678l
            if (r0 == 0) goto L31
            long r2 = r7.f52688y
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L31
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L9e
            long r2 = r1.elapsedRealtime()
            long r4 = r7.f52688y
            long r2 = r2 - r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L9e
        L31:
            long r0 = r1.elapsedRealtime()
            r7.f52688y = r0
            nc.K1 r0 = r7.f52676j
            k(r0)
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r0.d0(r1)
            r2 = 0
            if (r1 == 0) goto L84
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r0.d0(r1)
            if (r1 == 0) goto L84
            android.content.Context r1 = r7.f52668b
            com.google.android.gms.common.wrappers.PackageManagerWrapper r3 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r1)
            boolean r3 = r3.isCallerInstantApp()
            r4 = 1
            if (r3 != 0) goto L83
            nc.f r3 = r7.f52671e
            boolean r3 = r3.E()
            if (r3 != 0) goto L83
            boolean r3 = nc.K1.v0(r1)
            if (r3 == 0) goto L84
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r1)
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementJobService"
            android.content.pm.PackageManager r5 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r5 != 0) goto L74
            goto L84
        L74:
            android.content.ComponentName r6 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L84
            r6.<init>(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L84
            android.content.pm.ServiceInfo r1 = r5.getServiceInfo(r6, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r1 == 0) goto L84
            boolean r1 = r1.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L84
            if (r1 == 0) goto L84
        L83:
            r2 = r4
        L84:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r7.f52687x = r1
            if (r2 == 0) goto L9e
            nc.H r1 = r7.r()
            java.lang.String r1 = r1.I()
            boolean r0 = r0.H(r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.f52687x = r0
        L9e:
            java.lang.Boolean r0 = r7.f52687x
            boolean r0 = r0.booleanValue()
            return r0
        La5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4390i0.h():boolean");
    }

    public final void i(int i10, Throwable th2, byte[] bArr) {
        S s6;
        S s10;
        int i11 = i10;
        S s11 = this.f52673g;
        if (i11 != 200 && i11 != 204) {
            if (i11 == 304) {
                i11 = 304;
            }
            m(s11);
            s11.f52431j.d(Integer.valueOf(i11), th2, "Network Request for Deferred Deep Link failed. response, exception");
        }
        if (th2 == null) {
            Z z5 = this.f52672f;
            k(z5);
            z5.u.b(true);
            if (bArr == null || bArr.length == 0) {
                m(s11);
                s11.n.b("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString(Constants.DEEPLINK, "");
                if (TextUtils.isEmpty(optString)) {
                    m(s11);
                    s11.n.b("Deferred Deep Link is empty.");
                    return;
                }
                String optString2 = jSONObject.optString("gclid", "");
                String optString3 = jSONObject.optString("gbraid", "");
                String optString4 = jSONObject.optString("gad_source", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                K1 k12 = this.f52676j;
                k(k12);
                C4390i0 c4390i0 = (C4390i0) k12.f50144b;
                if (TextUtils.isEmpty(optString)) {
                    s10 = s11;
                } else {
                    Context context = c4390i0.f52668b;
                    s10 = s11;
                    try {
                        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0);
                        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(optString3)) {
                                bundle.putString("gbraid", optString3);
                            }
                            if (!TextUtils.isEmpty(optString4)) {
                                bundle.putString("gad_source", optString4);
                            }
                            bundle.putString("gclid", optString2);
                            bundle.putString("_cis", "ddp");
                            this.n.I("auto", "_cmp", bundle);
                            if (TextUtils.isEmpty(optString)) {
                                return;
                            }
                            try {
                                SharedPreferences.Editor edit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                edit.putString(Constants.DEEPLINK, optString);
                                edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                                if (edit.commit()) {
                                    Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                    Context context2 = c4390i0.f52668b;
                                    if (Build.VERSION.SDK_INT < 34) {
                                        context2.sendBroadcast(intent);
                                        return;
                                    } else {
                                        context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                        return;
                                    }
                                }
                                return;
                            } catch (RuntimeException e10) {
                                S s12 = ((C4390i0) k12.f50144b).f52673g;
                                m(s12);
                                s12.f52428g.c(e10, "Failed to persist Deferred Deep Link. exception");
                                return;
                            }
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        s6 = s10;
                        m(s6);
                        s6.f52428g.c(e, "Failed to parse the Deferred Deep Link response. exception");
                        return;
                    }
                }
                m(s10);
                s6 = s10;
                try {
                    s6.f52431j.e("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                    return;
                } catch (JSONException e12) {
                    e = e12;
                    m(s6);
                    s6.f52428g.c(e, "Failed to parse the Deferred Deep Link response. exception");
                    return;
                }
            } catch (JSONException e13) {
                e = e13;
                s6 = s11;
            }
        }
        m(s11);
        s11.f52431j.d(Integer.valueOf(i11), th2, "Network Request for Deferred Deep Link failed. response, exception");
    }

    public final C4364L n() {
        return this.f52677k;
    }

    public final C4363K o() {
        l(this.f52682r);
        return this.f52682r;
    }

    public final C4394j1 p() {
        l(this.f52683s);
        return this.f52683s;
    }

    public final C4404n q() {
        m(this.f52684t);
        return this.f52684t;
    }

    public final C4360H r() {
        l(this.u);
        return this.u;
    }
}
