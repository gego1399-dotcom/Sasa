package dc;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.recaptcha.internal.I7;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: dc.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2921m extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public boolean f42161c;

    /* renamed from: d, reason: collision with root package name */
    public final C2917k f42162d;

    /* renamed from: e, reason: collision with root package name */
    public final C2882A f42163e;

    /* renamed from: f, reason: collision with root package name */
    public final C2946z f42164f;

    /* renamed from: g, reason: collision with root package name */
    public final C2913i f42165g;

    /* renamed from: h, reason: collision with root package name */
    public final long f42166h;

    /* renamed from: i, reason: collision with root package name */
    public final C2923n f42167i;

    /* renamed from: j, reason: collision with root package name */
    public final C2923n f42168j;

    /* renamed from: k, reason: collision with root package name */
    public final F.S0 f42169k;

    /* renamed from: l, reason: collision with root package name */
    public long f42170l;
    public boolean m;

    public C2921m(C2907f c2907f, I7 i72) {
        super(c2907f);
        Preconditions.checkNotNull(i72);
        this.f42166h = Long.MIN_VALUE;
        this.f42164f = new C2946z(c2907f);
        this.f42162d = new C2917k(c2907f);
        this.f42163e = new C2882A(c2907f);
        this.f42165g = new C2913i(c2907f);
        this.f42169k = new F.S0((Clock) ((C2907f) this.f1059a).f42078c);
        this.f42167i = new C2923n(this, c2907f, 0);
        this.f42168j = new C2923n(this, c2907f, 1);
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        this.f42162d.b3();
        this.f42163e.b3();
        this.f42165g.b3();
    }

    public final void e3() {
        wb.i.b();
        wb.i.b();
        d3();
        if (!((Boolean) AbstractC2932s.f42234a.f17009a).booleanValue()) {
            Z2("Service client disabled. Can't dispatch local hits to device AnalyticsService");
        }
        C2913i c2913i = this.f42165g;
        if (!c2913i.isConnected()) {
            Y2("Service not connected");
            return;
        }
        C2917k c2917k = this.f42162d;
        if (c2917k.k3() == 0) {
            return;
        }
        Y2("Dispatching local hits to device AnalyticsService");
        while (true) {
            try {
                ArrayList j32 = c2917k.j3(((Integer) AbstractC2932s.f42241h.f17009a).intValue());
                if (j32.isEmpty()) {
                    i3();
                    return;
                }
                while (!j32.isEmpty()) {
                    C2938v c2938v = (C2938v) j32.get(0);
                    if (!c2913i.f3(c2938v)) {
                        i3();
                        return;
                    }
                    j32.remove(c2938v);
                    try {
                        c2917k.m3(c2938v.f42276c);
                    } catch (SQLiteException e10) {
                        X2(e10, "Failed to remove hit that was send for delivery");
                        k3();
                        return;
                    }
                }
            } catch (SQLiteException e11) {
                X2(e11, "Failed to read hits from store");
                k3();
                return;
            }
        }
    }

    public final void f3(C2111q c2111q) {
        long j10 = this.f42170l;
        wb.i.b();
        d3();
        long f32 = V2().f3();
        P2(Long.valueOf(f32 != 0 ? Math.abs(((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis() - f32) : -1L), "Dispatching local hits. Elapsed time since last dispatch (ms)");
        g3();
        try {
            h3();
            V2().g3();
            i3();
            if (c2111q != null) {
                ((C2921m) c2111q.f29522b).i3();
            }
            if (this.f42170l != j10) {
                Context context = (Context) ((C2907f) this.f42164f.f42314d).f42076a;
                Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
                intent.addCategory(context.getPackageName());
                intent.putExtra("dc.z", true);
                context.sendOrderedBroadcast(intent, null);
            }
        } catch (Exception e10) {
            X2(e10, "Local dispatch failed");
            V2().g3();
            i3();
            if (c2111q != null) {
                ((C2921m) c2111q.f29522b).i3();
            }
        }
    }

    public final void g3() {
        C2940w c2940w;
        if (this.m || !((Boolean) AbstractC2932s.f42234a.f17009a).booleanValue() || this.f42165g.isConnected()) {
            return;
        }
        if (this.f42169k.R(((Long) AbstractC2932s.f42230B.f17009a).longValue())) {
            this.f42169k.Q();
            Y2("Connecting to service");
            C2913i c2913i = this.f42165g;
            c2913i.getClass();
            wb.i.b();
            c2913i.d3();
            if (c2913i.f42126d == null) {
                ServiceConnectionC2915j serviceConnectionC2915j = c2913i.f42125c;
                serviceConnectionC2915j.getClass();
                wb.i.b();
                Intent intent = new Intent("com.google.android.gms.analytics.service.START");
                intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
                Context context = (Context) ((C2907f) serviceConnectionC2915j.f42136c.f1059a).f42076a;
                intent.putExtra("app_package_name", context.getPackageName());
                ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
                synchronized (serviceConnectionC2915j) {
                    c2940w = null;
                    serviceConnectionC2915j.f42134a = null;
                    serviceConnectionC2915j.f42135b = true;
                    boolean bindService = connectionTracker.bindService(context, intent, serviceConnectionC2915j.f42136c.f42125c, 129);
                    serviceConnectionC2915j.f42136c.N2(Boolean.valueOf(bindService), "Bind to service requested");
                    if (bindService) {
                        try {
                            serviceConnectionC2915j.wait(((Long) AbstractC2932s.f42229A.f17009a).longValue());
                        } catch (InterruptedException unused) {
                            serviceConnectionC2915j.f42136c.Z2("Wait for service connect was interrupted");
                        }
                        serviceConnectionC2915j.f42135b = false;
                        C2940w c2940w2 = serviceConnectionC2915j.f42134a;
                        serviceConnectionC2915j.f42134a = null;
                        if (c2940w2 == null) {
                            serviceConnectionC2915j.f42136c.a3("Successfully bound to service but never got onServiceConnected callback");
                        }
                        c2940w = c2940w2;
                    } else {
                        serviceConnectionC2915j.f42135b = false;
                    }
                }
                if (c2940w == null) {
                    return;
                }
                c2913i.f42126d = c2940w;
                c2913i.g3();
            }
            Y2("Connected to service");
            this.f42169k.f4600b = 0L;
            e3();
        }
    }

    public final void h3() {
        C2917k c2917k = this.f42162d;
        wb.i.b();
        d3();
        Y2("Dispatching a batch of local hits");
        C2913i c2913i = this.f42165g;
        boolean isConnected = c2913i.isConnected();
        C2882A c2882a = this.f42163e;
        boolean k32 = c2882a.k3();
        if (!isConnected && !k32) {
            Y2("No network or service available. Will retry later");
            return;
        }
        long max = Math.max(((Integer) AbstractC2932s.f42241h.f17009a).intValue(), ((Integer) AbstractC2932s.f42242i.f17009a).intValue());
        ArrayList arrayList = new ArrayList();
        long j10 = 0;
        while (true) {
            try {
                try {
                    c2917k.d3();
                    c2917k.e3().beginTransaction();
                    arrayList.clear();
                    try {
                        ArrayList j32 = c2917k.j3(max);
                        if (j32.isEmpty()) {
                            Y2("Store is empty, nothing to dispatch");
                            k3();
                            try {
                                c2917k.f0();
                                c2917k.r0();
                                return;
                            } catch (SQLiteException e10) {
                                X2(e10, "Failed to commit local dispatch transaction");
                                k3();
                                return;
                            }
                        }
                        N2(Integer.valueOf(j32.size()), "Hits loaded from store. count");
                        Iterator it = j32.iterator();
                        while (it.hasNext()) {
                            if (((C2938v) it.next()).f42276c == j10) {
                                M2(6, "Database contains successfully uploaded hit", Long.valueOf(j10), Integer.valueOf(j32.size()), null);
                                k3();
                                try {
                                    c2917k.f0();
                                    c2917k.r0();
                                    return;
                                } catch (SQLiteException e11) {
                                    X2(e11, "Failed to commit local dispatch transaction");
                                    k3();
                                    return;
                                }
                            }
                        }
                        if (c2913i.isConnected()) {
                            Y2("Service connected, sending hits to the service");
                            while (!j32.isEmpty()) {
                                C2938v c2938v = (C2938v) j32.get(0);
                                if (!c2913i.f3(c2938v)) {
                                    break;
                                }
                                long j11 = c2938v.f42276c;
                                j10 = Math.max(j10, j11);
                                j32.remove(c2938v);
                                P2(c2938v, "Hit sent do device AnalyticsService for delivery");
                                try {
                                    c2917k.m3(j11);
                                    arrayList.add(Long.valueOf(j11));
                                } catch (SQLiteException e12) {
                                    X2(e12, "Failed to remove hit that was send for delivery");
                                    k3();
                                    try {
                                        c2917k.f0();
                                        c2917k.r0();
                                        return;
                                    } catch (SQLiteException e13) {
                                        X2(e13, "Failed to commit local dispatch transaction");
                                        k3();
                                        return;
                                    }
                                }
                            }
                        }
                        if (c2882a.k3()) {
                            List j33 = c2882a.j3(j32);
                            Iterator it2 = j33.iterator();
                            while (it2.hasNext()) {
                                j10 = Math.max(j10, ((Long) it2.next()).longValue());
                            }
                            try {
                                c2917k.h3(j33);
                                arrayList.addAll(j33);
                            } catch (SQLiteException e14) {
                                X2(e14, "Failed to remove successfully uploaded hits");
                                k3();
                                try {
                                    c2917k.f0();
                                    c2917k.r0();
                                    return;
                                } catch (SQLiteException e15) {
                                    X2(e15, "Failed to commit local dispatch transaction");
                                    k3();
                                    return;
                                }
                            }
                        }
                        if (arrayList.isEmpty()) {
                            try {
                                c2917k.f0();
                                c2917k.r0();
                                return;
                            } catch (SQLiteException e16) {
                                X2(e16, "Failed to commit local dispatch transaction");
                                k3();
                                return;
                            }
                        }
                        try {
                            c2917k.f0();
                            c2917k.r0();
                        } catch (SQLiteException e17) {
                            X2(e17, "Failed to commit local dispatch transaction");
                            k3();
                            return;
                        }
                    } catch (SQLiteException e18) {
                        W2("Failed to read hits from persisted store", e18);
                        k3();
                        try {
                            c2917k.f0();
                            c2917k.r0();
                            return;
                        } catch (SQLiteException e19) {
                            X2(e19, "Failed to commit local dispatch transaction");
                            k3();
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    c2917k.f0();
                    c2917k.r0();
                    throw th2;
                }
                c2917k.f0();
                c2917k.r0();
                throw th2;
            } catch (SQLiteException e20) {
                X2(e20, "Failed to commit local dispatch transaction");
                k3();
                return;
            }
        }
    }

    public final void i3() {
        boolean z5;
        long min;
        boolean z6;
        NetworkInfo activeNetworkInfo;
        wb.i.b();
        d3();
        if (!this.m) {
            if (l3() > 0) {
                if (this.f42162d.k3() == 0) {
                    this.f42164f.a();
                    k3();
                    return;
                }
                if (((Boolean) AbstractC2932s.f42255y.f17009a).booleanValue()) {
                    z5 = true;
                } else {
                    C2946z c2946z = this.f42164f;
                    C2907f c2907f = (C2907f) c2946z.f42314d;
                    C2907f.a((C2944y) c2907f.f42080e);
                    C2907f.a((C2899b) c2907f.f42082g);
                    if (!c2946z.f42312b) {
                        Context context = (Context) c2907f.f42076a;
                        context.registerReceiver(c2946z, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        IntentFilter intentFilter = new IntentFilter("com.google.analytics.RADIO_POWERED");
                        intentFilter.addCategory(context.getPackageName());
                        context.registerReceiver(c2946z, intentFilter);
                        try {
                            activeNetworkInfo = ((ConnectivityManager) ((Context) ((C2907f) c2946z.f42314d).f42076a).getSystemService("connectivity")).getActiveNetworkInfo();
                        } catch (SecurityException unused) {
                        }
                        if (activeNetworkInfo != null) {
                            if (activeNetworkInfo.isConnected()) {
                                z6 = true;
                                c2946z.f42313c = z6;
                                C2944y c2944y = (C2944y) c2907f.f42080e;
                                C2907f.a(c2944y);
                                c2944y.N2(Boolean.valueOf(c2946z.f42313c), "Registering connectivity change receiver. Network connected");
                                c2946z.f42312b = true;
                            }
                        }
                        z6 = false;
                        c2946z.f42313c = z6;
                        C2944y c2944y2 = (C2944y) c2907f.f42080e;
                        C2907f.a(c2944y2);
                        c2944y2.N2(Boolean.valueOf(c2946z.f42313c), "Registering connectivity change receiver. Network connected");
                        c2946z.f42312b = true;
                    }
                    C2946z c2946z2 = this.f42164f;
                    if (!c2946z2.f42312b) {
                        C2944y c2944y3 = (C2944y) ((C2907f) c2946z2.f42314d).f42080e;
                        C2907f.a(c2944y3);
                        c2944y3.Z2("Connectivity unknown. Receiver not registered");
                    }
                    z5 = c2946z2.f42313c;
                }
                if (!z5) {
                    k3();
                    j3();
                    return;
                }
                j3();
                long l32 = l3();
                long f32 = V2().f3();
                if (f32 != 0) {
                    min = l32 - Math.abs(((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis() - f32);
                    if (min <= 0) {
                        min = Math.min(((Long) AbstractC2932s.f42238e.f17009a).longValue(), l32);
                    }
                } else {
                    min = Math.min(((Long) AbstractC2932s.f42238e.f17009a).longValue(), l32);
                }
                N2(Long.valueOf(min), "Dispatch scheduled (ms)");
                if (!(this.f42167i.f42183c != 0)) {
                    this.f42167i.b(min);
                    return;
                }
                C2923n c2923n = this.f42167i;
                long max = Math.max(1L, min + (c2923n.f42183c == 0 ? 0L : Math.abs(((Clock) c2923n.f42181a.f42078c).currentTimeMillis() - c2923n.f42183c)));
                C2923n c2923n2 = this.f42167i;
                if (c2923n2.f42183c != 0) {
                    if (max < 0) {
                        c2923n2.f42183c = 0L;
                        c2923n2.a().removeCallbacks(c2923n2.f42182b);
                        return;
                    }
                    long abs = max - Math.abs(((Clock) c2923n2.f42181a.f42078c).currentTimeMillis() - c2923n2.f42183c);
                    long j10 = abs >= 0 ? abs : 0L;
                    c2923n2.a().removeCallbacks(c2923n2.f42182b);
                    if (c2923n2.a().postDelayed(c2923n2.f42182b, j10)) {
                        return;
                    }
                    C2944y c2944y4 = (C2944y) c2923n2.f42181a.f42080e;
                    C2907f.a(c2944y4);
                    c2944y4.X2(Long.valueOf(j10), "Failed to adjust delayed post. time");
                    return;
                }
                return;
            }
        }
        this.f42164f.a();
        k3();
    }

    public final void j3() {
        long j10;
        r rVar = (r) ((C2907f) this.f1059a).f42083h;
        C2907f.a(rVar);
        if (rVar.f42218c && !rVar.f42219d) {
            wb.i.b();
            d3();
            try {
                C2917k c2917k = this.f42162d;
                c2917k.getClass();
                wb.i.b();
                c2917k.d3();
                j10 = c2917k.g3("SELECT MAX(hit_time) FROM hits2 WHERE 1;", null);
            } catch (SQLiteException e10) {
                X2(e10, "Failed to get min/max hit times from local store");
                j10 = 0;
            }
            if (j10 == 0 || Math.abs(((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis() - j10) > ((Long) AbstractC2932s.f42240g.f17009a).longValue()) {
                return;
            }
            Vc.c cVar = AbstractC2932s.f42239f;
            Long l10 = (Long) cVar.f17009a;
            l10.longValue();
            N2(l10, "Dispatch alarm scheduled (ms)");
            rVar.d3();
            Preconditions.checkState(rVar.f42218c, "Receiver not registered");
            long longValue = ((Long) cVar.f17009a).longValue();
            if (longValue > 0) {
                rVar.e3();
                ((Clock) ((C2907f) rVar.f1059a).f42078c).elapsedRealtime();
                rVar.f42219d = true;
                ((Boolean) AbstractC2932s.f42233E.f17009a).getClass();
                rVar.Y2("Scheduling upload with JobScheduler");
                Context context = (Context) ((C2907f) rVar.f1059a).f42076a;
                ComponentName componentName = new ComponentName(context, "com.google.android.gms.analytics.AnalyticsJobService");
                int f32 = rVar.f3();
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                JobInfo build = new JobInfo.Builder(f32, componentName).setMinimumLatency(longValue).setOverrideDeadline(longValue << 1).setExtras(persistableBundle).build();
                rVar.N2(Integer.valueOf(f32), "Scheduling job. JobID");
                Method method = AbstractC2885D.f41902a;
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                if (AbstractC2885D.f41902a != null) {
                    AbstractC2885D.f41903b.getClass();
                }
                jobScheduler.schedule(build);
            }
        }
    }

    public final void k3() {
        C2923n c2923n = this.f42167i;
        if (c2923n.f42183c != 0) {
            Y2("All hits dispatched or no network/service. Going to power save mode");
        }
        c2923n.f42183c = 0L;
        c2923n.a().removeCallbacks(c2923n.f42182b);
        r rVar = (r) ((C2907f) this.f1059a).f42083h;
        C2907f.a(rVar);
        if (rVar.f42219d) {
            rVar.e3();
        }
    }

    public final long l3() {
        C2907f c2907f = (C2907f) this.f1059a;
        long j10 = this.f42166h;
        if (j10 != Long.MIN_VALUE) {
            return j10;
        }
        long longValue = ((Long) AbstractC2932s.f42237d.f17009a).longValue();
        C2884C c2884c = (C2884C) c2907f.f42084i;
        C2907f.a(c2884c);
        c2884c.d3();
        if (!c2884c.f41897e) {
            return longValue;
        }
        C2884C c2884c2 = (C2884C) c2907f.f42084i;
        C2907f.a(c2884c2);
        c2884c2.d3();
        return c2884c2.f41898f * 1000;
    }
}
