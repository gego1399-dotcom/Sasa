package dl;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class K extends AbstractC3041f0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: i, reason: collision with root package name */
    public static final K f42951i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f42952j;

    static {
        Long l10;
        K k10 = new K();
        f42951i = k10;
        k10.e0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f42952j = timeUnit.toNanos(l10.longValue());
    }

    @Override // dl.AbstractC3041f0, dl.O
    public final Y a(long j10, Runnable runnable, Aj.k kVar) {
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 >= 4611686018427387903L) {
            return B0.f42927a;
        }
        long nanoTime = System.nanoTime();
        C3035c0 c3035c0 = new C3035c0(runnable, j11 + nanoTime);
        x0(nanoTime, c3035c0);
        return c3035c0;
    }

    @Override // dl.AbstractC3043g0
    public final Thread c0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f42951i.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // dl.AbstractC3043g0
    public final void j0(long j10, AbstractRunnableC3037d0 abstractRunnableC3037d0) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // dl.AbstractC3041f0
    public final void n0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n0(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean t02;
        I0.f42937a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 == 2 || i10 == 3) {
                    if (t02) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j10 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long g02 = g0();
                    if (g02 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j10 == Long.MAX_VALUE) {
                            j10 = f42952j + nanoTime;
                        }
                        long j11 = j10 - nanoTime;
                        if (j11 <= 0) {
                            _thread = null;
                            y0();
                            if (t0()) {
                                return;
                            }
                            c0();
                            return;
                        }
                        if (g02 > j11) {
                            g02 = j11;
                        }
                    } else {
                        j10 = Long.MAX_VALUE;
                    }
                    if (g02 > 0) {
                        int i11 = debugStatus;
                        if (i11 == 2 || i11 == 3) {
                            _thread = null;
                            y0();
                            if (t0()) {
                                return;
                            }
                            c0();
                            return;
                        }
                        LockSupport.parkNanos(this, g02);
                    }
                }
            }
        } finally {
            _thread = null;
            y0();
            if (!t0()) {
                c0();
            }
        }
    }

    @Override // dl.AbstractC3041f0, dl.AbstractC3043g0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void y0() {
        int i10 = debugStatus;
        if (i10 == 2 || i10 == 3) {
            debugStatus = 3;
            AbstractC3041f0.f42993f.set(this, null);
            AbstractC3041f0.f42994g.set(this, null);
            notifyAll();
        }
    }
}
