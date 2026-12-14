package nc;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.SparseArray;
import ch.C1604a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzoh;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;
import com.google.android.recaptcha.internal.I7;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import d4.C2862a;
import dc.RunnableC2926o0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class O0 extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public C1604a f52400d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC4422w0 f52401e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArraySet f52402f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f52403g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f52404h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f52405i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f52406j;

    /* renamed from: k, reason: collision with root package name */
    public int f52407k;

    /* renamed from: l, reason: collision with root package name */
    public B0 f52408l;
    public B0 m;
    public PriorityQueue n;

    /* renamed from: o, reason: collision with root package name */
    public C4416t0 f52409o;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicLong f52410p;

    /* renamed from: q, reason: collision with root package name */
    public long f52411q;

    /* renamed from: r, reason: collision with root package name */
    public final C4426y0 f52412r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f52413s;

    /* renamed from: t, reason: collision with root package name */
    public B0 f52414t;
    public N0 u;

    /* renamed from: v, reason: collision with root package name */
    public E0 f52415v;

    /* renamed from: w, reason: collision with root package name */
    public final J0 f52416w;

    public O0(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52402f = new CopyOnWriteArraySet();
        this.f52405i = new Object();
        this.f52406j = false;
        this.f52407k = 1;
        this.f52413s = true;
        this.f52416w = new J0(0, this);
        this.f52404h = new AtomicReference();
        this.f52409o = C4416t0.f52833c;
        this.f52411q = -1L;
        this.f52410p = new AtomicLong(0L);
        this.f52412r = new C4426y0(c4390i0);
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return false;
    }

    public final void F(String str, String str2, Bundle bundle) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        G(str, str2, bundle, true, true, c4390i0.f52678l.currentTimeMillis(), c4390i0.f52671e.M(null, AbstractC4427z.f52956e1) ? c4390i0.f52678l.elapsedRealtime() : 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        if (r7 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        if (r8 > 500) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(java.lang.String r20, java.lang.String r21, android.os.Bundle r22, boolean r23, boolean r24, long r25, long r27) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.O0.G(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0437  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H() {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.O0.H():void");
    }

    public final void I(String str, String str2, Bundle bundle) {
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        J(c4390i0.f52678l.currentTimeMillis(), c4390i0.f52671e.M(null, AbstractC4427z.f52956e1) ? c4390i0.f52678l.elapsedRealtime() : 0L, bundle, str, str2);
    }

    public final void J(long j10, long j11, Bundle bundle, String str, String str2) {
        B();
        boolean z5 = true;
        if (this.f52401e != null && !K1.e0(str2)) {
            z5 = false;
        }
        K(str, str2, j10, j11, bundle, true, z5, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K(java.lang.String r27, java.lang.String r28, long r29, long r31, android.os.Bundle r33, boolean r34, boolean r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 1250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.O0.K(java.lang.String, java.lang.String, long, long, android.os.Bundle, boolean, boolean, boolean):void");
    }

    public final void L(String str, String str2, Object obj, boolean z5, long j10) {
        int i10;
        int length;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (z5) {
            K1 k12 = c4390i0.f52676j;
            C4390i0.k(k12);
            i10 = k12.J0(str2);
        } else {
            K1 k13 = c4390i0.f52676j;
            C4390i0.k(k13);
            if (k13.D0("user property", str2)) {
                if (k13.F0("user property", AbstractC4418u0.f52853h, null, str2)) {
                    ((C4390i0) k13.f50144b).getClass();
                    if (k13.G0(24, "user property", str2)) {
                        i10 = 0;
                    }
                } else {
                    i10 = 15;
                }
            }
            i10 = 6;
        }
        J0 j02 = this.f52416w;
        if (i10 != 0) {
            C4390i0.k(c4390i0.f52676j);
            String I10 = K1.I(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            C4390i0.k(c4390i0.f52676j);
            K1.T(j02, null, i10, "_ev", I10, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new G0(this, str3, str2, null, j10));
            return;
        }
        K1 k14 = c4390i0.f52676j;
        C4390i0.k(k14);
        int Q7 = k14.Q(obj, str2);
        if (Q7 != 0) {
            C4390i0.k(k14);
            String I11 = K1.I(24, str2, true);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            C4390i0.k(c4390i0.f52676j);
            K1.T(j02, null, Q7, "_ev", I11, length);
            return;
        }
        C4390i0.k(k14);
        Object R5 = k14.R(obj, str2);
        if (R5 != null) {
            C4384g0 c4384g02 = c4390i0.f52674h;
            C4390i0.m(c4384g02);
            c4384g02.K(new G0(this, str3, str2, R5, j10));
        }
    }

    public final void M(long j10, Object obj, String str, String str2) {
        String str3;
        boolean I10;
        Object obj2 = obj;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        B();
        C();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (obj2 instanceof String) {
                String str5 = (String) obj2;
                if (!TextUtils.isEmpty(str5)) {
                    long j11 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    obj2 = Long.valueOf(j11);
                    Z z5 = c4390i0.f52672f;
                    C4390i0.k(z5);
                    z5.n.d(j11 == 1 ? "true" : "false");
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52434o.d("non_personalized_ads(_npa)", obj2, "Setting user property(FE)");
                    str3 = str4;
                }
            }
            if (obj2 == null) {
                Z z6 = c4390i0.f52672f;
                C4390i0.k(z6);
                z6.n.d("unset");
            } else {
                str4 = str2;
            }
            S s62 = c4390i0.f52673g;
            C4390i0.m(s62);
            s62.f52434o.d("non_personalized_ads(_npa)", obj2, "Setting user property(FE)");
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj3 = obj2;
        if (!c4390i0.f()) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52434o.b("User property not set since app measurement is disabled");
            return;
        }
        if (c4390i0.h()) {
            zzpl zzplVar = new zzpl(j10, obj3, str3, str);
            C4394j1 p10 = c4390i0.p();
            p10.B();
            p10.C();
            p10.N();
            C4363K o3 = ((C4390i0) p10.f50144b).o();
            o3.getClass();
            Parcel obtain = Parcel.obtain();
            Fb.r.c(zzplVar, obtain);
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            if (marshall.length > 131072) {
                S s11 = ((C4390i0) o3.f50144b).f52673g;
                C4390i0.m(s11);
                s11.f52429h.b("User property too long for local database. Sending directly to service");
                I10 = false;
            } else {
                I10 = o3.I(1, marshall);
            }
            p10.P(new RunnableC4373c1(p10, p10.R(true), I10, zzplVar, 0));
        }
    }

    public final void N() {
        B();
        C();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (c4390i0.h()) {
            C4380f c4380f = c4390i0.f52671e;
            ((C4390i0) c4380f.f50144b).getClass();
            Boolean O6 = c4380f.O("google_analytics_deferred_deep_link_enabled");
            if (O6 != null && O6.booleanValue()) {
                S s6 = c4390i0.f52673g;
                C4390i0.m(s6);
                s6.n.b("Deferred Deep Link feature enabled.");
                C4384g0 c4384g0 = c4390i0.f52674h;
                C4390i0.m(c4384g0);
                c4384g0.K(new A0(this, 2));
            }
            C4394j1 p10 = c4390i0.p();
            p10.B();
            p10.C();
            zzr R5 = p10.R(true);
            p10.N();
            C4390i0 c4390i02 = (C4390i0) p10.f50144b;
            c4390i02.f52671e.M(null, AbstractC4427z.f52937W0);
            c4390i02.o().I(3, new byte[0]);
            p10.P(new Eb.h(10, p10, R5, false));
            this.f52413s = false;
            Z z5 = c4390i0.f52672f;
            C4390i0.k(z5);
            z5.B();
            String string = z5.F().getString("previous_os_version", null);
            ((C4390i0) z5.f50144b).q().D();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = z5.F().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            c4390i0.q().D();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            I("auto", "_ou", bundle);
        }
    }

    public final void O(InterfaceC4422w0 interfaceC4422w0) {
        InterfaceC4422w0 interfaceC4422w02;
        B();
        C();
        if (interfaceC4422w0 != null && interfaceC4422w0 != (interfaceC4422w02 = this.f52401e)) {
            Preconditions.checkState(interfaceC4422w02 == null, "EventInterceptor already set.");
        }
        this.f52401e = interfaceC4422w0;
    }

    public final void P(InterfaceC4424x0 interfaceC4424x0) {
        C();
        Preconditions.checkNotNull(interfaceC4424x0);
        if (this.f52402f.add(interfaceC4424x0)) {
            return;
        }
        S s6 = ((C4390i0) this.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52431j.b("OnEventListener already registered");
    }

    public final void Q(InterfaceC4424x0 interfaceC4424x0) {
        C();
        Preconditions.checkNotNull(interfaceC4424x0);
        if (this.f52402f.remove(interfaceC4424x0)) {
            return;
        }
        S s6 = ((C4390i0) this.f50144b).f52673g;
        C4390i0.m(s6);
        s6.f52431j.b("OnEventListener had not been registered");
    }

    public final void R(Bundle bundle, long j10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(HiAnalyticsConstant.BI_KEY_APP_ID))) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.b("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(HiAnalyticsConstant.BI_KEY_APP_ID);
        Preconditions.checkNotNull(bundle2);
        AbstractC4420v0.b(bundle2, HiAnalyticsConstant.BI_KEY_APP_ID, String.class, null);
        AbstractC4420v0.b(bundle2, "origin", String.class, null);
        AbstractC4420v0.b(bundle2, "name", String.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.VALUE, Object.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        AbstractC4420v0.b(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get(AppMeasurementSdk.ConditionalUserProperty.VALUE));
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        K1 k12 = c4390i0.f52676j;
        C4364L c4364l = c4390i0.f52677k;
        S s10 = c4390i0.f52673g;
        C4390i0.k(k12);
        if (k12.J0(string) != 0) {
            C4390i0.m(s10);
            s10.f52428g.c(c4364l.c(string), "Invalid conditional user property name");
            return;
        }
        C4390i0.k(k12);
        if (k12.Q(obj, string) != 0) {
            C4390i0.m(s10);
            s10.f52428g.d(c4364l.c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object R5 = k12.R(obj, string);
        if (R5 == null) {
            C4390i0.m(s10);
            s10.f52428g.d(c4364l.c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        AbstractC4420v0.a(bundle2, R5);
        long j11 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME)) && (j11 > 15552000000L || j11 < 1)) {
            C4390i0.m(s10);
            s10.f52428g.d(c4364l.c(string), Long.valueOf(j11), "Invalid conditional user property timeout");
            return;
        }
        long j12 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        if (j12 > 15552000000L || j12 < 1) {
            C4390i0.m(s10);
            s10.f52428g.d(c4364l.c(string), Long.valueOf(j12), "Invalid conditional user property time to live");
        } else {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new I0(this, bundle2, 0));
        }
    }

    public final void S(String str, String str2, Bundle bundle) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        long currentTimeMillis = c4390i0.f52678l.currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, currentTimeMillis);
        if (str2 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str2);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new I0(this, bundle2, 1));
    }

    public final String T() {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        try {
            return AbstractC4418u0.b(c4390i0.f52668b, c4390i0.f52681q);
        } catch (IllegalStateException e10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(e10, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void U(C4416t0 c4416t0, long j10, boolean z5) {
        int i10 = c4416t0.f52835b;
        B();
        C();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Z z6 = c4390i0.f52672f;
        S s6 = c4390i0.f52673g;
        C4390i0.k(z6);
        C4416t0 I10 = z6.I();
        if (j10 <= this.f52411q && C4416t0.l(I10.f52835b, i10)) {
            C4390i0.m(s6);
            s6.m.c(c4416t0, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        Z z10 = c4390i0.f52672f;
        C4390i0.k(z10);
        z10.B();
        if (!C4416t0.l(i10, z10.F().getInt("consent_source", 100))) {
            C4390i0.m(s6);
            s6.m.c(Integer.valueOf(i10), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor edit = z10.F().edit();
        edit.putString("consent_settings", c4416t0.g());
        edit.putInt("consent_source", i10);
        edit.apply();
        C4390i0.m(s6);
        s6.f52434o.c(c4416t0, "Setting storage consent(FE)");
        this.f52411q = j10;
        if (c4390i0.p().L()) {
            C4394j1 p10 = c4390i0.p();
            p10.B();
            p10.C();
            p10.P(new RunnableC4388h1(p10, 2));
        } else {
            C4394j1 p11 = c4390i0.p();
            p11.B();
            p11.C();
            if (p11.K()) {
                p11.P(new RunnableC4376d1(p11, p11.R(false)));
            }
        }
        if (z5) {
            c4390i0.p().F(new AtomicReference());
        }
    }

    public final void V(Boolean bool, boolean z5) {
        B();
        C();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.n.c(bool, "Setting app measurement enabled (FE)");
        Z z6 = c4390i0.f52672f;
        C4390i0.k(z6);
        z6.B();
        SharedPreferences.Editor edit = z6.F().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
        if (z5) {
            z6.B();
            SharedPreferences.Editor edit2 = z6.F().edit();
            if (bool != null) {
                edit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit2.remove("measurement_enabled_from_api");
            }
            edit2.apply();
        }
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        if (c4390i0.f52662A || !(bool == null || bool.booleanValue())) {
            W();
        }
    }

    public final void W() {
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        Z z5 = c4390i0.f52672f;
        S s6 = c4390i0.f52673g;
        Clock clock = c4390i0.f52678l;
        C4390i0.k(z5);
        String c2 = z5.n.c();
        if (c2 != null) {
            if ("unset".equals(c2)) {
                M(clock.currentTimeMillis(), null, "app", "_npa");
            } else {
                M(clock.currentTimeMillis(), Long.valueOf(true != "true".equals(c2) ? 0L : 1L), "app", "_npa");
            }
        }
        if (!c4390i0.f() || !this.f52413s) {
            C4390i0.m(s6);
            s6.n.b("Updating Scion state (FE)");
            C4394j1 p10 = c4390i0.p();
            p10.B();
            p10.C();
            p10.P(new RunnableC4376d1(p10, p10.R(true), 2));
            return;
        }
        C4390i0.m(s6);
        s6.n.b("Recording app launch after enabling measurement for the first time (FE)");
        N();
        q1 q1Var = c4390i0.f52675i;
        C4390i0.l(q1Var);
        q1Var.f52793f.p();
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new A0(this, 1));
    }

    public final void X() {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (!(c4390i0.f52668b.getApplicationContext() instanceof Application) || this.f52400d == null) {
            return;
        }
        ((Application) c4390i0.f52668b.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f52400d);
    }

    public final Boolean Y() {
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        return (Boolean) c4384g0.L(atomicReference, 15000L, "boolean test flag value", new H0(this, atomicReference, 0));
    }

    public final String Z() {
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        return (String) c4384g0.L(atomicReference, 15000L, "String test flag value", new H0(this, atomicReference, 1));
    }

    public final Long a0() {
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        return (Long) c4384g0.L(atomicReference, 15000L, "long test flag value", new H0(this, atomicReference, 2));
    }

    public final Integer b0() {
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        return (Integer) c4384g0.L(atomicReference, 15000L, "int test flag value", new H0(this, atomicReference, 3));
    }

    public final Double c0() {
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        return (Double) c4384g0.L(atomicReference, 15000L, "double test flag value", new H0(this, atomicReference, 4));
    }

    public final void d0(Bundle bundle, int i10, long j10) {
        Boolean bool;
        String str;
        EnumC4411q0 enumC4411q0;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C();
        C4416t0 c4416t0 = C4416t0.f52833c;
        EnumC4414s0[] enumC4414s0Arr = EnumC4412r0.STORAGE.f52802a;
        int length = enumC4414s0Arr.length;
        int i11 = 0;
        while (true) {
            bool = null;
            if (i11 >= length) {
                str = null;
                break;
            }
            String str2 = enumC4414s0Arr[i11].f52819a;
            if (bundle.containsKey(str2) && (str = bundle.getString(str2)) != null) {
                if ((str.equals("granted") ? Boolean.TRUE : str.equals("denied") ? Boolean.FALSE : null) == null) {
                    break;
                }
            }
            i11++;
        }
        if (str != null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52433l.c(str, "Ignoring invalid consent setting");
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52433l.b("Valid consent values are 'granted', 'denied'");
        }
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        boolean H4 = c4384g0.H();
        C4416t0 b7 = C4416t0.b(i10, bundle);
        Iterator it = b7.f52834a.values().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            enumC4411q0 = EnumC4411q0.UNINITIALIZED;
            if (!hasNext) {
                break;
            } else if (((EnumC4411q0) it.next()) != enumC4411q0) {
                f0(b7, H4);
                break;
            }
        }
        C4401m c2 = C4401m.c(i10, bundle);
        Iterator it2 = c2.f52746e.values().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((EnumC4411q0) it2.next()) != enumC4411q0) {
                e0(c2, H4);
                break;
            }
        }
        if (bundle != null) {
            int ordinal = C4416t0.d(bundle.getString("ad_personalization")).ordinal();
            if (ordinal == 2) {
                bool = Boolean.FALSE;
            } else if (ordinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str3 = i10 == -30 ? "tcf" : "app";
            if (H4) {
                M(j10, bool.toString(), str3, "allow_personalized_ads");
            } else {
                L(str3, "allow_personalized_ads", bool.toString(), false, j10);
            }
        }
    }

    public final void e0(C4401m c4401m, boolean z5) {
        RunnableC2926o0 runnableC2926o0 = new RunnableC2926o0(16, this, c4401m);
        if (z5) {
            B();
            runnableC2926o0.run();
        } else {
            C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(runnableC2926o0);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:75:0x0115
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void f0(nc.C4416t0 r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.O0.f0(nc.t0, boolean):void");
    }

    public final void g0() {
        C2117a2.a();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4380f c4380f = c4390i0.f52671e;
        C4384g0 c4384g0 = c4390i0.f52674h;
        S s6 = c4390i0.f52673g;
        if (c4380f.M(null, AbstractC4427z.f52924P0)) {
            C4390i0.m(c4384g0);
            if (c4384g0.H()) {
                C4390i0.m(s6);
                s6.f52428g.b("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (W4.f.k()) {
                C4390i0.m(s6);
                s6.f52428g.b("Cannot get trigger URIs from main thread");
                return;
            }
            C();
            C4390i0.m(s6);
            s6.f52434o.b("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            C4390i0.m(c4384g0);
            c4384g0.L(atomicReference, 10000L, "get trigger URIs", new H0(this, atomicReference, 5));
            final List list = (List) atomicReference.get();
            if (list == null) {
                C4390i0.m(s6);
                s6.f52430i.b("Timed out waiting for get trigger URIs");
            } else {
                C4390i0.m(c4384g0);
                c4384g0.K(new Runnable() { // from class: nc.L0
                    @Override // java.lang.Runnable
                    public final void run() {
                        O0 o02 = O0.this;
                        o02.B();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        Z z5 = ((C4390i0) o02.f50144b).f52672f;
                        C4390i0.k(z5);
                        SparseArray H4 = z5.H();
                        for (zzoh zzohVar : list) {
                            int i10 = zzohVar.f30828c;
                            if (!H4.contains(i10) || ((Long) H4.get(i10)).longValue() < zzohVar.f30827b) {
                                o02.h0().add(zzohVar);
                            }
                        }
                        o02.i0();
                    }
                });
            }
        }
    }

    public final PriorityQueue h0() {
        if (this.n == null) {
            this.n = new PriorityQueue(Comparator.comparing(M0.f52384a, C1.g.f2229c));
        }
        return this.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        zzoh zzohVar;
        B();
        if (h0().isEmpty() || this.f52406j || (zzohVar = (zzoh) h0().poll()) == null) {
            return;
        }
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        K1 k12 = c4390i0.f52676j;
        C4390i0.k(k12);
        if (k12.f52373g == null) {
            k12.f52373g = C2862a.b(((C4390i0) k12.f50144b).f52668b);
        }
        C2862a c2862a = k12.f52373g;
        if (c2862a != null) {
            this.f52406j = true;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            Kl.b bVar = s6.f52434o;
            String str = zzohVar.f30826a;
            bVar.c(str, "Registering trigger URI");
            ListenableFuture f6 = c2862a.f(Uri.parse(str));
            if (f6 != null) {
                f6.z(new md.K((int) (0 == true ? 1 : 0), (Object) f6, (Object) new I7(this, zzohVar, false)), new N1.d(3, this));
            } else {
                this.f52406j = false;
                h0().add(zzohVar);
            }
        }
    }

    public final void j0(C4416t0 c4416t0) {
        B();
        boolean z5 = (c4416t0.i(EnumC4414s0.ANALYTICS_STORAGE) && c4416t0.i(EnumC4414s0.AD_STORAGE)) || ((C4390i0) this.f50144b).p().K();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
        if (z5 != c4390i0.f52662A) {
            C4384g0 c4384g02 = c4390i0.f52674h;
            C4390i0.m(c4384g02);
            c4384g02.B();
            c4390i0.f52662A = z5;
            Z z6 = ((C4390i0) this.f50144b).f52672f;
            C4390i0.k(z6);
            z6.B();
            Boolean valueOf = z6.F().contains("measurement_enabled_from_api") ? Boolean.valueOf(z6.F().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z5 || valueOf == null || valueOf.booleanValue()) {
                V(Boolean.valueOf(z5), false);
            }
        }
    }
}
