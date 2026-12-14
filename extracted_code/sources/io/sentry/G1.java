package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class G1 extends io.sentry.hints.c implements io.sentry.hints.i, io.sentry.hints.l {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f47838d;

    public G1(long j10, ILogger iLogger) {
        super(j10, iLogger);
        this.f47838d = new AtomicReference();
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        SentryId sentryId2 = (SentryId) this.f47838d.get();
        return sentryId2 != null && sentryId2.equals(sentryId);
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
        this.f47838d.set(sentryId);
    }
}
