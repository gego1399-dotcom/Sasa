package io.sentry.android.core;

import io.sentry.Breadcrumb;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class Y implements D {

    /* renamed from: b, reason: collision with root package name */
    public final long f48273b;

    /* renamed from: c, reason: collision with root package name */
    public Future f48274c;

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f48276e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f48277f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f48278g;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f48272a = new AtomicLong(0);

    /* renamed from: d, reason: collision with root package name */
    public final AutoClosableReentrantLock f48275d = new AutoClosableReentrantLock();

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.transport.d f48279h = io.sentry.transport.d.f49560a;

    public Y(IScopes iScopes, long j10, boolean z5, boolean z6) {
        this.f48273b = j10;
        this.f48277f = z5;
        this.f48278g = z6;
        this.f48276e = iScopes;
    }

    public final void a(String str) {
        if (this.f48278g) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.setType("navigation");
            breadcrumb.setData("state", str);
            breadcrumb.setCategory("app.lifecycle");
            breadcrumb.setLevel(SentryLevel.INFO);
            this.f48276e.addBreadcrumb(breadcrumb);
        }
    }

    public final void b() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48275d;
        autoClosableReentrantLock.a();
        try {
            Future future = this.f48274c;
            if (future != null) {
                future.cancel(false);
                this.f48274c = null;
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

    @Override // io.sentry.android.core.D
    public final void e() {
        b();
        this.f48279h.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        B5.K k10 = new B5.K(20, this);
        IScopes iScopes = this.f48276e;
        iScopes.configureScope(k10);
        AtomicLong atomicLong = this.f48272a;
        long j10 = atomicLong.get();
        boolean z5 = j10 == 0 || j10 + this.f48273b <= currentTimeMillis;
        if (z5 && this.f48277f) {
            iScopes.startSession();
        }
        iScopes.getOptions().getReplayController().onAppForegrounded(z5);
        atomicLong.set(currentTimeMillis);
        a("foreground");
    }

    @Override // io.sentry.android.core.D
    public final void f() {
        this.f48279h.getClass();
        this.f48272a.set(System.currentTimeMillis());
        IScopes iScopes = this.f48276e;
        iScopes.getOptions().getReplayController().onAppBackgrounded();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48275d;
        autoClosableReentrantLock.a();
        try {
            b();
            Ye.p pVar = new Ye.p(26, this);
            try {
                this.f48274c = iScopes.getOptions().getTimerExecutorService().schedule(pVar, this.f48273b);
            } catch (Throwable th2) {
                iScopes.getOptions().getLogger().j(SentryLevel.WARNING, "Failed to schedule end of session. Ending it now.", th2);
                pVar.run();
            }
            autoClosableReentrantLock.close();
            a("background");
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
