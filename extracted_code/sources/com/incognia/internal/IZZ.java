package com.incognia.internal;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import bg.a;
import dg.C2970a;
import dg.C2973d;
import dg.C2978i;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class IZZ {

    /* renamed from: f9, reason: collision with root package name */
    public static String f35699f9;

    /* renamed from: b, reason: collision with root package name */
    public static final long f35698b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: W, reason: collision with root package name */
    public static final AtomicReference f35697W = new AtomicReference(r.f37977b);
    public static final AtomicBoolean sVU = new AtomicBoolean(false);
    public static final pl2 gmP = new pl2(G6.f35550b, true);

    /* renamed from: J, reason: collision with root package name */
    public static final LinkedHashSet f35695J = new LinkedHashSet();
    public static final LinkedHashSet PqK = new LinkedHashSet();

    /* renamed from: V, reason: collision with root package name */
    public static final N f35696V = new N();

    public static final void W(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(f35696V);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context) {
        try {
            if (sVU.compareAndSet(false, true)) {
                if (!Looper.getMainLooper().equals(Looper.myLooper())) {
                    new pl2(l4V.f37587b, true).b(new C2973d(context, 1));
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.registerActivityLifecycleCallbacks(f35696V);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void f9(a11 a11Var) {
        gmP.b(new C2978i(1, a11Var));
    }

    public static final void sVU(a11 a11Var) {
        f35695J.remove(a11Var);
    }

    public static void f9(XO xo) {
        gmP.b(new C2978i(2, xo));
    }

    public static final void sVU(XO xo) {
        PqK.remove(xo);
    }

    public static final void W(a11 a11Var) {
        f35695J.add(a11Var);
    }

    public static final void W(XO xo) {
        PqK.add(xo);
    }

    public static final void W() {
        f35697W.set(f35699f9 != null ? i.f37387b : r.f37977b);
    }

    public static void b(a11 a11Var) {
        gmP.b(new a(5, a11Var));
    }

    public static void b(XO xo) {
        gmP.b(new a(4, xo));
    }

    public static void b() {
        f35699f9 = null;
        gmP.b(f35698b, new C2970a(1));
    }
}
