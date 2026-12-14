package io.sentry;

import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface ISentryExecutorService {
    void a(long j10);

    boolean isClosed();

    Future schedule(Runnable runnable, long j10);

    Future submit(Runnable runnable);
}
