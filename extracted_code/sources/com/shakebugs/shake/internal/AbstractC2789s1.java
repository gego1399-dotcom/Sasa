package com.shakebugs.shake.internal;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.opengl.GLSurfaceView;
import android.view.SurfaceView;
import android.view.TextureView;
import java.nio.IntBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.shakebugs.shake.internal.s1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2789s1 {
    public static void a(SurfaceView surfaceView, Canvas canvas) {
        try {
            if (surfaceView.getWindowToken() == null || surfaceView.getHolder() == null || surfaceView.getHolder().getSurface() == null || !surfaceView.getHolder().getSurface().isValid()) {
                return;
            }
            surfaceView.getLocationOnScreen(new int[2]);
            Bitmap createBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            new y8().a(surfaceView, createBitmap);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawBitmap(createBitmap, r0[0], r0[1], paint);
            createBitmap.recycle();
        } catch (Exception e10) {
            d4.a("Failed to draw SurfaceView.", e10);
        }
    }

    public static void b(List list, Canvas canvas) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((SurfaceView) it.next(), canvas);
        }
    }

    public static void c(List list, Canvas canvas) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((TextureView) it.next(), canvas);
        }
    }

    public static void a(GLSurfaceView gLSurfaceView, Canvas canvas) {
        try {
            if (gLSurfaceView.getWindowToken() == null || gLSurfaceView.getHolder() == null || gLSurfaceView.getHolder().getSurface() == null || !gLSurfaceView.getHolder().getSurface().isValid()) {
                return;
            }
            gLSurfaceView.getLocationOnScreen(new int[2]);
            int width = gLSurfaceView.getWidth();
            int height = gLSurfaceView.getHeight();
            int i10 = width * height;
            int[] iArr = new int[i10];
            IntBuffer wrap = IntBuffer.wrap(iArr);
            wrap.position(0);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            gLSurfaceView.queueEvent(new T1(width, height, wrap, countDownLatch));
            countDownLatch.await();
            int[] iArr2 = new int[i10];
            int i11 = 0;
            int i12 = 0;
            while (i11 < height) {
                for (int i13 = 0; i13 < width; i13++) {
                    int i14 = iArr[(i11 * width) + i13];
                    iArr2[(((height - i12) - 1) * width) + i13] = (i14 & (-16711936)) | ((i14 << 16) & 16711680) | ((i14 >>> 16) & 255);
                }
                i11++;
                i12++;
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawBitmap(createBitmap, r0[0], r0[1], paint);
            createBitmap.recycle();
        } catch (Exception e10) {
            d4.a("Failed to draw GLSurfaceView.", e10);
        }
    }

    public static void a(List list, Canvas canvas) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((GLSurfaceView) it.next(), canvas);
        }
    }

    public static void a(TextureView textureView, Canvas canvas) {
        try {
            textureView.getLocationOnScreen(new int[2]);
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                canvas.drawBitmap(bitmap, r0[0], r0[1], paint);
                bitmap.recycle();
            }
        } catch (Exception e10) {
            d4.a("Failed to draw TextureView.", e10);
        }
    }
}
