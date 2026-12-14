package C2;

import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public abstract class z implements RunnableFuture {

    /* renamed from: a, reason: collision with root package name */
    public final C0213f f2402a = new C0213f();

    /* renamed from: b, reason: collision with root package name */
    public final C0213f f2403b = new C0213f();

    /* renamed from: c, reason: collision with root package name */
    public final Object f2404c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public Exception f2405d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2406e;

    /* renamed from: f, reason: collision with root package name */
    public Thread f2407f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2408g;

    public final void a() {
        this.f2403b.b();
    }

    public void b() {
    }

    public abstract Object c();

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        boolean z6;
        synchronized (this.f2404c) {
            try {
                if (!this.f2408g) {
                    C0213f c0213f = this.f2403b;
                    synchronized (c0213f) {
                        z6 = c0213f.f2336b;
                    }
                    if (!z6) {
                        this.f2408g = true;
                        b();
                        Thread thread = this.f2407f;
                        if (thread == null) {
                            this.f2402a.d();
                            this.f2403b.d();
                        } else if (z5) {
                            thread.interrupt();
                        }
                        return true;
                    }
                }
                return false;
            } finally {
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f2403b.a();
        if (this.f2408g) {
            throw new CancellationException();
        }
        if (this.f2405d == null) {
            return this.f2406e;
        }
        throw new ExecutionException(this.f2405d);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f2408g;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z5;
        C0213f c0213f = this.f2403b;
        synchronized (c0213f) {
            z5 = c0213f.f2336b;
        }
        return z5;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        synchronized (this.f2404c) {
            try {
                if (this.f2408g) {
                    return;
                }
                this.f2407f = Thread.currentThread();
                this.f2402a.d();
                try {
                    try {
                        this.f2406e = c();
                        synchronized (this.f2404c) {
                            this.f2403b.d();
                            this.f2407f = null;
                            Thread.interrupted();
                        }
                    } catch (Throwable th2) {
                        synchronized (this.f2404c) {
                            this.f2403b.d();
                            this.f2407f = null;
                            Thread.interrupted();
                            throw th2;
                        }
                    }
                } catch (Exception e10) {
                    this.f2405d = e10;
                    synchronized (this.f2404c) {
                        this.f2403b.d();
                        this.f2407f = null;
                        Thread.interrupted();
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        boolean z5;
        long convert = TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        C0213f c0213f = this.f2403b;
        synchronized (c0213f) {
            if (convert <= 0) {
                z5 = c0213f.f2336b;
            } else {
                c0213f.f2335a.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = convert + elapsedRealtime;
                if (j11 < elapsedRealtime) {
                    c0213f.a();
                } else {
                    while (!c0213f.f2336b && elapsedRealtime < j11) {
                        c0213f.f2335a.getClass();
                        c0213f.wait(j11 - elapsedRealtime);
                        c0213f.f2335a.getClass();
                        elapsedRealtime = SystemClock.elapsedRealtime();
                    }
                }
                z5 = c0213f.f2336b;
            }
        }
        if (z5) {
            if (!this.f2408g) {
                if (this.f2405d == null) {
                    return this.f2406e;
                }
                throw new ExecutionException(this.f2405d);
            }
            throw new CancellationException();
        }
        throw new TimeoutException();
    }
}
