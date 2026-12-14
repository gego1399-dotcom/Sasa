package io.sentry.android.core;

import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.C3846c0;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* loaded from: classes.dex */
public final class G implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    public static final G f48163e = new G();

    /* renamed from: b, reason: collision with root package name */
    public volatile F f48165b;

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f48164a = new AutoClosableReentrantLock();

    /* renamed from: c, reason: collision with root package name */
    public final N f48166c = new N();

    /* renamed from: d, reason: collision with root package name */
    public volatile Boolean f48167d = null;

    public final void a(D d7) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48164a;
        autoClosableReentrantLock.a();
        try {
            c(C3846c0.f49006a);
            if (this.f48165b != null) {
                this.f48165b.f48149a.add(d7);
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

    public final void b(ILogger iLogger) {
        F f6 = this.f48165b;
        if (f6 != null) {
            try {
                ProcessLifecycleOwner.f21678i.f21684f.a(f6);
            } catch (Throwable th2) {
                this.f48165b = null;
                iLogger.j(SentryLevel.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", th2);
            }
        }
    }

    public final void c(ILogger iLogger) {
        if (this.f48165b != null) {
            return;
        }
        try {
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f21678i;
            this.f48165b = new F(this);
            if (io.sentry.android.core.internal.util.f.f48521a.a()) {
                b(iLogger);
                return;
            }
            N n = this.f48166c;
            ((Handler) n.f48192a).post(new A2.j(29, this, iLogger));
        } catch (ClassNotFoundException unused) {
            iLogger.n(SentryLevel.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", new Object[0]);
        } catch (Throwable th2) {
            iLogger.j(SentryLevel.ERROR, "AppState could not register lifecycle observer", th2);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e();
    }

    public final void d(D d7) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48164a;
        autoClosableReentrantLock.a();
        try {
            if (this.f48165b != null) {
                this.f48165b.f48149a.remove(d7);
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

    public final void e() {
        if (this.f48165b == null) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48164a;
        autoClosableReentrantLock.a();
        try {
            F f6 = this.f48165b;
            this.f48165b.f48149a.clear();
            this.f48165b = null;
            autoClosableReentrantLock.close();
            if (io.sentry.android.core.internal.util.f.f48521a.a()) {
                if (f6 != null) {
                    ProcessLifecycleOwner.f21678i.f21684f.c(f6);
                }
            } else {
                N n = this.f48166c;
                ((Handler) n.f48192a).post(new Ye.p(this, f6));
            }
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
