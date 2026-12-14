package io.sentry.android.core;

import io.sentry.IOptionsObserver;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* loaded from: classes.dex */
public final class m0 implements IOptionsObserver {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48571a;

    /* renamed from: b, reason: collision with root package name */
    public final long f48572b;

    public m0(SentryAndroidOptions sentryAndroidOptions, long j10) {
        this.f48571a = sentryAndroidOptions;
        this.f48572b = j10;
    }

    @Override // io.sentry.IOptionsObserver
    public final void a(Map map) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void b(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void c(Double d7) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void d(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void e(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void f(SdkVersion sdkVersion) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void g(String str) {
        io.sentry.cache.b.d(this.f48571a, Long.toString(this.f48572b), ".options-cache", "app-last-update-time.json");
    }
}
