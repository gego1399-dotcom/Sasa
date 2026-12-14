package io.sentry.flutter;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SafeReplayRecorderCallbacks implements ReplayRecorderCallbacks {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f49104c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final ReplayRecorderCallbacks f49105a;

    /* renamed from: b, reason: collision with root package name */
    public final int f49106b = f49104c.get();

    public SafeReplayRecorderCallbacks(ReplayRecorderCallbacks replayRecorderCallbacks) {
        this.f49105a = replayRecorderCallbacks;
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayConfigChanged(int i10, int i11, int i12) {
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayConfigChanged(i10, i11, i12);
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayPaused() {
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayPaused();
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayReset() {
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayReset();
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayResumed() {
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayResumed();
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayStarted(String replayId, boolean z5) {
        Intrinsics.d(replayId, "replayId");
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayStarted(replayId, z5);
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayStopped() {
        if (this.f49106b == f49104c.get()) {
            try {
                this.f49105a.replayStopped();
            } catch (Throwable th2) {
                Log.w("Sentry", "Replay recorder callback failed", th2);
            }
        }
    }
}
