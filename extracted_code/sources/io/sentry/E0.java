package io.sentry;

import io.sentry.android.core.C3825o;

/* loaded from: classes.dex */
public final class E0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47770a;

    /* renamed from: b, reason: collision with root package name */
    public final C3825o f47771b;

    public /* synthetic */ E0(C3825o c3825o, int i10) {
        this.f47770a = i10;
        this.f47771b = c3825o;
    }

    public static boolean b(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.n(SentryLevel.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    public final dg.M a(IScopes iScopes, SentryOptions sentryOptions) {
        switch (this.f47770a) {
            case 0:
                io.sentry.util.a.p(iScopes, "Scopes are required");
                io.sentry.util.a.p(sentryOptions, "SentryOptions is required");
                String cacheDirPath = this.f47771b.f48578b.getCacheDirPath();
                if (cacheDirPath != null && b(cacheDirPath, sentryOptions.getLogger())) {
                    break;
                } else {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
                    break;
                }
                break;
            default:
                io.sentry.util.a.p(iScopes, "Scopes are required");
                io.sentry.util.a.p(sentryOptions, "SentryOptions is required");
                String outboxPath = this.f47771b.f48578b.getOutboxPath();
                if (outboxPath != null && b(outboxPath, sentryOptions.getLogger())) {
                    break;
                } else {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "No outbox dir path is defined in options.", new Object[0]);
                    break;
                }
                break;
        }
        return null;
    }
}
