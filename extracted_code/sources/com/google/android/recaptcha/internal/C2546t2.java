package com.google.android.recaptcha.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import u9.EnumC4914a;

/* renamed from: com.google.android.recaptcha.internal.t2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2546t2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32653a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32654b;

    /* renamed from: c, reason: collision with root package name */
    public Object f32655c;

    public C2546t2(C2446i0 c2446i0) {
        this.f32654b = c2446i0;
    }

    private final void a(Activity activity, Bundle bundle) {
    }

    private final void b(Activity activity) {
    }

    private final void c(Activity activity) {
    }

    private final void d(Activity activity, Bundle bundle) {
    }

    private final void e(Activity activity, Bundle bundle) {
    }

    private final void f(Activity activity) {
    }

    private final void g(Activity activity) {
    }

    private final void h(Activity activity) {
    }

    private final void i(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        androidx.fragment.app.k0 supportFragmentManager;
        switch (this.f32653a) {
            case 0:
                Window window = activity.getWindow();
                String simpleName = activity.getClass().getSimpleName();
                C2446i0 c2446i0 = (C2446i0) this.f32654b;
                window.setCallback(new WindowCallbackC2591y2(window.getCallback(), new V2.r(window, simpleName, c2446i0, 22)));
                C2555u2 c2555u2 = new C2555u2(c2446i0);
                this.f32655c = c2555u2;
                androidx.fragment.app.N n = activity instanceof androidx.fragment.app.N ? (androidx.fragment.app.N) activity : null;
                if (n != null && (supportFragmentManager = n.getSupportFragmentManager()) != null) {
                    Rh.J j10 = supportFragmentManager.f21545p;
                    j10.getClass();
                    ((CopyOnWriteArrayList) j10.f14493c).add(new androidx.fragment.app.W(c2555u2));
                    break;
                }
                break;
            case 1:
                break;
            default:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        androidx.fragment.app.k0 supportFragmentManager;
        switch (this.f32653a) {
            case 0:
                C2555u2 c2555u2 = (C2555u2) this.f32655c;
                if (c2555u2 != null) {
                    androidx.fragment.app.N n = activity instanceof androidx.fragment.app.N ? (androidx.fragment.app.N) activity : null;
                    if (n != null && (supportFragmentManager = n.getSupportFragmentManager()) != null) {
                        supportFragmentManager.g0(c2555u2);
                        break;
                    }
                }
                break;
            case 1:
                if (activity == ((WeakReference) this.f32654b).get()) {
                    io.sentry.android.core.A0 a02 = (io.sentry.android.core.A0) this.f32655c;
                    io.sentry.android.core.v0 v0Var = a02.f48077f;
                    if (v0Var != null) {
                        v0Var.a();
                        a02.f48077f = null;
                    }
                    if (a02.f48078g != null) {
                        Activity a2 = io.sentry.android.core.A0.a(a02.getContext());
                        if (a2 != null) {
                            a2.getApplication().unregisterActivityLifecycleCallbacks(a02.f48078g);
                        }
                        a02.f48078g = null;
                        break;
                    }
                }
                break;
            default:
                Intrinsics.d(activity, "activity");
                Activity activity2 = (Activity) this.f32654b;
                if (activity == activity2) {
                    EnumC4914a.f55425a.getClass();
                    EnumC4914a enumC4914a = activity.isChangingConfigurations() ? EnumC4914a.f55426b : activity.isFinishing() ? EnumC4914a.f55427c : EnumC4914a.f55428d;
                    activity2.getApplication().unregisterActivityLifecycleCallbacks(this);
                    ((com.shakebugs.shake.internal.O2) this.f32655c).invoke(enumC4914a);
                    break;
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        io.sentry.android.core.v0 v0Var;
        switch (this.f32653a) {
            case 0:
                break;
            case 1:
                if (activity == ((WeakReference) this.f32654b).get() && (v0Var = ((io.sentry.android.core.A0) this.f32655c).f48077f) != null) {
                    v0Var.d();
                    break;
                }
                break;
            default:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        io.sentry.android.core.A0 a02;
        io.sentry.android.core.v0 v0Var;
        switch (this.f32653a) {
            case 0:
                break;
            case 1:
                WeakReference weakReference = (WeakReference) this.f32654b;
                if (activity == weakReference.get() && (v0Var = (a02 = (io.sentry.android.core.A0) this.f32655c).f48077f) != null) {
                    v0Var.c(activity, new io.sentry.android.core.w0(0, a02, weakReference));
                    break;
                }
                break;
            default:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        switch (this.f32653a) {
            case 0:
            case 1:
                break;
            default:
                Intrinsics.d(activity, "activity");
                Intrinsics.d(outState, "outState");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f32653a) {
            case 0:
            case 1:
                break;
            default:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.f32653a) {
            case 0:
            case 1:
                break;
            default:
                Intrinsics.d(activity, "activity");
                break;
        }
    }

    public C2546t2(Activity activity, com.shakebugs.shake.internal.O2 o22) {
        this.f32654b = activity;
        this.f32655c = o22;
        activity.getApplication().registerActivityLifecycleCallbacks(this);
    }

    public C2546t2(io.sentry.android.core.A0 a02, WeakReference weakReference) {
        this.f32655c = a02;
        this.f32654b = weakReference;
    }
}
