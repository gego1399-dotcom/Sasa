package Ha;

import Na.C0626w;
import Na.D;
import Na.z;
import P4.y;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import ya.A;
import ya.o;

/* loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.d(activity, "activity");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivityCreated");
        d.f6291b.execute(new Aa.a(1));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.d(activity, "activity");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivityDestroyed");
        Ca.l lVar = Ca.e.f2652a;
        Ca.h.f2665f.i().f2671e.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.d(activity, "activity");
        io.sentry.util.g gVar = D.f10601c;
        String str = d.f6290a;
        io.sentry.util.g.n(A.f58366c, str, "onActivityPaused");
        AtomicInteger atomicInteger = d.f6294e;
        int i10 = 0;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(str, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        d.a();
        long currentTimeMillis = System.currentTimeMillis();
        String X10 = y.X(activity);
        if (Ca.e.f2656e.get()) {
            Ca.h i11 = Ca.h.f2665f.i();
            if (!Intrinsics.areEqual(null, Boolean.TRUE)) {
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    throw new ya.i("Can't remove activity from CodelessMatcher on non-UI thread");
                }
                i11.f2668b.remove(activity);
                i11.f2669c.clear();
                i11.f2671e.put(Integer.valueOf(activity.hashCode()), (HashSet) i11.f2670d.clone());
                i11.f2670d.clear();
            }
            Ca.k kVar = Ca.e.f2654c;
            if (kVar != null) {
                kVar.b();
            }
            SensorManager sensorManager = Ca.e.f2653b;
            if (sensorManager != null) {
                sensorManager.unregisterListener(Ca.e.f2652a);
            }
        }
        d.f6291b.execute(new b(i10, currentTimeMillis, X10));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        SensorManager sensorManager;
        Intrinsics.d(activity, "activity");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivityResumed");
        d.f6300k = new WeakReference(activity);
        d.f6294e.incrementAndGet();
        d.a();
        long currentTimeMillis = System.currentTimeMillis();
        d.f6298i = currentTimeMillis;
        String X10 = y.X(activity);
        if (Ca.e.f2656e.get()) {
            Ca.h i10 = Ca.h.f2665f.i();
            Boolean bool = Boolean.TRUE;
            int i11 = 1;
            if (!Intrinsics.areEqual(null, bool)) {
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    throw new ya.i("Can't add activity to CodelessMatcher on non-UI thread");
                }
                i10.f2668b.add(activity);
                i10.f2670d.clear();
                HashSet hashSet = (HashSet) i10.f2671e.get(Integer.valueOf(activity.hashCode()));
                if (hashSet != null) {
                    i10.f2670d = hashSet;
                }
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    i10.a();
                } else {
                    i10.f2667a.post(new A2.a(i11, i10));
                }
            }
            Context applicationContext = activity.getApplicationContext();
            String b7 = o.b();
            C0626w b8 = z.b(b7);
            if (Intrinsics.areEqual(b8 != null ? Boolean.valueOf(b8.f10726g) : null, bool) && (sensorManager = (SensorManager) applicationContext.getSystemService("sensor")) != null) {
                Ca.e.f2653b = sensorManager;
                Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                Ca.k kVar = new Ca.k(activity);
                Ca.e.f2654c = kVar;
                Ca.l lVar = Ca.e.f2652a;
                lVar.f2684a = new Ca.c(0, b8, b7);
                sensorManager.registerListener(lVar, defaultSensor, 2);
                if (b8 != null && b8.f10726g) {
                    kVar.a();
                }
            }
        }
        try {
            if (A2.k.f557b) {
                CopyOnWriteArraySet copyOnWriteArraySet = Aa.b.f705d;
                if (!new HashSet(Aa.b.f705d).isEmpty()) {
                    HashMap hashMap = Aa.d.f712e;
                    Tc.e.d(activity);
                }
            }
        } catch (Exception unused) {
        }
        La.c.b(activity);
        Fa.i.a();
        d.f6291b.execute(new a(activity.getApplicationContext(), X10, currentTimeMillis));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.d(activity, "activity");
        Intrinsics.d(outState, "outState");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.d(activity, "activity");
        d.f6299j++;
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivityStarted");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.d(activity, "activity");
        io.sentry.util.g gVar = D.f10601c;
        io.sentry.util.g.n(A.f58366c, d.f6290a, "onActivityStopped");
        za.h.f59100b.execute(new Fa.b(13));
        d.f6299j--;
    }
}
