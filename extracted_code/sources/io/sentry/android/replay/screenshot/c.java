package io.sentry.android.replay.screenshot;

import Uj.o0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.E;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements j {

    /* renamed from: a, reason: collision with root package name */
    public final E f48866a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayIntegration f48867b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f48868c;

    /* renamed from: d, reason: collision with root package name */
    public final ScreenshotRecorderConfig f48869d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Bitmap f48870e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f48871f;

    /* renamed from: g, reason: collision with root package name */
    public final AutoClosableReentrantLock f48872g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f48873h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f48874i;

    /* renamed from: j, reason: collision with root package name */
    public final k f48875j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f48876k;

    /* renamed from: l, reason: collision with root package name */
    public final SurfaceTexture f48877l;
    public final Surface m;
    public final a n;

    public c(SentryOptions options, ReplayIntegration replayIntegration, ScreenshotRecorderConfig screenshotRecorderConfig, E e10) {
        Intrinsics.d(options, "options");
        this.f48866a = e10;
        this.f48867b = replayIntegration;
        this.f48868c = options;
        this.f48869d = screenshotRecorderConfig;
        this.f48871f = new AtomicReference(null);
        this.f48872g = new AutoClosableReentrantLock();
        this.f48873h = LazyKt.a(kotlin.j.f50884b, new o0(16, this));
        this.f48874i = new AtomicBoolean(false);
        this.f48875j = new k();
        this.f48876k = new AtomicBoolean(false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(false);
        surfaceTexture.setDefaultBufferSize(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight());
        this.f48877l = surfaceTexture;
        this.m = new Surface(surfaceTexture);
        io.sentry.util.a.a("ReplayCanvasStrategy");
        this.n = new a(this, 0);
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final boolean a() {
        return this.f48874i.get();
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void b() {
        Bitmap bitmap;
        if (!this.f48874i.get() || (bitmap = this.f48870e) == null || bitmap.isRecycled()) {
            return;
        }
        this.f48867b.onScreenshotRecorded(bitmap);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.android.replay.screenshot.j
    public final void c(View view) {
        AtomicBoolean atomicBoolean = this.f48876k;
        if (atomicBoolean.get()) {
            return;
        }
        Picture picture = new Picture();
        ScreenshotRecorderConfig screenshotRecorderConfig = this.f48869d;
        Canvas beginRecording = picture.beginRecording(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight());
        Intrinsics.c(beginRecording, "beginRecording(...)");
        k kVar = this.f48875j;
        kVar.getClass();
        kVar.f48921a = beginRecording;
        kVar.setMatrix((Matrix) this.f48873h.getValue());
        view.draw(kVar);
        picture.endRecording();
        if (atomicBoolean.get()) {
            return;
        }
        this.f48871f.set(picture);
        d(this.f48866a.c(), new io.sentry.android.replay.util.d(this.n, "screenshot_recorder.canvas"));
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void close() {
        this.f48876k.set(true);
        d(this.f48866a.c(), new io.sentry.android.replay.util.d(new a(this, 1), "CanvasStrategy.close"));
        this.f48871f.getAndSet(null);
    }

    public final void d(Handler handler, io.sentry.android.replay.util.d dVar) {
        Intrinsics.d(handler, "<this>");
        try {
            handler.post(dVar);
        } catch (Throwable th2) {
            this.f48868c.getLogger().j(SentryLevel.ERROR, "Canvas Strategy: failed to post runnable " + dVar.f48948a, th2);
        }
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void onContentChanged() {
    }
}
