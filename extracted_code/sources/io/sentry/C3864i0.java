package io.sentry;

/* renamed from: io.sentry.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3864i0 implements IScopesStorage {

    /* renamed from: a, reason: collision with root package name */
    public static final C3864i0 f49142a = new C3864i0();

    @Override // io.sentry.IScopesStorage
    public final ISentryLifecycleToken a(IScopes iScopes) {
        return C3861h0.f49119a;
    }

    @Override // io.sentry.IScopesStorage
    public final void close() {
    }

    @Override // io.sentry.IScopesStorage
    public final IScopes get() {
        return C3858g0.f49116b;
    }
}
