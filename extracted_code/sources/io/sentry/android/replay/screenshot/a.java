package io.sentry.android.replay.screenshot;

import Rd.A0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.view.PixelCopy;
import android.view.Surface;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48863a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f48864b;

    public /* synthetic */ a(c cVar, int i10) {
        this.f48863a = i10;
        this.f48864b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48863a) {
            case 0:
                final c cVar = this.f48864b;
                if (cVar.f48876k.get()) {
                    cVar.f48868c.getLogger().n(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
                    return;
                }
                Picture picture = (Picture) cVar.f48871f.getAndSet(null);
                if (picture == null) {
                    return;
                }
                try {
                    Canvas lockHardwareCanvas = cVar.m.lockHardwareCanvas();
                    try {
                        lockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                        picture.draw(lockHardwareCanvas);
                        cVar.m.unlockCanvasAndPost(lockHardwareCanvas);
                        if (cVar.f48870e == null) {
                            AutoClosableReentrantLock autoClosableReentrantLock = cVar.f48872g;
                            autoClosableReentrantLock.a();
                            try {
                                if (cVar.f48870e == null) {
                                    cVar.f48870e = Bitmap.createBitmap(cVar.f48869d.getRecordingWidth(), cVar.f48869d.getRecordingHeight(), Bitmap.Config.RGB_565);
                                }
                                Unit unit = Unit.INSTANCE;
                                A0.n(autoClosableReentrantLock, null);
                            } finally {
                            }
                        }
                        if (cVar.f48876k.get()) {
                            cVar.f48868c.getLogger().n(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                            return;
                        }
                        Surface surface = cVar.m;
                        Bitmap bitmap = cVar.f48870e;
                        Intrinsics.checkNotNull(bitmap);
                        PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.b
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i10) {
                                c cVar2 = c.this;
                                if (cVar2.f48876k.get()) {
                                    cVar2.f48868c.getLogger().n(SentryLevel.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
                                    return;
                                }
                                if (i10 != 0) {
                                    cVar2.f48868c.getLogger().n(SentryLevel.ERROR, j0.f.f(i10, "Canvas Strategy: PixelCopy failed with code "), new Object[0]);
                                    cVar2.f48874i.set(false);
                                    return;
                                }
                                cVar2.f48874i.set(true);
                                Bitmap bitmap2 = cVar2.f48870e;
                                if (bitmap2 == null || bitmap2.isRecycled()) {
                                    return;
                                }
                                cVar2.f48867b.onScreenshotRecorded(bitmap2);
                            }
                        }, cVar.f48866a.c());
                        return;
                    } catch (Throwable th2) {
                        cVar.m.unlockCanvasAndPost(lockHardwareCanvas);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    cVar.f48868c.getLogger().j(SentryLevel.ERROR, "Canvas Strategy: picture render failed", th3);
                    cVar.f48874i.set(false);
                    return;
                }
            default:
                c cVar2 = this.f48864b;
                Bitmap bitmap2 = cVar2.f48870e;
                if (bitmap2 != null) {
                    synchronized (bitmap2) {
                        try {
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } finally {
                        }
                    }
                }
                cVar2.m.release();
                cVar2.f48877l.release();
                return;
        }
    }
}
