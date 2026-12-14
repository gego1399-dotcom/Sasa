package com.shakebugs.shake.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.Window;

/* loaded from: classes4.dex */
public class y8 implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: b, reason: collision with root package name */
    private static final Handler f41459b;

    /* renamed from: a, reason: collision with root package name */
    private int f41460a = -1;

    static {
        HandlerThread handlerThread = new HandlerThread("PixelCopyHelper");
        handlerThread.start();
        f41459b = new Handler(handlerThread.getLooper());
    }

    public int a(SurfaceView surfaceView, Bitmap bitmap) {
        int a2;
        synchronized (this) {
            PixelCopy.request(surfaceView, bitmap, this, f41459b);
            a2 = a();
        }
        return a2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public void onPixelCopyFinished(int i10) {
        synchronized (this) {
            this.f41460a = i10;
            notify();
        }
    }

    public int a(Window window, Bitmap bitmap) {
        int a2;
        synchronized (this) {
            PixelCopy.request(window, bitmap, this, f41459b);
            a2 = a();
        }
        return a2;
    }

    private int a() {
        try {
            wait(250L);
        } catch (InterruptedException unused) {
            d4.a("PixelCopy request didn't complete within 250ms");
        }
        return this.f41460a;
    }
}
