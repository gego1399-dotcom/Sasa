package androidx.media3.exoplayer.video;

import C2.AbstractC0209b;
import C2.C0217j;
import C2.RunnableC0215h;
import P4.y;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import com.google.android.gms.internal.auth.AbstractC2083t;
import i3.l;

/* loaded from: classes3.dex */
public final class PlaceholderSurface extends Surface {

    /* renamed from: d, reason: collision with root package name */
    public static int f21865d;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f21866e;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f21867a;

    /* renamed from: b, reason: collision with root package name */
    public final l f21868b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21869c;

    public PlaceholderSurface(l lVar, SurfaceTexture surfaceTexture, boolean z5) {
        super(surfaceTexture);
        this.f21868b = lVar;
        this.f21867a = z5;
    }

    public static synchronized boolean a() {
        int i10;
        boolean z5;
        synchronized (PlaceholderSurface.class) {
            try {
                if (!f21866e) {
                    try {
                    } catch (C0217j e10) {
                        AbstractC0209b.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e10.getMessage());
                    }
                    if (AbstractC2083t.B("EGL_EXT_protected_content")) {
                        i10 = AbstractC2083t.B("EGL_KHR_surfaceless_context") ? 1 : 2;
                        f21865d = i10;
                        f21866e = true;
                    }
                    i10 = 0;
                    f21865d = i10;
                    f21866e = true;
                }
                z5 = f21865d != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    public static PlaceholderSurface b(boolean z5) {
        boolean z6 = false;
        y.x(!z5 || a());
        l lVar = new l("ExoPlayer:PlaceholderSurface");
        int i10 = z5 ? f21865d : 0;
        lVar.start();
        Handler handler = new Handler(lVar.getLooper(), lVar);
        lVar.f46766b = handler;
        lVar.f46765a = new RunnableC0215h(handler);
        synchronized (lVar) {
            lVar.f46766b.obtainMessage(1, i10, 0).sendToTarget();
            while (lVar.f46769e == null && lVar.f46768d == null && lVar.f46767c == null) {
                try {
                    lVar.wait();
                } catch (InterruptedException unused) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = lVar.f46768d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = lVar.f46767c;
        if (error != null) {
            throw error;
        }
        PlaceholderSurface placeholderSurface = lVar.f46769e;
        placeholderSurface.getClass();
        return placeholderSurface;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f21868b) {
            try {
                if (!this.f21869c) {
                    l lVar = this.f21868b;
                    lVar.f46766b.getClass();
                    lVar.f46766b.sendEmptyMessage(2);
                    this.f21869c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
