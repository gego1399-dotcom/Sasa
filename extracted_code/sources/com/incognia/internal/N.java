package com.incognia.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import dg.C2970a;
import dg.C2978i;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class N implements Application.ActivityLifecycleCallbacks {
    public static final void b() {
        IZZ.b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        try {
            IZZ.gmP.b(new C2970a(2));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        try {
            IZZ.gmP.b(new C2978i(3, activity));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public static final void b(Activity activity) {
        AtomicReference atomicReference = IZZ.f35697W;
        String simpleName = activity.getClass().getSimpleName();
        AtomicReference atomicReference2 = IZZ.f35697W;
        iA iAVar = (iA) atomicReference2.get();
        atomicReference2.set(i.f37387b);
        IZZ.f35699f9 = simpleName;
        Iterator it = IZZ.f35695J.iterator();
        while (it.hasNext()) {
            ((a11) it.next()).b();
        }
        if (Intrinsics.areEqual(iAVar, r.f37977b)) {
            Iterator it2 = IZZ.PqK.iterator();
            while (it2.hasNext()) {
                ((XO) it2.next()).b();
            }
        }
    }
}
