package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;
import android.view.Window;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class aa extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f40311a;

    /* renamed from: b, reason: collision with root package name */
    private final ba f40312b;

    public aa(Application application, ba touchTracker) {
        Intrinsics.d(application, "application");
        Intrinsics.d(touchTracker, "touchTracker");
        this.f40311a = application;
        this.f40312b = touchTracker;
    }

    public final void c() {
        this.f40311a.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityResumed(activity);
        if (oa.a(activity)) {
            Window.Callback callback = activity.getWindow().getCallback();
            if (callback instanceof z9) {
                return;
            }
            activity.getWindow().setCallback(new z9(callback, new WeakReference(activity), this.f40312b));
        }
    }
}
