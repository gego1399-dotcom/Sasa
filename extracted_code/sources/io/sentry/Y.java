package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public final class Y implements IContinuousProfiler {

    /* renamed from: a, reason: collision with root package name */
    public static final Y f48062a = new Y();

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void b() {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void c(ProfileLifecycle profileLifecycle) {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void close(boolean z5) {
    }

    @Override // io.sentry.IContinuousProfiler
    public final SentryId d() {
        return SentryId.EMPTY_ID;
    }
}
