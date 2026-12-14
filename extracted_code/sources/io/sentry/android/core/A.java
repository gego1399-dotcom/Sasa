package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public final class A extends io.sentry.hints.c implements io.sentry.hints.b, io.sentry.hints.a {

    /* renamed from: d, reason: collision with root package name */
    public final long f48069d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f48070e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f48071f;

    public A(long j10, ILogger iLogger, long j11, boolean z5, boolean z6) {
        super(j10, iLogger);
        this.f48069d = j11;
        this.f48070e = z5;
        this.f48071f = z6;
    }

    @Override // io.sentry.hints.a
    public final Long a() {
        return Long.valueOf(this.f48069d);
    }

    @Override // io.sentry.hints.a
    public final boolean b() {
        return false;
    }

    @Override // io.sentry.hints.a
    public final String c() {
        return this.f48071f ? "anr_background" : "anr_foreground";
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        return true;
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
    }

    @Override // io.sentry.hints.b
    public final boolean shouldEnrich() {
        return this.f48070e;
    }
}
