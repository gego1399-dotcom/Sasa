package C2;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* renamed from: C2.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC0215h implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f2337g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2338a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f2339b = new int[1];

    /* renamed from: c, reason: collision with root package name */
    public EGLDisplay f2340c;

    /* renamed from: d, reason: collision with root package name */
    public EGLContext f2341d;

    /* renamed from: e, reason: collision with root package name */
    public EGLSurface f2342e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f2343f;

    public RunnableC0215h(Handler handler) {
        this.f2338a = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f2338a.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTexture surfaceTexture = this.f2343f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
