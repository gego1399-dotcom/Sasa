package io.sentry.exception;

import io.sentry.protocol.k;

/* loaded from: classes4.dex */
public final class a extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final k f49084a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f49085b;

    /* renamed from: c, reason: collision with root package name */
    public final Thread f49086c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f49087d;

    public a(k kVar, Throwable th2, Thread thread, boolean z5) {
        this.f49084a = kVar;
        io.sentry.util.a.p(th2, "Throwable is required.");
        this.f49085b = th2;
        this.f49086c = thread;
        this.f49087d = z5;
    }

    public final k a() {
        return this.f49084a;
    }

    public final Thread b() {
        return this.f49086c;
    }

    public final Throwable c() {
        return this.f49085b;
    }

    public final boolean d() {
        return this.f49087d;
    }

    public a(k kVar, Throwable th2, Thread thread) {
        this(kVar, th2, thread, false);
    }
}
