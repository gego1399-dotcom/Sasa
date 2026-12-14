package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: d, reason: collision with root package name */
    public static final M0 f47856d = new M0();

    /* renamed from: a, reason: collision with root package name */
    public boolean f47857a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f47858b;

    /* renamed from: c, reason: collision with root package name */
    public final AutoClosableReentrantLock f47859c = new AutoClosableReentrantLock();

    public final void a(boolean z5) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f47859c;
        autoClosableReentrantLock.a();
        try {
            if (!this.f47857a) {
                this.f47858b = Boolean.valueOf(z5);
                this.f47857a = true;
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
}
