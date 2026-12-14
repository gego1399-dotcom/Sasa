package io.sentry.flutter;

import android.os.Handler;
import android.os.Looper;
import i3.RunnableC3658B;
import io.sentry.android.replay.Recorder;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements Recorder {

    /* renamed from: a, reason: collision with root package name */
    public final ReplayRecorderCallbacks f49110a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayIntegration f49111b;

    public c(SafeReplayRecorderCallbacks callbacks, ReplayIntegration integration) {
        Intrinsics.d(callbacks, "callbacks");
        Intrinsics.d(integration, "integration");
        this.f49110a = callbacks;
        this.f49111b = integration;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        stop();
    }

    @Override // io.sentry.android.replay.Recorder
    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        new Handler(Looper.getMainLooper()).post(new RunnableC3658B(15, this, screenshotRecorderConfig));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void pause() {
        new Handler(Looper.getMainLooper()).post(new b(this, 1));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void reset() {
        new Handler(Looper.getMainLooper()).post(new b(this, 4));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void resume() {
        new Handler(Looper.getMainLooper()).post(new b(this, 3));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void start() {
        new Handler(Looper.getMainLooper()).post(new b(this, 0));
    }

    @Override // io.sentry.android.replay.Recorder
    public final void stop() {
        new Handler(Looper.getMainLooper()).post(new b(this, 2));
    }
}
