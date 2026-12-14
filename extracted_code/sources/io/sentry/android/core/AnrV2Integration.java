package io.sentry.android.core;

import android.content.Context;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* loaded from: classes.dex */
public class AnrV2Integration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48111a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.transport.d f48112b;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48113c;

    public AnrV2Integration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48111a = applicationContext != null ? applicationContext : context;
        this.f48112b = io.sentry.transport.d.f49560a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f48113c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48113c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f48113c.isAnrEnabled()));
        if (this.f48113c.getCacheDirPath() == null) {
            this.f48113c.getLogger().n(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f48113c.isAnrEnabled()) {
            try {
                ISentryExecutorService executorService = sentryOptions.getExecutorService();
                Context context = this.f48111a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f48113c;
                executorService.submit(new L(context, iScopes, sentryAndroidOptions2, this.f48112b, new B(sentryAndroidOptions2)));
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to start ANR processor.", th2);
            }
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "AnrV2Integration installed.", new Object[0]);
            io.sentry.util.a.a("AnrV2");
        }
    }
}
