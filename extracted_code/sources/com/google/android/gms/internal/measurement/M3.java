package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import nc.AbstractC4418u0;
import nc.InterfaceC4422w0;
import nc.InterfaceC4424x0;

/* loaded from: classes.dex */
public final class M3 {

    /* renamed from: j, reason: collision with root package name */
    public static volatile M3 f29822j;

    /* renamed from: a, reason: collision with root package name */
    public final Clock f29823a = DefaultClock.getInstance();

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f29824b;

    /* renamed from: c, reason: collision with root package name */
    public final AppMeasurementSdk f29825c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f29826d;

    /* renamed from: e, reason: collision with root package name */
    public int f29827e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f29828f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29829g;

    /* renamed from: h, reason: collision with root package name */
    public volatile InterfaceC2148d3 f29830h;

    /* renamed from: i, reason: collision with root package name */
    public volatile long f29831i;

    public M3(Context context, Bundle bundle) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f29824b = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f29825c = new AppMeasurementSdk(this);
        this.f29826d = new ArrayList();
        try {
            if (AbstractC4418u0.b(context, AbstractC4418u0.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, M3.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f29829g = null;
                    this.f29828f = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f29829g = "fa";
        c(new C2337w3(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new L3(this));
        }
    }

    public static M3 e(Context context, Bundle bundle) {
        Preconditions.checkNotNull(context);
        if (f29822j == null) {
            synchronized (M3.class) {
                try {
                    if (f29822j == null) {
                        f29822j = new M3(context, bundle == null ? new Bundle() : new Bundle(bundle));
                    }
                } finally {
                }
            }
        }
        return f29822j;
    }

    public final Map a(String str, String str2, boolean z5) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        c(new C2268p3(this, str, str2, z5, binderC2118a3));
        Bundle H02 = binderC2118a3.H0(5000L);
        if (H02 == null || H02.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(H02.size());
        for (String str3 : H02.keySet()) {
            Object obj = H02.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    public final int b(String str) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        c(new B3(this, str, binderC2118a3));
        Integer num = (Integer) BinderC2118a3.I0(Integer.class, binderC2118a3.H0(10000L));
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void c(G3 g32) {
        this.f29824b.execute(g32);
    }

    public final void d(Exception exc, boolean z5, boolean z6) {
        this.f29828f |= z5;
        if (z5) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z6) {
            c(new B3(this, "Error with data collection. Data lost.", exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    public final void f(InterfaceC4422w0 interfaceC4422w0) {
        H3 h32 = new H3(interfaceC4422w0);
        if (this.f29830h != null) {
            try {
                this.f29830h.setEventInterceptor(h32);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                Log.w("FA", "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
            }
        }
        c(new C2307t3(this, h32));
    }

    public final void g(InterfaceC4424x0 interfaceC4424x0) {
        Preconditions.checkNotNull(interfaceC4424x0);
        ArrayList arrayList = this.f29826d;
        synchronized (arrayList) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                try {
                    if (interfaceC4424x0.equals(((Pair) arrayList.get(i10)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            I3 i32 = new I3(interfaceC4424x0);
            arrayList.add(new Pair(interfaceC4424x0, i32));
            if (this.f29830h != null) {
                try {
                    this.f29830h.registerOnMeasurementEventListener(i32);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            c(new C2297s3(this, i32));
        }
    }

    public final void h(InterfaceC4424x0 interfaceC4424x0) {
        Pair pair;
        Preconditions.checkNotNull(interfaceC4424x0);
        ArrayList arrayList = this.f29826d;
        synchronized (arrayList) {
            int i10 = 0;
            while (true) {
                try {
                    if (i10 >= arrayList.size()) {
                        pair = null;
                        break;
                    } else {
                        if (interfaceC4424x0.equals(((Pair) arrayList.get(i10)).first)) {
                            pair = (Pair) arrayList.get(i10);
                            break;
                        }
                        i10++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (pair == null) {
                Log.w("FA", "OnEventListener had not been registered.");
                return;
            }
            arrayList.remove(pair);
            I3 i32 = (I3) pair.second;
            if (this.f29830h != null) {
                try {
                    this.f29830h.unregisterOnMeasurementEventListener(i32);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            c(new C2307t3(this, i32));
        }
    }

    public final List i(String str, String str2) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        c(new C2287r3(this, str, str2, binderC2118a3));
        List list = (List) BinderC2118a3.I0(List.class, binderC2118a3.H0(5000L));
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final long j() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        c(new C2367z3(this, binderC2118a3, 2));
        Long G02 = binderC2118a3.G0(500L);
        if (G02 != null) {
            return G02.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ this.f29823a.currentTimeMillis()).nextLong();
        int i10 = this.f29827e + 1;
        this.f29827e = i10;
        return nextLong + i10;
    }
}
