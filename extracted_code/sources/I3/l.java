package i3;

import C2.AbstractC0209b;
import C2.C0217j;
import C2.P;
import C2.RunnableC0215h;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class l extends HandlerThread implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public RunnableC0215h f46765a;

    /* renamed from: b, reason: collision with root package name */
    public Handler f46766b;

    /* renamed from: c, reason: collision with root package name */
    public Error f46767c;

    /* renamed from: d, reason: collision with root package name */
    public RuntimeException f46768d;

    /* renamed from: e, reason: collision with root package name */
    public PlaceholderSurface f46769e;

    public final void a(int i10) {
        EGLSurface eglCreatePbufferSurface;
        this.f46765a.getClass();
        RunnableC0215h runnableC0215h = this.f46765a;
        int[] iArr = runnableC0215h.f2339b;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC2083t.n("eglGetDisplay failed", eglGetDisplay != null);
        int[] iArr2 = new int[2];
        AbstractC2083t.n("eglInitialize failed", EGL14.eglInitialize(eglGetDisplay, iArr2, 0, iArr2, 1));
        runnableC0215h.f2340c = eglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean eglChooseConfig = EGL14.eglChooseConfig(eglGetDisplay, RunnableC0215h.f2337g, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z5 = eglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(eglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        String str = P.f2293a;
        AbstractC2083t.n(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z5);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(runnableC0215h.f2340c, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC2083t.n("eglCreateContext failed", eglCreateContext != null);
        runnableC0215h.f2341d = eglCreateContext;
        EGLDisplay eGLDisplay = runnableC0215h.f2340c;
        if (i10 == 1) {
            eglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC2083t.n("eglCreatePbufferSurface failed", eglCreatePbufferSurface != null);
        }
        AbstractC2083t.n("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eglCreatePbufferSurface, eglCreatePbufferSurface, eglCreateContext));
        runnableC0215h.f2342e = eglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        AbstractC2083t.m();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        runnableC0215h.f2343f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(runnableC0215h);
        SurfaceTexture surfaceTexture2 = this.f46765a.f2343f;
        surfaceTexture2.getClass();
        this.f46769e = new PlaceholderSurface(this, surfaceTexture2, i10 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f46765a.getClass();
        RunnableC0215h runnableC0215h = this.f46765a;
        runnableC0215h.f2338a.removeCallbacks(runnableC0215h);
        try {
            SurfaceTexture surfaceTexture = runnableC0215h.f2343f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, runnableC0215h.f2339b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = runnableC0215h.f2340c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = runnableC0215h.f2340c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = runnableC0215h.f2342e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(runnableC0215h.f2340c, runnableC0215h.f2342e);
            }
            EGLContext eGLContext = runnableC0215h.f2341d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(runnableC0215h.f2340c, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = runnableC0215h.f2340c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(runnableC0215h.f2340c);
            }
            runnableC0215h.f2340c = null;
            runnableC0215h.f2341d = null;
            runnableC0215h.f2342e = null;
            runnableC0215h.f2343f = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        try {
            if (i10 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (C0217j e10) {
                    AbstractC0209b.d("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f46768d = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    AbstractC0209b.d("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f46767c = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    AbstractC0209b.d("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f46768d = e12;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i10 == 2) {
                try {
                    b();
                    return true;
                } catch (Throwable th2) {
                    try {
                        AbstractC0209b.d("PlaceholderSurface", "Failed to release placeholder surface", th2);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th3) {
            synchronized (this) {
                notify();
                throw th3;
            }
        }
    }
}
