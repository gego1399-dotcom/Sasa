package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x6 extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f41403a;

    /* renamed from: b, reason: collision with root package name */
    private final y6 f41404b;

    public x6(Application application, y6 screenProvider) {
        Intrinsics.d(application, "application");
        Intrinsics.d(screenProvider, "screenProvider");
        this.f41403a = application;
        this.f41404b = screenProvider;
    }

    public final void c() {
        this.f41403a.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityPaused(activity);
        this.f41404b.a(null);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityResumed(activity);
        this.f41404b.a(new WeakReference(activity));
    }
}
