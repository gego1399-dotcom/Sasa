package io.sentry;

/* renamed from: io.sentry.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3871m implements ISentryLifecycleToken {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f49194a;

    public C3871m(IScopes iScopes) {
        this.f49194a = iScopes;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C3873n.f49198a.set(this.f49194a);
    }
}
