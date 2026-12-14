package io.sentry.android.replay.screenshot;

import B.a1;
import Kl.m;
import Uj.o0;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.l;
import io.sentry.android.replay.E;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.MainLooperHandler;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final ReplayIntegration f48903a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f48904b;

    /* renamed from: c, reason: collision with root package name */
    public final ScreenshotRecorderConfig f48905c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.android.replay.util.b f48906d;

    /* renamed from: e, reason: collision with root package name */
    public final o0 f48907e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f48908f;

    /* renamed from: g, reason: collision with root package name */
    public final MainLooperHandler f48909g;

    /* renamed from: h, reason: collision with root package name */
    public final Bitmap f48910h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f48911i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicBoolean f48912j;

    /* renamed from: k, reason: collision with root package name */
    public final m f48913k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f48914l;
    public final AtomicInteger m;
    public final AtomicBoolean n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f48915o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f48916p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f48917q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f48918r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f48919s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f48920t;
    public final int[] u;

    public i(E e10, ReplayIntegration replayIntegration, SentryOptions options, ScreenshotRecorderConfig screenshotRecorderConfig, io.sentry.android.replay.util.b bVar, o0 o0Var) {
        Intrinsics.d(options, "options");
        this.f48903a = replayIntegration;
        this.f48904b = options;
        this.f48905c = screenshotRecorderConfig;
        this.f48906d = bVar;
        this.f48907e = o0Var;
        this.f48908f = e10.f48727e;
        this.f48909g = e10.f48726d;
        Bitmap createBitmap = Bitmap.createBitmap(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight(), options.getSessionReplay().isCaptureSurfaceViews() ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Intrinsics.c(createBitmap, "createBitmap(...)");
        this.f48910h = createBitmap;
        kotlin.j jVar = kotlin.j.f50884b;
        this.f48911i = LazyKt.a(jVar, new h(this, 0));
        this.f48912j = new AtomicBoolean(false);
        this.f48913k = new m();
        this.f48914l = new AtomicBoolean(false);
        this.m = new AtomicInteger(0);
        this.n = new AtomicBoolean(false);
        this.f48915o = new AtomicBoolean(false);
        this.f48916p = LazyKt.a(jVar, g.f48900c);
        this.f48917q = LazyKt.a(jVar, new h(this, 1));
        this.f48918r = new Rect();
        this.f48919s = new RectF();
        this.f48920t = new int[2];
        this.u = new int[2];
    }

    public static final void f(AtomicInteger atomicInteger, i iVar, View view, a1[] a1VarArr, io.sentry.android.replay.viewhierarchy.g gVar, int i10, int i11, boolean z5) {
        if (atomicInteger.decrementAndGet() == 0 && iVar.f48908f.submit(new io.sentry.android.replay.util.d(new f(iVar, a1VarArr, i10, i11, view, gVar, z5), "screenshot_recorder.composite")) == null) {
            for (a1 a1Var : a1VarArr) {
                if (a1Var != null) {
                    Bitmap bitmap = (Bitmap) a1Var.f1120d;
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            }
            iVar.h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final boolean a() {
        return this.f48912j.get();
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void b() {
        if (this.f48915o.compareAndSet(false, true)) {
            if (!this.f48912j.get() || this.f48910h.isRecycled()) {
                h();
                return;
            }
            if (this.f48908f.submit(new io.sentry.android.replay.util.d(new d(this, 1), "PixelCopyStrategy.emit")) == null) {
                h();
            }
        }
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void c(View view) {
        Window y6 = com.bumptech.glide.c.y(view);
        SentryOptions sentryOptions = this.f48904b;
        if (y6 == null) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (!this.f48915o.compareAndSet(false, true)) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "PixelCopyStrategy capture is already in flight, skipping", new Object[0]);
            this.f48907e.invoke();
            return;
        }
        if (this.n.get()) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            h();
            return;
        }
        try {
            this.f48914l.set(false);
            PixelCopy.request(y6, this.f48910h, new l(1, this, view), this.f48909g.f48936a);
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to capture replay recording", th2);
            this.m.set(0);
            this.f48912j.set(false);
            h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void close() {
        this.n.set(true);
        this.m.set(0);
        g();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
    public final void d(View view, io.sentry.android.replay.viewhierarchy.g gVar, boolean z5) {
        boolean z6 = this.n.get();
        SentryOptions sentryOptions = this.f48904b;
        if (!z6) {
            Bitmap bitmap = this.f48910h;
            if (!bitmap.isRecycled()) {
                List a2 = this.f48913k.a(bitmap, gVar, (Matrix) this.f48911i.getValue());
                if (sentryOptions.getReplayController().getDebugMaskingEnabled()) {
                    this.f48909g.a(new Ch.b(this, view, a2, 27));
                }
                this.f48903a.onScreenshotRecorded(bitmap);
                this.f48912j.set(true);
                this.f48914l.set(false);
                if (z5) {
                    this.m.set(0);
                    return;
                }
                return;
            }
        }
        sentryOptions.getLogger().n(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(final android.view.View r19, java.util.ArrayList r20, final io.sentry.android.replay.viewhierarchy.g r21, final boolean r22) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.screenshot.i.e(android.view.View, java.util.ArrayList, io.sentry.android.replay.viewhierarchy.g, boolean):void");
    }

    public final void g() {
        if (this.f48915o.compareAndSet(false, true)) {
            io.sentry.android.replay.util.d dVar = new io.sentry.android.replay.util.d(new d(this, 0), "PixelCopyStrategy.close");
            if (this.f48908f.submit(dVar) == null) {
                dVar.run();
            }
        }
    }

    public final void h() {
        this.f48915o.set(false);
        if (this.n.get()) {
            g();
        }
    }

    @Override // io.sentry.android.replay.screenshot.j
    public final void onContentChanged() {
        this.f48914l.set(true);
    }
}
