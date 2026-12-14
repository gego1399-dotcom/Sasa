package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public final class G0 extends io.sentry.hints.c implements io.sentry.hints.b, io.sentry.hints.g {

    /* renamed from: d, reason: collision with root package name */
    public final long f48168d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f48169e;

    public G0(long j10, ILogger iLogger, long j11, boolean z5) {
        super(j10, iLogger);
        this.f48168d = j11;
        this.f48169e = z5;
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        return true;
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
    }

    @Override // io.sentry.hints.b
    public final boolean shouldEnrich() {
        return this.f48169e;
    }
}
