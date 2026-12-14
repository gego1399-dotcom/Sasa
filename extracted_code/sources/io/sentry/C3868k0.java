package io.sentry;

import java.util.concurrent.Future;

/* renamed from: io.sentry.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3868k0 implements ISentryExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public static final C3868k0 f49181a = new C3868k0();

    @Override // io.sentry.ISentryExecutorService
    public final void a(long j10) {
    }

    @Override // io.sentry.ISentryExecutorService
    public final boolean isClosed() {
        return false;
    }

    @Override // io.sentry.ISentryExecutorService
    public final Future schedule(Runnable runnable, long j10) {
        return new FutureC3845c();
    }

    @Override // io.sentry.ISentryExecutorService
    public final Future submit(Runnable runnable) {
        return new FutureC3845c();
    }
}
