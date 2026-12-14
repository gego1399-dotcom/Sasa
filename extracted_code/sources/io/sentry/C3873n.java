package io.sentry;

/* renamed from: io.sentry.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3873n implements IScopesStorage {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f49198a = new ThreadLocal();

    @Override // io.sentry.IScopesStorage
    public final ISentryLifecycleToken a(IScopes iScopes) {
        IScopes iScopes2 = get();
        f49198a.set(iScopes);
        return new C3871m(iScopes2);
    }

    @Override // io.sentry.IScopesStorage
    public final void close() {
        f49198a.remove();
    }

    @Override // io.sentry.IScopesStorage
    public final IScopes get() {
        return (IScopes) f49198a.get();
    }
}
