package io.sentry.transport;

/* loaded from: classes.dex */
public final class d implements ICurrentDateProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final d f49560a = new d();

    @Override // io.sentry.transport.ICurrentDateProvider
    public final long b() {
        return System.currentTimeMillis();
    }
}
