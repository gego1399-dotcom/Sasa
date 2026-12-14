package io.sentry.android.core;

import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class O implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SentryDeviceInfoCache");
        thread.setDaemon(true);
        return thread;
    }
}
