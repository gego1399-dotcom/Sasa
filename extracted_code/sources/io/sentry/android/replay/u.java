package io.sentry.android.replay;

import D4.AbstractC0257e;
import Uj.o0;
import android.view.View;
import android.view.ViewOverlay;
import android.view.ViewTreeObserver;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48930a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f48931b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f48932c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.android.replay.util.b f48933d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f48934e;

    /* renamed from: f, reason: collision with root package name */
    public final io.sentry.android.replay.screenshot.j f48935f;

    public u(SentryOptions options, ReplayIntegration replayIntegration, ScreenshotRecorderConfig screenshotRecorderConfig, E e10) {
        io.sentry.android.replay.screenshot.j cVar;
        Intrinsics.d(options, "options");
        this.f48930a = options;
        this.f48932c = new AtomicBoolean(true);
        io.sentry.android.replay.util.b bVar = new io.sentry.android.replay.util.b();
        this.f48933d = bVar;
        this.f48934e = new AtomicBoolean(false);
        int i10 = t.f48929a[options.getSessionReplay().getScreenshotStrategy().ordinal()];
        if (i10 == 1) {
            cVar = new io.sentry.android.replay.screenshot.c(options, replayIntegration, screenshotRecorderConfig, e10);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new io.sentry.android.replay.screenshot.i(e10, replayIntegration, options, screenshotRecorderConfig, bVar, new o0(15, this));
        }
        this.f48935f = cVar;
    }

    public final void a(View root) {
        Intrinsics.d(root, "root");
        WeakReference weakReference = this.f48931b;
        c(weakReference != null ? (View) weakReference.get() : null);
        WeakReference weakReference2 = this.f48931b;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.f48931b = new WeakReference(root);
        AbstractC0257e.b(root, this);
        this.f48934e.set(true);
        this.f48935f.onContentChanged();
    }

    public final void b() {
        SentryOptions sentryOptions = this.f48930a;
        boolean isDebug = sentryOptions.getSessionReplay().isDebug();
        AtomicBoolean atomicBoolean = this.f48932c;
        if (isDebug) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing screenshot, isCapturing: %s", Boolean.valueOf(atomicBoolean.get()));
        }
        if (!atomicBoolean.get()) {
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "ScreenshotRecorder is paused, not capturing screenshot", new Object[0]);
                return;
            }
            return;
        }
        boolean isDebug2 = sentryOptions.getSessionReplay().isDebug();
        io.sentry.android.replay.screenshot.j jVar = this.f48935f;
        AtomicBoolean atomicBoolean2 = this.f48934e;
        if (isDebug2) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing screenshot, contentChanged: %s, lastCaptureSuccessful: %s", Boolean.valueOf(atomicBoolean2.get()), Boolean.valueOf(jVar.a()));
        }
        if (!atomicBoolean2.get()) {
            jVar.b();
            return;
        }
        WeakReference weakReference = this.f48931b;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (com.bumptech.glide.c.y(view) == null) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            atomicBoolean2.set(false);
            jVar.c(view);
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to capture replay recording", th2);
        }
    }

    public final void c(View view) {
        ViewOverlay overlay;
        if (this.f48930a.getReplayController().getDebugMaskingEnabled() && view != null && (overlay = view.getOverlay()) != null) {
            overlay.remove(this.f48933d);
        }
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(this);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        if (this.f48932c.get()) {
            WeakReference weakReference = this.f48931b;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0 || !view.isShown()) {
                this.f48930a.getLogger().n(SentryLevel.DEBUG, "Root view is invalid, not capturing screenshot", new Object[0]);
            } else {
                this.f48934e.set(true);
                this.f48935f.onContentChanged();
            }
        }
    }
}
