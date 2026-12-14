package com.shakebugs.shake.internal;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* renamed from: com.shakebugs.shake.internal.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C2760l {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference f40781a = null;

    public Activity a() {
        WeakReference weakReference = this.f40781a;
        if (weakReference == null) {
            return null;
        }
        Activity activity = (Activity) weakReference.get();
        if (a(activity)) {
            return activity;
        }
        return null;
    }

    public void b(Activity activity) {
        this.f40781a = new WeakReference(activity);
    }

    private boolean a(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
