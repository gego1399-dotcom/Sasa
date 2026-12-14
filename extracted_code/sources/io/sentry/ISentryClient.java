package io.sentry;

import io.sentry.protocol.Feedback;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* loaded from: classes.dex */
public interface ISentryClient {
    SentryId a(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint);

    SentryId b(CheckIn checkIn, IScope iScope);

    SentryId c(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData);

    SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint);

    SentryId captureProfileChunk(ProfileChunk profileChunk);

    void captureUserFeedback(UserFeedback userFeedback);

    void close(boolean z5);

    default SentryId d(SentryEvent sentryEvent, IScope iScope) {
        return h(sentryEvent, iScope, null);
    }

    void e(Session session, Hint hint);

    SentryId f(Feedback feedback, Hint hint, IScope iScope);

    void flush(long j10);

    default SentryId g(String str, SentryLevel sentryLevel, IScope iScope) {
        SentryEvent sentryEvent = new SentryEvent();
        Message message = new Message();
        message.f49255a = str;
        sentryEvent.setMessage(message);
        sentryEvent.setLevel(sentryLevel);
        return d(sentryEvent, iScope);
    }

    RateLimiter getRateLimiter();

    SentryId h(SentryEvent sentryEvent, IScope iScope, Hint hint);

    boolean isEnabled();

    default boolean isHealthy() {
        return true;
    }
}
