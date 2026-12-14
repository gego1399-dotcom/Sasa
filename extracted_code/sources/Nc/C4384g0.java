package nc;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4384g0 extends AbstractC4407o0 {

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicLong f52631l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: d, reason: collision with root package name */
    public C4381f0 f52632d;

    /* renamed from: e, reason: collision with root package name */
    public C4381f0 f52633e;

    /* renamed from: f, reason: collision with root package name */
    public final PriorityBlockingQueue f52634f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedBlockingQueue f52635g;

    /* renamed from: h, reason: collision with root package name */
    public final C4375d0 f52636h;

    /* renamed from: i, reason: collision with root package name */
    public final C4375d0 f52637i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f52638j;

    /* renamed from: k, reason: collision with root package name */
    public final Semaphore f52639k;

    public C4384g0(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52638j = new Object();
        this.f52639k = new Semaphore(2);
        this.f52634f = new PriorityBlockingQueue();
        this.f52635g = new LinkedBlockingQueue();
        this.f52636h = new C4375d0(this, "Thread death: Uncaught exception on worker thread");
        this.f52637i = new C4375d0(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // ji.y
    public final void B() {
        if (Thread.currentThread() != this.f52632d) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // nc.AbstractC4407o0
    public final boolean C() {
        return false;
    }

    public final void F() {
        if (Thread.currentThread() != this.f52633e) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void G() {
        if (Thread.currentThread() == this.f52632d) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean H() {
        return Thread.currentThread() == this.f52632d;
    }

    public final C4378e0 I(Callable callable) {
        D();
        Preconditions.checkNotNull(callable);
        C4378e0 c4378e0 = new C4378e0(this, callable, false);
        if (Thread.currentThread() != this.f52632d) {
            O(c4378e0);
            return c4378e0;
        }
        if (!this.f52634f.isEmpty()) {
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52431j.b("Callable skipped the worker queue.");
        }
        c4378e0.run();
        return c4378e0;
    }

    public final C4378e0 J(Callable callable) {
        D();
        Preconditions.checkNotNull(callable);
        C4378e0 c4378e0 = new C4378e0(this, callable, true);
        if (Thread.currentThread() == this.f52632d) {
            c4378e0.run();
            return c4378e0;
        }
        O(c4378e0);
        return c4378e0;
    }

    public final void K(Runnable runnable) {
        D();
        Preconditions.checkNotNull(runnable);
        O(new C4378e0(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object L(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                S s6 = ((C4390i0) this.f50144b).f52673g;
                C4390i0.m(s6);
                Kl.b bVar = s6.f52431j;
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                bVar.b(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            S s10 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s10);
            s10.f52431j.b("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void M(Runnable runnable) {
        D();
        Preconditions.checkNotNull(runnable);
        O(new C4378e0(this, runnable, true, "Task exception on worker thread"));
    }

    public final void N(Runnable runnable) {
        D();
        Preconditions.checkNotNull(runnable);
        C4378e0 c4378e0 = new C4378e0(this, runnable, false, "Task exception on network thread");
        synchronized (this.f52638j) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f52635g;
                linkedBlockingQueue.add(c4378e0);
                C4381f0 c4381f0 = this.f52633e;
                if (c4381f0 == null) {
                    C4381f0 c4381f02 = new C4381f0(this, "Measurement Network", linkedBlockingQueue);
                    this.f52633e = c4381f02;
                    c4381f02.setUncaughtExceptionHandler(this.f52637i);
                    this.f52633e.start();
                } else {
                    Object obj = c4381f0.f52614a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void O(C4378e0 c4378e0) {
        synchronized (this.f52638j) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f52634f;
                priorityBlockingQueue.add(c4378e0);
                C4381f0 c4381f0 = this.f52632d;
                if (c4381f0 == null) {
                    C4381f0 c4381f02 = new C4381f0(this, "Measurement Worker", priorityBlockingQueue);
                    this.f52632d = c4381f02;
                    c4381f02.setUncaughtExceptionHandler(this.f52636h);
                    this.f52632d.start();
                } else {
                    Object obj = c4381f0.f52614a;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
