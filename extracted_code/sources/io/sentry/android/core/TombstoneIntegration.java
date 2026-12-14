package io.sentry.android.core;

import android.content.Context;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* loaded from: classes.dex */
public class TombstoneIntegration implements Integration, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48247a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.transport.d f48248b;

    /* renamed from: c, reason: collision with root package name */
    public SentryAndroidOptions f48249c;

    public TombstoneIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48247a = applicationContext != null ? applicationContext : context;
        this.f48248b = io.sentry.transport.d.f49560a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f48249c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "TombstoneIntegration removed.", new Object[0]);
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null;
        io.sentry.util.a.p(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f48249c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "TombstoneIntegration enabled: %s", Boolean.valueOf(this.f48249c.isTombstoneEnabled()));
        if (this.f48249c.isTombstoneEnabled()) {
            if (this.f48249c.getCacheDirPath() == null) {
                this.f48249c.getLogger().n(SentryLevel.INFO, "Cache dir is not set, unable to process Tombstones", new Object[0]);
                return;
            }
            try {
                ISentryExecutorService executorService = sentryOptions.getExecutorService();
                Context context = this.f48247a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f48249c;
                executorService.submit(new L(context, iScopes, sentryAndroidOptions2, this.f48248b, new H0(context, sentryAndroidOptions2)));
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to start tombstone processor.", th2);
            }
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "TombstoneIntegration installed.", new Object[0]);
            io.sentry.util.a.a("Tombstone");
        }
    }
}
