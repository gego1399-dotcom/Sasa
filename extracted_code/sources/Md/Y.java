package md;

import E6.RunnableC0287a;
import dc.RunnableC2926o0;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes3.dex */
public final class Y implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final T f51816f = new T(Y.class);

    /* renamed from: a, reason: collision with root package name */
    public final Executor f51817a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f51818b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public int f51819c = 1;

    /* renamed from: d, reason: collision with root package name */
    public long f51820d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final RunnableC2926o0 f51821e = new RunnableC2926o0(this);

    public Y(Executor executor) {
        executor.getClass();
        this.f51817a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f51818b) {
            int i10 = this.f51819c;
            if (i10 != 4 && i10 != 3) {
                long j10 = this.f51820d;
                RunnableC0287a runnableC0287a = new RunnableC0287a(runnable, 1);
                this.f51818b.add(runnableC0287a);
                this.f51819c = 2;
                try {
                    this.f51817a.execute(this.f51821e);
                    if (this.f51819c != 2) {
                        return;
                    }
                    synchronized (this.f51818b) {
                        try {
                            if (this.f51820d == j10 && this.f51819c == 2) {
                                this.f51819c = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (this.f51818b) {
                        try {
                            int i11 = this.f51819c;
                            boolean z5 = true;
                            if ((i11 != 1 && i11 != 2) || !this.f51818b.removeLastOccurrence(runnableC0287a)) {
                                z5 = false;
                            }
                            if (!(th2 instanceof RejectedExecutionException) || z5) {
                                throw th2;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.f51818b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f51817a + "}";
    }
}
