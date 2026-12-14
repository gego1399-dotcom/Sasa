package io.sentry.android.core.internal.util;

import D4.AbstractC0257e;
import Od.x;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48545c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f48543a = i10;
        this.f48544b = obj;
        this.f48545c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i10) {
        switch (this.f48543a) {
            case 0:
                AtomicInteger atomicInteger = (AtomicInteger) this.f48544b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f48545c;
                atomicInteger.set(i10);
                countDownLatch.countDown();
                break;
            case 1:
                io.sentry.android.replay.screenshot.i iVar = (io.sentry.android.replay.screenshot.i) this.f48544b;
                View view = (View) this.f48545c;
                AtomicBoolean atomicBoolean = iVar.n;
                AtomicBoolean atomicBoolean2 = iVar.f48912j;
                AtomicInteger atomicInteger2 = iVar.m;
                SentryOptions sentryOptions = iVar.f48904b;
                if (!atomicBoolean.get()) {
                    if (i10 == 0) {
                        boolean z5 = iVar.f48914l.get();
                        if (z5 && atomicInteger2.incrementAndGet() <= 1) {
                            sentryOptions.getLogger().n(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
                            atomicBoolean2.set(false);
                            iVar.h();
                            break;
                        } else {
                            try {
                                SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
                                Intrinsics.c(sessionReplay, "getSessionReplay(...)");
                                io.sentry.android.replay.viewhierarchy.g H4 = io.sentry.config.a.H(view, null, sessionReplay);
                                ArrayList arrayList = sentryOptions.getSessionReplay().isCaptureSurfaceViews() ? new ArrayList() : null;
                                SentryReplayOptions sessionReplay2 = sentryOptions.getSessionReplay();
                                Intrinsics.c(sessionReplay2, "getSessionReplay(...)");
                                ILogger logger = sentryOptions.getLogger();
                                Intrinsics.c(logger, "getLogger(...)");
                                AbstractC0257e.q(view, H4, sessionReplay2, logger, arrayList);
                                if (arrayList != null && !arrayList.isEmpty()) {
                                    iVar.f48907e.invoke();
                                    iVar.e(view, arrayList, H4, !z5);
                                    break;
                                }
                                if (iVar.f48908f.submit(new io.sentry.android.replay.util.d(new x(1, iVar, view, H4, z5), "screenshot_recorder.mask")) == null) {
                                    iVar.h();
                                    break;
                                }
                            } catch (RuntimeException e10) {
                                sentryOptions.getLogger().j(SentryLevel.WARNING, "Failed to process replay frame", e10);
                                iVar.h();
                                return;
                            }
                        }
                    } else {
                        sentryOptions.getLogger().n(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i10));
                        atomicInteger2.set(0);
                        atomicBoolean2.set(false);
                        iVar.h();
                        break;
                    }
                } else {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
                    iVar.h();
                    break;
                }
                break;
            default:
                Bitmap bitmap = (Bitmap) this.f48544b;
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f48545c;
                Handler handler = new Handler(Looper.getMainLooper());
                if (i10 != 0) {
                    handler.post(new H1.j(i10, 8, aVar));
                    break;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    handler.post(new q9.j(7, aVar, byteArrayOutputStream));
                    break;
                }
        }
    }
}
