package com.shakebugs.shake.internal;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class y6 {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference f41458a;

    public final WeakReference a() {
        return this.f41458a;
    }

    public final String b() {
        Activity activity;
        WeakReference weakReference = this.f41458a;
        String simpleName = (weakReference == null || (activity = (Activity) weakReference.get()) == null) ? null : activity.getClass().getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public final boolean c() {
        WeakReference weakReference = this.f41458a;
        return oa.d(weakReference != null ? (Activity) weakReference.get() : null);
    }

    public final void a(WeakReference weakReference) {
        this.f41458a = weakReference;
    }
}
