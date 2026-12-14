package com.google.android.gms.common.api.internal;

import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.common.api.internal.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2036h extends ActivityLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f28884a;

    public C2036h(C2031c c2031c) {
        this.f28884a = new WeakReference(c2031c);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        C2031c c2031c = (C2031c) this.f28884a.get();
        if (c2031c == null) {
            throw new IllegalStateException("The target activity has already been GC'd");
        }
        synchronized (c2031c) {
            c2031c.f28877a.add(runnable);
        }
        return this;
    }
}
