package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public interface IContinuousProfiler {
    void a(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler);

    void b();

    void c(ProfileLifecycle profileLifecycle);

    void close(boolean z5);

    SentryId d();
}
