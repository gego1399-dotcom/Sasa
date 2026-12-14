package io.sentry.android.replay;

import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class RootViewsSpy implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f48748a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f48749b = new AutoClosableReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final s f48750c = new s(this);

    /* renamed from: d, reason: collision with root package name */
    public final r f48751d = new r(this);

    public final s a() {
        return this.f48750c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f48748a.set(true);
        this.f48750c.clear();
    }
}
