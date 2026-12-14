package io.sentry.android.core;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* renamed from: io.sentry.android.core.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3824n extends vd.l implements D {
    @Override // vd.l, io.sentry.metrics.a
    public final void close(boolean z5) {
        G.f48163e.d(this);
        super.close(z5);
    }

    @Override // io.sentry.android.core.D
    public final void e() {
    }

    @Override // io.sentry.android.core.D
    public final void f() {
        SentryOptions sentryOptions = (SentryOptions) this.f56806a;
        try {
            sentryOptions.getExecutorService().submit(new g3.n(4, this));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Failed to submit metrics flush in onBackground()", new Object[0]);
        }
    }
}
