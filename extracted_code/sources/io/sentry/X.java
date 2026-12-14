package io.sentry;

import io.sentry.IConnectionStatusProvider;

/* loaded from: classes.dex */
public final class X implements IConnectionStatusProvider {
    @Override // io.sentry.IConnectionStatusProvider
    public final boolean N1(A a2) {
        return false;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final String O() {
        return null;
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final void Y1(A a2) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // io.sentry.IConnectionStatusProvider
    public final IConnectionStatusProvider.ConnectionStatus v0() {
        return IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
    }
}
