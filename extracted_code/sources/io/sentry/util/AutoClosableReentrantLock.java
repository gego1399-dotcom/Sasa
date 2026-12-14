package io.sentry.util;

import io.sentry.ISentryLifecycleToken;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class AutoClosableReentrantLock implements ISentryLifecycleToken {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f49587b = AtomicReferenceFieldUpdater.newUpdater(AutoClosableReentrantLock.class, ReentrantLock.class, "a");

    /* renamed from: a, reason: collision with root package name */
    public volatile ReentrantLock f49588a;

    public final void a() {
        ReentrantLock reentrantLock = this.f49588a;
        if (reentrantLock == null) {
            reentrantLock = new ReentrantLock();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f49587b;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, reentrantLock)) {
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    reentrantLock = this.f49588a;
                    a.p(reentrantLock, "lock must have been set by the winning thread");
                    break;
                }
            }
        }
        reentrantLock.lock();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f49588a;
        a.p(reentrantLock, "close() called before acquire()");
        reentrantLock.unlock();
    }
}
