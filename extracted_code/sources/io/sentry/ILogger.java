package io.sentry;

/* loaded from: classes.dex */
public interface ILogger {
    void h(SentryLevel sentryLevel, Throwable th2, String str, Object... objArr);

    void j(SentryLevel sentryLevel, String str, Throwable th2);

    void n(SentryLevel sentryLevel, String str, Object... objArr);

    boolean o(SentryLevel sentryLevel);
}
