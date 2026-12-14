package i3;

import C2.AbstractC0209b;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;

/* loaded from: classes3.dex */
public abstract class w implements DisplayManager.DisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final Choreographer f46818a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayManager f46819b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f46820c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public volatile long f46821d = -9223372036854775807L;

    public w(Choreographer choreographer, DisplayManager displayManager) {
        this.f46818a = choreographer;
        this.f46819b = displayManager;
    }

    public static w a(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        try {
            Choreographer choreographer = Choreographer.getInstance();
            return Build.VERSION.SDK_INT >= 33 ? new y(choreographer, displayManager) : new x(choreographer, displayManager);
        } catch (RuntimeException e10) {
            AbstractC0209b.h("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            return null;
        }
    }

    public abstract void b();

    public abstract void c();

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i10) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i10) {
    }
}
