package io.sentry.util;

import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f49612a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f49613b;

    public i(WeakReference weakReference, String str) {
        this.f49612a = weakReference;
        this.f49613b = str;
    }

    public final Object a() {
        return this.f49612a;
    }

    public final Object b() {
        return this.f49613b;
    }
}
