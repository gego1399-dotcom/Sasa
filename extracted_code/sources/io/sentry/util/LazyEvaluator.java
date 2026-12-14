package io.sentry.util;

/* loaded from: classes.dex */
public final class LazyEvaluator {

    /* renamed from: b, reason: collision with root package name */
    public final f f49590b;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f49589a = null;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f49591c = new AutoClosableReentrantLock();

    public LazyEvaluator(f fVar) {
        this.f49590b = fVar;
    }

    public final Object a() {
        if (this.f49589a == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f49591c;
            autoClosableReentrantLock.a();
            try {
                if (this.f49589a == null) {
                    this.f49589a = this.f49590b.h();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        return this.f49589a;
    }

    public final void b(Object obj) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f49591c;
        autoClosableReentrantLock.a();
        try {
            this.f49589a = obj;
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
