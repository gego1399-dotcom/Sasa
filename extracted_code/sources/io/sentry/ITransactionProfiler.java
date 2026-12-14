package io.sentry;

import java.util.List;

/* loaded from: classes.dex */
public interface ITransactionProfiler {
    void a(ITransaction iTransaction);

    void close();

    ProfilingTraceData d(v1 v1Var, List list, SentryOptions sentryOptions);

    boolean isRunning();

    void start();
}
