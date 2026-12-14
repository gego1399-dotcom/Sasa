package md;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public abstract class S extends AtomicReference implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public static final h2.m f51806a;

    /* renamed from: b, reason: collision with root package name */
    public static final h2.m f51807b;

    static {
        int i10 = 1;
        f51806a = new h2.m(i10);
        f51807b = new h2.m(i10);
    }

    public abstract void a(Throwable th2);

    public abstract void b(Object obj);

    public final void c() {
        h2.m mVar = f51807b;
        h2.m mVar2 = f51806a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            Q q5 = new Q(this);
            Q.a(q5, Thread.currentThread());
            if (compareAndSet(runnable, q5)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(mVar2)) == mVar) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract Object e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = (Runnable) get();
        Q q5 = null;
        boolean z5 = false;
        int i10 = 0;
        while (true) {
            boolean z6 = runnable instanceof Q;
            h2.m mVar = f51807b;
            if (!z6 && runnable != mVar) {
                break;
            }
            if (z6) {
                q5 = (Q) runnable;
            }
            i10++;
            if (i10 <= 1000) {
                Thread.yield();
            } else if (runnable == mVar || compareAndSet(runnable, mVar)) {
                z5 = Thread.interrupted() || z5;
                LockSupport.park(q5);
            }
            runnable = (Runnable) get();
        }
        if (z5) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean d7 = d();
            h2.m mVar = f51806a;
            if (!d7) {
                try {
                    obj = e();
                } catch (Throwable th2) {
                    try {
                        Qb.a.z(th2);
                        if (!compareAndSet(currentThread, mVar)) {
                            g(currentThread);
                        }
                        if (d7) {
                            return;
                        }
                        a(th2);
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, mVar)) {
                            g(currentThread);
                        }
                        if (!d7) {
                            b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f51806a) {
            str = "running=[DONE]";
        } else if (runnable instanceof Q) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder o3 = j0.f.o(str, ", ");
        o3.append(f());
        return o3.toString();
    }
}
