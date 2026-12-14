package io.sentry.android.core;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f48267a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f48268b;

    public W(Activity activity, A0 a02) {
        this.f48267a = new WeakReference(activity);
        this.f48268b = new WeakReference(a02);
    }
}
