package io.sentry.logger;

import io.sentry.L0;
import io.sentry.SentryOptions;

/* loaded from: classes.dex */
public final class d implements a, ILoggerBatchProcessorFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final d f49193a = new d();

    @Override // io.sentry.logger.ILoggerBatchProcessorFactory
    public a a(SentryOptions sentryOptions, L0 l02) {
        return new A8.a(sentryOptions, l02);
    }

    @Override // io.sentry.logger.a
    public void close(boolean z5) {
    }

    @Override // io.sentry.logger.a
    public void flush(long j10) {
    }
}
