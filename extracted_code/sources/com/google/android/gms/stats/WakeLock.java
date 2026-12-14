package com.google.android.gms.stats;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.WorkSourceUtil;
import gc.C3366a;
import gc.C3367b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import oj.RunnableC4534e;
import rc.C4718a;

/* loaded from: classes3.dex */
public class WakeLock {
    public static final long n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f30911o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f30912p = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f30913a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f30914b;

    /* renamed from: c, reason: collision with root package name */
    public int f30915c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f30916d;

    /* renamed from: e, reason: collision with root package name */
    public long f30917e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f30918f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f30919g;

    /* renamed from: h, reason: collision with root package name */
    public C3366a f30920h;

    /* renamed from: i, reason: collision with root package name */
    public final Clock f30921i;

    /* renamed from: j, reason: collision with root package name */
    public final String f30922j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f30923k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f30924l;
    public final ScheduledExecutorService m;

    public WakeLock(Context context, int i10, String str) {
        String packageName = context.getPackageName();
        this.f30913a = new Object();
        this.f30915c = 0;
        this.f30918f = new HashSet();
        this.f30919g = true;
        this.f30921i = DefaultClock.getInstance();
        this.f30923k = new HashMap();
        this.f30924l = new AtomicInteger(0);
        Preconditions.checkNotNull(context, "WakeLock: context must not be null");
        Preconditions.checkNotEmpty(str, "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        this.f30920h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f30922j = str;
        } else {
            String valueOf = String.valueOf(str);
            this.f30922j = valueOf.length() != 0 ? "*gcore*:".concat(valueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new C3367b(sb2.toString());
        }
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(i10, str);
        this.f30914b = newWakeLock;
        if (WorkSourceUtil.hasWorkSourcePermission(context)) {
            WorkSource fromPackage = WorkSourceUtil.fromPackage(context, Strings.isEmptyOrWhitespace(packageName) ? context.getPackageName() : packageName);
            if (fromPackage != null) {
                try {
                    newWakeLock.setWorkSource(fromPackage);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
                    Log.wtf("WakeLock", e10.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorService = f30911o;
        if (scheduledExecutorService == null) {
            synchronized (f30912p) {
                try {
                    scheduledExecutorService = f30911o;
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f30911o = scheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.m = scheduledExecutorService;
    }

    public final void a() {
        HashSet hashSet = this.f30918f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public void acquire(long j10) {
        this.f30924l.incrementAndGet();
        long max = Math.max(Math.min(Long.MAX_VALUE, n), 1L);
        if (j10 > 0) {
            max = Math.min(j10, max);
        }
        synchronized (this.f30913a) {
            try {
                if (!isHeld()) {
                    this.f30920h = C3366a.f45287a;
                    this.f30914b.acquire();
                    this.f30921i.elapsedRealtime();
                }
                this.f30915c++;
                if (this.f30919g) {
                    TextUtils.isEmpty(null);
                }
                C4718a c4718a = (C4718a) this.f30923k.get(null);
                if (c4718a == null) {
                    c4718a = new C4718a();
                    this.f30923k.put(null, c4718a);
                }
                c4718a.f54609a++;
                long elapsedRealtime = this.f30921i.elapsedRealtime();
                long j11 = Long.MAX_VALUE - elapsedRealtime > max ? elapsedRealtime + max : Long.MAX_VALUE;
                if (j11 > this.f30917e) {
                    this.f30917e = j11;
                    ScheduledFuture scheduledFuture = this.f30916d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f30916d = this.m.schedule(new RunnableC4534e(4, this), max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this.f30913a) {
            try {
                if (isHeld()) {
                    if (this.f30919g) {
                        int i10 = this.f30915c - 1;
                        this.f30915c = i10;
                        if (i10 > 0) {
                            return;
                        }
                    } else {
                        this.f30915c = 0;
                    }
                    a();
                    Iterator it = this.f30923k.values().iterator();
                    while (it.hasNext()) {
                        ((C4718a) it.next()).f54609a = 0;
                    }
                    this.f30923k.clear();
                    ScheduledFuture scheduledFuture = this.f30916d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f30916d = null;
                        this.f30917e = 0L;
                    }
                    if (this.f30914b.isHeld()) {
                        try {
                            try {
                                this.f30914b.release();
                                if (this.f30920h != null) {
                                    this.f30920h = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f30922j).concat(" failed to release!"), e10);
                                if (this.f30920h != null) {
                                    this.f30920h = null;
                                }
                            }
                        } catch (Throwable th2) {
                            if (this.f30920h != null) {
                                this.f30920h = null;
                            }
                            throw th2;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f30922j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public boolean isHeld() {
        boolean z5;
        synchronized (this.f30913a) {
            z5 = this.f30915c > 0;
        }
        return z5;
    }

    public void release() {
        if (this.f30924l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f30922j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f30913a) {
            try {
                if (this.f30919g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f30923k.containsKey(null)) {
                    C4718a c4718a = (C4718a) this.f30923k.get(null);
                    if (c4718a != null) {
                        int i10 = c4718a.f54609a - 1;
                        c4718a.f54609a = i10;
                        if (i10 == 0) {
                            this.f30923k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f30922j).concat(" counter does not exist"));
                }
                b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setReferenceCounted(boolean z5) {
        synchronized (this.f30913a) {
            this.f30919g = z5;
        }
    }
}
