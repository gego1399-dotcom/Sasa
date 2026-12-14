package Jd;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f8474f = Logger.getLogger(k.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final Executor f8475a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f8476b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public int f8477c = 1;

    /* renamed from: d, reason: collision with root package name */
    public long f8478d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Eb.h f8479e = new Eb.h(this);

    public k(Executor executor) {
        this.f8475a = (Executor) Preconditions.checkNotNull(executor);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        synchronized (this.f8476b) {
            int i10 = this.f8477c;
            if (i10 != 4 && i10 != 3) {
                long j10 = this.f8478d;
                j jVar = new j(runnable, 0);
                this.f8476b.add(jVar);
                this.f8477c = 2;
                try {
                    this.f8475a.execute(this.f8479e);
                    if (this.f8477c != 2) {
                        return;
                    }
                    synchronized (this.f8476b) {
                        try {
                            if (this.f8478d == j10 && this.f8477c == 2) {
                                this.f8477c = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f8476b) {
                        try {
                            int i11 = this.f8477c;
                            boolean z5 = true;
                            if ((i11 != 1 && i11 != 2) || !this.f8476b.removeLastOccurrence(jVar)) {
                                z5 = false;
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z5) {
                                throw e10;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f8476b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f8475a + "}";
    }
}
