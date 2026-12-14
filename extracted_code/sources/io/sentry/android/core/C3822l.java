package io.sentry.android.core;

import io.sentry.L0;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* renamed from: io.sentry.android.core.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3822l extends A8.a implements D {
    public C3822l(SentryOptions sentryOptions, L0 l02) {
        super(sentryOptions, l02);
        G.f48163e.a(this);
    }

    @Override // A8.a, io.sentry.logger.a
    public final void close(boolean z5) {
        G.f48163e.d(this);
        super.close(z5);
    }

    @Override // io.sentry.android.core.D
    public final void e() {
    }

    @Override // io.sentry.android.core.D
    public final void f() {
        SentryOptions sentryOptions = (SentryOptions) this.f691c;
        try {
            sentryOptions.getExecutorService().submit(new g3.n(3, this));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Failed to submit log flush in onBackground()", new Object[0]);
        }
    }
}
