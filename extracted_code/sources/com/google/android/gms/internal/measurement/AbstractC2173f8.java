package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.os.Trace;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.measurement.f8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2173f8 {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicReference f30202a;

    /* renamed from: b, reason: collision with root package name */
    public static final C2215k0 f30203b;

    /* renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f30204c;

    /* renamed from: d, reason: collision with root package name */
    public static final Bd.r f30205d;

    static {
        hd.S.z(5, "androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        f30202a = new AtomicReference(hd.s0.f46331j);
        f30203b = new C2215k0(10);
        f30204c = new WeakHashMap();
        f30205d = new Bd.r(3);
        new ArrayDeque();
        new ArrayDeque();
    }

    public static InterfaceC2312t8 a() {
        C2302s8 c2 = c();
        InterfaceC2312t8 interfaceC2312t8 = c2.f30425b;
        if (interfaceC2312t8 != null && interfaceC2312t8 != C2233l8.f30304g) {
            return interfaceC2312t8;
        }
        Z7 z72 = C2213j8.f30281g;
        UUID b7 = C2183g8.f30215c.b();
        String a2 = W7.a(b7);
        hd.S s6 = (hd.S) f30202a.get();
        if (!s6.isEmpty()) {
            s6.forEach(new C2203i8(0));
        }
        return new C2213j8(b7, a2, C2213j8.f30281g, c2);
    }

    public static InterfaceC2312t8 b(C2302s8 c2302s8, InterfaceC2312t8 interfaceC2312t8) {
        c2302s8.getClass();
        InterfaceC2312t8 interfaceC2312t82 = c2302s8.f30425b;
        if (interfaceC2312t82 != interfaceC2312t8) {
            if (interfaceC2312t82 == null) {
                c2302s8.f30424a = Build.VERSION.SDK_INT >= 29 ? Trace.isEnabled() : Qb.a.H(f30203b);
            }
            if (c2302s8.f30424a) {
                Zl.b.L(interfaceC2312t82, interfaceC2312t8);
            }
            if (interfaceC2312t82 != interfaceC2312t8) {
                c2302s8.f30425b = interfaceC2312t8;
                return interfaceC2312t82;
            }
        }
        return interfaceC2312t8;
    }

    public static C2302s8 c() {
        return (C2302s8) f30205d.get();
    }
}
