package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* loaded from: classes4.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public static final h f49567a = new h();

    @Override // io.sentry.transport.f
    public final void W(SentryEnvelope sentryEnvelope, Hint hint) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // io.sentry.transport.f
    public final void flush(long j10) {
    }

    @Override // io.sentry.transport.f
    public final RateLimiter getRateLimiter() {
        return null;
    }

    @Override // io.sentry.transport.f
    public final void close(boolean z5) {
    }
}
