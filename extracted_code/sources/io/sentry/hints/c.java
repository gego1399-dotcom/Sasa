package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryId;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f49121a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    public final long f49122b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f49123c;

    public c(long j10, ILogger iLogger) {
        this.f49122b = j10;
        this.f49123c = iLogger;
    }

    @Override // io.sentry.hints.f
    public final boolean d() {
        try {
            return this.f49121a.await(this.f49122b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f49123c.j(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e10);
            return false;
        }
    }

    public abstract boolean e(SentryId sentryId);

    public abstract void f(SentryId sentryId);
}
