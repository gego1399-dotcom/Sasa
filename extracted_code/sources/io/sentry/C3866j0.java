package io.sentry;

import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* renamed from: io.sentry.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3866j0 implements ISentryClient {

    /* renamed from: a, reason: collision with root package name */
    public static final C3866j0 f49175a = new C3866j0();

    @Override // io.sentry.ISentryClient
    public final SentryId a(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId b(CheckIn checkIn, IScope iScope) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId c(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final void captureUserFeedback(UserFeedback userFeedback) {
    }

    @Override // io.sentry.ISentryClient
    public final void close(boolean z5) {
    }

    @Override // io.sentry.ISentryClient
    public final void e(Session session, Hint hint) {
    }

    @Override // io.sentry.ISentryClient
    public final SentryId f(Feedback feedback, Hint hint, IScope iScope) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final void flush(long j10) {
    }

    @Override // io.sentry.ISentryClient
    public final RateLimiter getRateLimiter() {
        return null;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId h(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final boolean isEnabled() {
        return false;
    }
}
