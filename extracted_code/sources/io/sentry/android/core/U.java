package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class U implements io.sentry.hints.d, io.sentry.hints.h, io.sentry.hints.k, io.sentry.hints.f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f48250a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f48251b;

    /* renamed from: c, reason: collision with root package name */
    public CountDownLatch f48252c;

    /* renamed from: d, reason: collision with root package name */
    public final long f48253d;

    /* renamed from: e, reason: collision with root package name */
    public final ILogger f48254e;

    public U(long j10, ILogger iLogger) {
        f();
        this.f48253d = j10;
        io.sentry.util.a.p(iLogger, "ILogger is required.");
        this.f48254e = iLogger;
    }

    @Override // io.sentry.hints.h
    public final boolean a() {
        return this.f48250a;
    }

    @Override // io.sentry.hints.k
    public final void b(boolean z5) {
        this.f48251b = z5;
        this.f48252c.countDown();
    }

    @Override // io.sentry.hints.h
    public final void c(boolean z5) {
        this.f48250a = z5;
    }

    @Override // io.sentry.hints.f
    public final boolean d() {
        try {
            return this.f48252c.await(this.f48253d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f48254e.j(SentryLevel.ERROR, "Exception while awaiting on lock.", e10);
            return false;
        }
    }

    @Override // io.sentry.hints.k
    public final boolean e() {
        return this.f48251b;
    }

    public final void f() {
        this.f48252c = new CountDownLatch(1);
        this.f48250a = false;
        this.f48251b = false;
    }
}
