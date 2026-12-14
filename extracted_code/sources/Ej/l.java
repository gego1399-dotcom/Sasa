package ej;

import bj.AbstractC1528b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class l extends AtomicReference implements Callable, Xi.b {

    /* renamed from: d, reason: collision with root package name */
    public static final FutureTask f44221d;

    /* renamed from: e, reason: collision with root package name */
    public static final FutureTask f44222e;

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f44223a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44224b = true;

    /* renamed from: c, reason: collision with root package name */
    public Thread f44225c;

    static {
        Dl.a aVar = AbstractC1528b.f23156a;
        f44221d = new FutureTask(aVar, null);
        f44222e = new FutureTask(aVar, null);
    }

    public l(Runnable runnable) {
        this.f44223a = runnable;
    }

    @Override // Xi.b
    public final boolean a() {
        Future future = (Future) get();
        return future == f44221d || future == f44222e;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        FutureTask futureTask = f44221d;
        this.f44225c = Thread.currentThread();
        try {
            try {
                this.f44223a.run();
                return null;
            } finally {
                lazySet(futureTask);
                this.f44225c = null;
            }
        } catch (Throwable th2) {
            K0.c.J(th2);
            throw th2;
        }
    }

    @Override // Xi.b
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f44221d || future == (futureTask = f44222e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        if (this.f44225c == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.f44224b);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future future = (Future) get();
        if (future == f44221d) {
            str = "Finished";
        } else if (future == f44222e) {
            str = "Disposed";
        } else if (this.f44225c != null) {
            str = "Running on " + this.f44225c;
        } else {
            str = "Waiting";
        }
        return l.class.getSimpleName() + "[" + str + "]";
    }
}
