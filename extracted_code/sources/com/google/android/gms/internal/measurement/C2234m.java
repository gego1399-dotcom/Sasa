package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2234m extends AbstractC2146d1 {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f30309c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f30310d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f30311e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicReference f30312f;

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicLong f30313g;

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f30314h;

    /* renamed from: b, reason: collision with root package name */
    public volatile AbstractC2146d1 f30315b;

    static {
        String str = Build.FINGERPRINT;
        f30309c = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f30310d = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f30311e = "eng".equals(str3) || "userdebug".equals(str3);
        f30312f = new AtomicReference();
        f30313g = new AtomicLong();
        f30314h = new ConcurrentLinkedQueue();
    }

    public static void k() {
        while (true) {
            C2224l c2224l = (C2224l) f30314h.poll();
            if (c2224l == null) {
                return;
            }
            f30313g.getAndDecrement();
            AbstractC2146d1 a2 = c2224l.a();
            d9 b7 = c2224l.b();
            D8 d8 = (D8) b7;
            H8 h82 = d8.f29632c;
            if ((h82 != null && Boolean.TRUE.equals(h82.e(G8.f29706g))) || a2.c(d8.f29630a)) {
                a2.d(b7);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final boolean c(Level level) {
        return this.f30315b == null || this.f30315b.c(level);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void d(d9 d9Var) {
        if (this.f30315b != null) {
            this.f30315b.d(d9Var);
            return;
        }
        if (f30313g.incrementAndGet() > 20) {
            f30314h.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f30314h.offer(new C2224l(this, d9Var));
        if (this.f30315b != null) {
            k();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void g(RuntimeException runtimeException, D8 d8) {
        if (this.f30315b != null) {
            this.f30315b.g(runtimeException, d8);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
