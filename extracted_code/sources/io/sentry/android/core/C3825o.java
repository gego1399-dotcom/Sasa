package io.sentry.android.core;

import io.sentry.SentryLevel;
import java.io.File;
import java.util.List;

/* renamed from: io.sentry.android.core.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3825o implements io.sentry.util.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f48578b;

    public /* synthetic */ C3825o(SentryAndroidOptions sentryAndroidOptions, int i10) {
        this.f48577a = i10;
        this.f48578b = sentryAndroidOptions;
    }

    @Override // io.sentry.util.f
    public Object h() {
        int i10 = this.f48577a;
        SentryAndroidOptions sentryAndroidOptions = this.f48578b;
        switch (i10) {
            case 0:
                return sentryAndroidOptions.getExecutorService();
            case 1:
                return sentryAndroidOptions.getExecutorService();
            case 2:
                List list = io.sentry.android.core.cache.b.f48338l;
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                boolean z5 = false;
                if (outboxPath == null) {
                    sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
                } else {
                    File file = new File(outboxPath, "startup_crash");
                    try {
                        boolean exists = file.exists();
                        if (exists && !file.delete()) {
                            sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
                        }
                        z5 = exists;
                    } catch (Throwable th2) {
                        sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", th2);
                    }
                }
                return Boolean.valueOf(z5);
            default:
                return Boolean.valueOf(io.sentry.util.g.k("androidx.core.view.ScrollingView", sentryAndroidOptions));
        }
    }

    public /* synthetic */ C3825o(io.sentry.util.g gVar, SentryAndroidOptions sentryAndroidOptions) {
        this.f48577a = 4;
        this.f48578b = sentryAndroidOptions;
    }
}
