package io.sentry.util.thread;

/* loaded from: classes4.dex */
public final class b implements IThreadChecker {

    /* renamed from: a, reason: collision with root package name */
    public static final long f49627a = Thread.currentThread().getId();

    /* renamed from: b, reason: collision with root package name */
    public static final b f49628b = new b();

    public static b d() {
        return f49628b;
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final boolean a() {
        return f49627a == Thread.currentThread().getId();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final String b() {
        return Thread.currentThread().getName();
    }

    @Override // io.sentry.util.thread.IThreadChecker
    public final long c() {
        return Thread.currentThread().getId();
    }
}
