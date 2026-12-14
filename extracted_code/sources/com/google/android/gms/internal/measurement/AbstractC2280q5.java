package com.google.android.gms.internal.measurement;

import R1.RunnableC0756f0;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import md.AbstractC4242s;

/* renamed from: com.google.android.gms.internal.measurement.q5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2280q5 {

    /* renamed from: a, reason: collision with root package name */
    public static UserManager f30379a = null;

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f30380b = false;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f30381c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static Thread f30382d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile Handler f30383e;

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str.concat(" must not be null"));
        }
    }

    public static void b(boolean z5, String str, Object... objArr) {
        if (!z5) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static boolean c(Thread thread) {
        if (f30382d == null) {
            f30382d = Looper.getMainLooper().getThread();
        }
        return thread == f30382d;
    }

    public static Handler d() {
        if (f30383e == null) {
            synchronized (f30381c) {
                try {
                    if (f30383e == null) {
                        f30383e = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f30383e;
    }

    public static AbstractC4242s e(Context context, Callable callable, Executor executor) {
        V2 v22 = new V2(5, callable);
        if (f(context)) {
            md.c0 c0Var = new md.c0();
            c0Var.f51829i = new md.a0(c0Var, v22);
            executor.execute(c0Var);
            return c0Var;
        }
        md.Z z5 = new md.Z();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        C2270p5 c2270p5 = new C2270p5(atomicBoolean, context, z5, v22, executor);
        context.registerReceiver(c2270p5, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (!f(context) || !atomicBoolean.compareAndSet(false, true)) {
            z5.z(new RunnableC0756f0(z5, atomicBoolean, context, c2270p5, 3), md.D.f51784a);
            return z5;
        }
        try {
            context.unregisterReceiver(c2270p5);
        } catch (IllegalArgumentException e10) {
            Log.w("DirectBootUtils", "Failed to unregister receiver", e10);
        }
        md.c0 c0Var2 = new md.c0();
        c0Var2.f51829i = new md.a0(c0Var2, v22);
        executor.execute(c0Var2);
        z5.n(c0Var2);
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
    
        if (r3.isUserRunning(android.os.Process.myUserHandle()) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003b, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(android.content.Context r7) {
        /*
            boolean r0 = com.google.android.gms.internal.measurement.AbstractC2280q5.f30380b
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            java.lang.Class<com.google.android.gms.internal.measurement.q5> r0 = com.google.android.gms.internal.measurement.AbstractC2280q5.class
            monitor-enter(r0)
            boolean r2 = com.google.android.gms.internal.measurement.AbstractC2280q5.f30380b     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r1
        Lf:
            r7 = move-exception
            goto L54
        L11:
            r2 = r1
        L12:
            r3 = 2
            r4 = 0
            r5 = 0
            if (r2 > r3) goto L4a
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC2280q5.f30379a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L25
            java.lang.Class<android.os.UserManager> r3 = android.os.UserManager.class
            java.lang.Object r3 = r7.getSystemService(r3)     // Catch: java.lang.Throwable -> Lf
            android.os.UserManager r3 = (android.os.UserManager) r3     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.AbstractC2280q5.f30379a = r3     // Catch: java.lang.Throwable -> Lf
        L25:
            android.os.UserManager r3 = com.google.android.gms.internal.measurement.AbstractC2280q5.f30379a     // Catch: java.lang.Throwable -> Lf
            if (r3 != 0) goto L2b
            r5 = r1
            goto L4e
        L2b:
            boolean r6 = r3.isUserUnlocked()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r6 != 0) goto L3b
            android.os.UserHandle r6 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            boolean r7 = r3.isUserRunning(r6)     // Catch: java.lang.Throwable -> Lf java.lang.NullPointerException -> L3d
            if (r7 != 0) goto L4a
        L3b:
            r5 = r1
            goto L4a
        L3d:
            r3 = move-exception
            java.lang.String r5 = "DirectBootUtils"
            java.lang.String r6 = "Failed to check if user is unlocked."
            android.util.Log.w(r5, r6, r3)     // Catch: java.lang.Throwable -> Lf
            com.google.android.gms.internal.measurement.AbstractC2280q5.f30379a = r4     // Catch: java.lang.Throwable -> Lf
            int r2 = r2 + 1
            goto L12
        L4a:
            if (r5 == 0) goto L4e
            com.google.android.gms.internal.measurement.AbstractC2280q5.f30379a = r4     // Catch: java.lang.Throwable -> Lf
        L4e:
            if (r5 == 0) goto L52
            com.google.android.gms.internal.measurement.AbstractC2280q5.f30380b = r1     // Catch: java.lang.Throwable -> Lf
        L52:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r5
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2280q5.f(android.content.Context):boolean");
    }
}
