package i3;

import C2.AbstractC0209b;
import C2.P;
import android.view.Choreographer;

/* loaded from: classes3.dex */
public final class x extends w implements Choreographer.FrameCallback {
    @Override // i3.w
    public final void b() {
        long j10;
        this.f46819b.registerDisplayListener(this, P.q(null));
        this.f46818a.postFrameCallback(this);
        if (this.f46819b.getDisplay(0) != null) {
            j10 = (long) (1.0E9d / r0.getRefreshRate());
        } else {
            AbstractC0209b.g("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            j10 = -9223372036854775807L;
        }
        this.f46821d = j10;
    }

    @Override // i3.w
    public final void c() {
        this.f46819b.unregisterDisplayListener(this);
        this.f46818a.removeFrameCallback(this);
        this.f46820c = -9223372036854775807L;
        this.f46821d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f46820c = j10;
        this.f46818a.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        long j10;
        if (i10 == 0) {
            this.f46818a.postFrameCallback(this);
            if (this.f46819b.getDisplay(0) != null) {
                j10 = (long) (1.0E9d / r5.getRefreshRate());
            } else {
                AbstractC0209b.g("VideoFrameReleaseHelper", "Unable to query display refresh rate");
                j10 = -9223372036854775807L;
            }
            this.f46821d = j10;
        }
    }
}
