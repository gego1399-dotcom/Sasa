package com.shakebugs.shake.internal;

import android.os.Bundle;
import java.nio.IntBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes4.dex */
public final class T1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40227a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f40229c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f40230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f40231e;

    public T1(int i10, int i11, IntBuffer intBuffer, CountDownLatch countDownLatch) {
        this.f40228b = i10;
        this.f40229c = i11;
        this.f40230d = intBuffer;
        this.f40231e = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f40227a) {
            case 0:
                EGL10 egl10 = (EGL10) EGLContext.getEGL();
                egl10.eglWaitGL();
                GL10 gl10 = (GL10) egl10.eglGetCurrentContext().getGL();
                gl10.glFinish();
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e10) {
                    d4.a("Thread sleep failed!", e10);
                }
                gl10.glReadPixels(0, 0, this.f40228b, this.f40229c, 6408, 5121, (IntBuffer) this.f40230d);
                ((CountDownLatch) this.f40231e).countDown();
                break;
            default:
                ((v.g) this.f40231e).f56525b.onActivityResized(this.f40228b, this.f40229c, (Bundle) this.f40230d);
                break;
        }
    }

    public T1(v.g gVar, int i10, int i11, Bundle bundle) {
        this.f40231e = gVar;
        this.f40228b = i10;
        this.f40229c = i11;
        this.f40230d = bundle;
    }
}
