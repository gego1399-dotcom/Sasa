package io.sentry;

import java.util.concurrent.ThreadFactory;

/* renamed from: io.sentry.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ThreadFactoryC3893x implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public int f49678a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sb2 = new StringBuilder("SentryHostnameCache-");
        int i10 = this.f49678a;
        this.f49678a = i10 + 1;
        sb2.append(i10);
        Thread thread = new Thread(runnable, sb2.toString());
        thread.setDaemon(true);
        return thread;
    }
}
