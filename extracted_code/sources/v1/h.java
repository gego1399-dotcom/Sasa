package v1;

import Rd.A0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class h implements ListenableFuture {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f56592d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f56593e = Logger.getLogger(h.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final A0 f56594f;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f56595g;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f56596a;

    /* renamed from: b, reason: collision with root package name */
    public volatile d f56597b;

    /* renamed from: c, reason: collision with root package name */
    public volatile g f56598c;

    static {
        A0 fVar;
        try {
            fVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "a"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            fVar = new f();
        }
        f56594f = fVar;
        if (th != null) {
            f56593e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f56595g = new Object();
    }

    public static void c(h hVar) {
        g gVar;
        d dVar;
        d dVar2;
        d dVar3;
        do {
            gVar = hVar.f56598c;
        } while (!f56594f.f(hVar, gVar, g.f56589c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f56590a;
            if (thread != null) {
                gVar.f56590a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f56591b;
        }
        hVar.b();
        do {
            dVar2 = hVar.f56597b;
        } while (!f56594f.d(hVar, dVar2, d.f56580d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f56583c;
            dVar.f56583c = dVar3;
        }
        while (dVar3 != null) {
            d dVar4 = dVar3.f56583c;
            d(dVar3.f56581a, dVar3.f56582b);
            dVar3 = dVar4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f56593e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object e(Object obj) {
        if (obj instanceof a) {
            Throwable th2 = ((a) obj).f56578b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f56579a);
        }
        if (obj == f56595g) {
            return null;
        }
        return obj;
    }

    public static Object f(Future future) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th2) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb2) {
        try {
            Object f6 = f(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(f6 == this ? "this future" : String.valueOf(f6));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        Object obj = this.f56596a;
        if (obj == null) {
            if (f56594f.e(this, obj, f56592d ? new a(new CancellationException("Future.cancel() was called."), z5) : z5 ? a.f56575c : a.f56576d)) {
                c(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        g gVar = g.f56589c;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f56596a;
        if (obj != null) {
            return e(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            g gVar2 = this.f56598c;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                do {
                    A0 a02 = f56594f;
                    a02.M(gVar3, gVar2);
                    if (a02.f(this, gVar2, gVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(gVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f56596a;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(gVar3);
                    } else {
                        gVar2 = this.f56598c;
                    }
                } while (gVar2 != gVar);
            }
            return e(this.f56596a);
        }
        while (nanos > 0) {
            Object obj3 = this.f56596a;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String hVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        StringBuilder n = j0.f.n("Waited ", j10, " ");
        n.append(timeUnit.toString().toLowerCase(locale));
        String sb2 = n.toString();
        if (nanos + 1000 < 0) {
            String h6 = j0.f.h(sb2, " (plus ");
            long j11 = -nanos;
            long convert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(convert);
            boolean z5 = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str = h6 + convert + " " + lowerCase;
                if (z5) {
                    str = j0.f.h(str, ",");
                }
                h6 = j0.f.h(str, " ");
            }
            if (z5) {
                h6 = h6 + nanos2 + " nanoseconds ";
            }
            sb2 = j0.f.h(h6, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(j0.f.h(sb2, " but future completed as timeout expired"));
        }
        throw new TimeoutException(j0.f.i(sb2, " for ", hVar));
    }

    public final void h(g gVar) {
        gVar.f56590a = null;
        while (true) {
            g gVar2 = this.f56598c;
            if (gVar2 == g.f56589c) {
                return;
            }
            g gVar3 = null;
            while (gVar2 != null) {
                g gVar4 = gVar2.f56591b;
                if (gVar2.f56590a != null) {
                    gVar3 = gVar2;
                } else if (gVar3 != null) {
                    gVar3.f56591b = gVar4;
                    if (gVar3.f56590a == null) {
                        break;
                    }
                } else if (!f56594f.f(this, gVar2, gVar4)) {
                    break;
                }
                gVar2 = gVar4;
            }
            return;
        }
    }

    public boolean i(Object obj) {
        if (obj == null) {
            obj = f56595g;
        }
        if (!f56594f.e(this, null, obj)) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f56596a instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f56596a != null;
    }

    public boolean j(Throwable th2) {
        th2.getClass();
        if (!f56594f.e(this, null, new c(th2))) {
            return false;
        }
        c(this);
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f56596a instanceof a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                str = g();
            } catch (RuntimeException e10) {
                str = "Exception thrown from implementation: " + e10.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(str);
                sb2.append("]");
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void z(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f56597b;
        d dVar2 = d.f56580d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f56583c = dVar;
                if (f56594f.d(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f56597b;
                }
            } while (dVar != dVar2);
        }
        d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        g gVar = g.f56589c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f56596a;
            if (obj2 != null) {
                return e(obj2);
            }
            g gVar2 = this.f56598c;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                do {
                    A0 a02 = f56594f;
                    a02.M(gVar3, gVar2);
                    if (a02.f(this, gVar2, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f56596a;
                            } else {
                                h(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    gVar2 = this.f56598c;
                } while (gVar2 != gVar);
            }
            return e(this.f56596a);
        }
        throw new InterruptedException();
    }
}
