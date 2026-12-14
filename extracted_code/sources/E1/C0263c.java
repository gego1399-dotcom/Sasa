package E1;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* renamed from: E1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0263c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public Object f3676a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f3677b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3678c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3679d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3680e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3681f = false;

    public C0263c(Activity activity) {
        this.f3677b = activity;
        this.f3678c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f3677b == activity) {
            this.f3677b = null;
            this.f3680e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f3680e || this.f3681f || this.f3679d) {
            return;
        }
        Object obj = this.f3676a;
        try {
            Object obj2 = AbstractC0264d.f3686c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f3678c) {
                AbstractC0264d.f3690g.postAtFrontOfQueue(new md.K(8, AbstractC0264d.f3685b.get(activity), obj2));
                this.f3681f = true;
                this.f3676a = null;
            }
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f3677b == activity) {
            this.f3679d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
