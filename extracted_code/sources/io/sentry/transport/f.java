package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.Closeable;

/* loaded from: classes.dex */
public interface f extends Closeable {
    void W(SentryEnvelope sentryEnvelope, Hint hint);

    void close(boolean z5);

    void flush(long j10);

    RateLimiter getRateLimiter();

    default boolean isHealthy() {
        return true;
    }
}
