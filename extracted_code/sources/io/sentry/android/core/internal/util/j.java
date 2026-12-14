package io.sentry.android.core.internal.util;

import P4.RunnableC0690i;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import io.sentry.android.core.N;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class j implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f48533a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f48534b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f48535c;

    public j(View view, Runnable runnable) {
        this.f48534b = new AtomicReference(view);
        this.f48535c = runnable;
    }

    public static void a(Activity activity, Runnable runnable, N n) {
        Window window = activity.getWindow();
        if (window != null) {
            View peekDecorView = window.peekDecorView();
            if (peekDecorView == null) {
                Window.Callback callback = window.getCallback();
                window.setCallback(new io.sentry.android.core.performance.i(callback != null ? callback : new io.sentry.android.core.internal.gestures.b(), new RunnableC0690i(window, callback, runnable, n, 2)));
            } else {
                j jVar = new j(peekDecorView, runnable);
                n.getClass();
                peekDecorView.getViewTreeObserver().addOnDrawListener(jVar);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        View view = (View) this.f48534b.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new i(this, view));
        this.f48533a.postAtFrontOfQueue(this.f48535c);
    }
}
