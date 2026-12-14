package io.sentry.android.core;

import D4.AbstractC0257e;
import android.app.Activity;
import android.view.View;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryTransaction;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ScreenshotEventProcessor implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48214a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48215b;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f48217d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f48218e = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.h f48216c = new io.sentry.android.core.internal.util.h(2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, N n, boolean z5) {
        this.f48214a = sentryAndroidOptions;
        this.f48215b = n;
        this.f48217d = z5;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            io.sentry.util.a.a("Screenshot");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0157, code lost:
    
        if (r11 == null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.SentryEvent b(io.sentry.SentryEvent r16, io.sentry.Hint r17) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ScreenshotEventProcessor.b(io.sentry.SentryEvent, io.sentry.Hint):io.sentry.SentryEvent");
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    public final io.sentry.android.replay.viewhierarchy.g d(Activity activity) {
        SentryAndroidOptions sentryAndroidOptions = this.f48214a;
        try {
            View rootView = (activity.getWindow() == null || activity.getWindow().peekDecorView() == null || activity.getWindow().peekDecorView().getRootView() == null) ? null : activity.getWindow().peekDecorView().getRootView();
            if (rootView == null) {
                return null;
            }
            io.sentry.android.replay.viewhierarchy.g H4 = io.sentry.config.a.H(rootView, null, sentryAndroidOptions.getScreenshot());
            AbstractC0257e.q(rootView, H4, sentryAndroidOptions.getScreenshot(), sentryAndroidOptions.getLogger(), null);
            return H4;
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to build view hierarchy", th2);
            return null;
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 10000L;
    }
}
