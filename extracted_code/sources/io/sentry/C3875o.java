package io.sentry;

import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3875o implements io.sentry.hints.d, io.sentry.hints.h, io.sentry.hints.k, io.sentry.hints.f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f49200a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f49201b = false;

    /* renamed from: c, reason: collision with root package name */
    public final CountDownLatch f49202c = new CountDownLatch(1);

    /* renamed from: d, reason: collision with root package name */
    public final long f49203d;

    /* renamed from: e, reason: collision with root package name */
    public final ILogger f49204e;

    /* renamed from: f, reason: collision with root package name */
    public final String f49205f;

    /* renamed from: g, reason: collision with root package name */
    public final Queue f49206g;

    public C3875o(long j10, ILogger iLogger, String str, C1 c12) {
        this.f49203d = j10;
        this.f49205f = str;
        this.f49206g = c12;
        this.f49204e = iLogger;
    }

    @Override // io.sentry.hints.h
    public final boolean a() {
        return this.f49200a;
    }

    @Override // io.sentry.hints.k
    public final void b(boolean z5) {
        this.f49201b = z5;
        this.f49202c.countDown();
    }

    @Override // io.sentry.hints.h
    public final void c(boolean z5) {
        this.f49200a = z5;
    }

    @Override // io.sentry.hints.f
    public final boolean d() {
        try {
            return this.f49202c.await(this.f49203d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f49204e.j(SentryLevel.ERROR, "Exception while awaiting on lock.", e10);
            return false;
        }
    }

    @Override // io.sentry.hints.k
    public final boolean e() {
        return this.f49201b;
    }
}
