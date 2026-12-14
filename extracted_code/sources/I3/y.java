package i3;

import C2.P;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* loaded from: classes3.dex */
public final class y extends w implements Choreographer$VsyncCallback {

    /* renamed from: e, reason: collision with root package name */
    public final Handler f46822e;

    public y(Choreographer choreographer, DisplayManager displayManager) {
        super(choreographer, displayManager);
        this.f46822e = P.q(null);
    }

    @Override // i3.w
    public final void b() {
        this.f46819b.registerDisplayListener(this, P.q(null));
        this.f46818a.postVsyncCallback(this);
    }

    @Override // i3.w
    public final void c() {
        this.f46819b.unregisterDisplayListener(this);
        this.f46822e.removeCallbacksAndMessages(null);
        this.f46818a.removeVsyncCallback(this);
        this.f46820c = -9223372036854775807L;
        this.f46821d = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        if (i10 == 0) {
            this.f46818a.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f46820c = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.f46821d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.f46821d = -9223372036854775807L;
        }
        this.f46822e.postDelayed(new Ye.p(17, this), 500L);
    }
}
