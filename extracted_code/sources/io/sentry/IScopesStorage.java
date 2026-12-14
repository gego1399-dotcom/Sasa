package io.sentry;

/* loaded from: classes.dex */
public interface IScopesStorage {
    ISentryLifecycleToken a(IScopes iScopes);

    void close();

    IScopes get();
}
