package com.shakebugs.shake.internal;

import android.app.Activity;
import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s3 extends t3 {

    /* renamed from: a, reason: collision with root package name */
    private final Application f41084a;

    /* renamed from: b, reason: collision with root package name */
    private final p3 f41085b;

    public s3(Application application, p3 invocationLifecycleObserver) {
        Intrinsics.d(application, "application");
        Intrinsics.d(invocationLifecycleObserver, "invocationLifecycleObserver");
        this.f41084a = application;
        this.f41085b = invocationLifecycleObserver;
    }

    public final void c() {
        this.f41084a.registerActivityLifecycleCallbacks(this);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.d(activity, "activity");
        this.f41085b.a(activity);
        super.onActivityDestroyed(activity);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityPaused(activity);
        this.f41085b.b(activity);
    }

    @Override // com.shakebugs.shake.internal.t3, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.d(activity, "activity");
        super.onActivityResumed(activity);
        this.f41085b.c(activity);
    }
}
