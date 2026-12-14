package kl;

import dl.AbstractC3026C;
import dl.AbstractC3045h0;
import il.u;
import java.util.concurrent.Executor;

/* renamed from: kl.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC4060d extends AbstractC3045h0 implements Executor {

    /* renamed from: b, reason: collision with root package name */
    public static final ExecutorC4060d f50774b = new ExecutorC4060d();

    /* renamed from: c, reason: collision with root package name */
    public static final AbstractC3026C f50775c;

    static {
        C4068l c4068l = C4068l.f50788b;
        int i10 = u.f47255a;
        if (64 >= i10) {
            i10 = 64;
        }
        f50775c = c4068l.R(il.h.j(i10, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        return C4068l.f50788b.R(i10);
    }

    @Override // dl.AbstractC3045h0
    public final Executor T() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        o(Aj.l.f841a, runnable);
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        f50775c.o(kVar, runnable);
    }

    @Override // dl.AbstractC3026C
    public final void q(Aj.k kVar, Runnable runnable) {
        f50775c.q(kVar, runnable);
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return "Dispatchers.IO";
    }
}
