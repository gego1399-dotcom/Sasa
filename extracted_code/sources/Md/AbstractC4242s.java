package md;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import nd.AbstractC4429a;

/* renamed from: md.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4242s extends AbstractC4429a implements ListenableFuture {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f51852d;

    /* renamed from: e, reason: collision with root package name */
    public static final T f51853e;

    /* renamed from: f, reason: collision with root package name */
    public static final P4.y f51854f;

    /* renamed from: g, reason: collision with root package name */
    public static final Object f51855g;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f51856a;

    /* renamed from: b, reason: collision with root package name */
    public volatile C4231g f51857b;

    /* renamed from: c, reason: collision with root package name */
    public volatile r f51858c;

    static {
        boolean z5;
        Throwable th2;
        P4.y c4234j;
        try {
            z5 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z5 = false;
        }
        f51852d = z5;
        f51853e = new T(AbstractC4242s.class);
        Throwable th3 = null;
        try {
            c4234j = new C4241q(23);
            th2 = null;
        } catch (Error | Exception e10) {
            th2 = e10;
            try {
                c4234j = new C4232h(AtomicReferenceFieldUpdater.newUpdater(r.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(r.class, r.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC4242s.class, r.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractC4242s.class, C4231g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC4242s.class, Object.class, "a"));
            } catch (Error | Exception e11) {
                th3 = e11;
                c4234j = new C4234j();
            }
        }
        f51854f = c4234j;
        if (th3 != null) {
            T t9 = f51853e;
            Logger a2 = t9.a();
            Level level = Level.SEVERE;
            a2.log(level, "UnsafeAtomicHelper is broken!", th2);
            t9.a().log(level, "SafeAtomicHelper is broken!", th3);
        }
        f51855g = new Object();
    }

    public static void e(AbstractC4242s abstractC4242s, boolean z5) {
        C4231g c4231g = null;
        while (true) {
            for (r V10 = f51854f.V(abstractC4242s); V10 != null; V10 = V10.f51851b) {
                Thread thread = V10.f51850a;
                if (thread != null) {
                    V10.f51850a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z5) {
                abstractC4242s.i();
                z5 = false;
            }
            abstractC4242s.c();
            C4231g c4231g2 = c4231g;
            C4231g U10 = f51854f.U(abstractC4242s);
            C4231g c4231g3 = c4231g2;
            while (U10 != null) {
                C4231g c4231g4 = U10.f51839c;
                U10.f51839c = c4231g3;
                c4231g3 = U10;
                U10 = c4231g4;
            }
            while (c4231g3 != null) {
                c4231g = c4231g3.f51839c;
                Runnable runnable = c4231g3.f51837a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC4233i) {
                    RunnableC4233i runnableC4233i = (RunnableC4233i) runnable;
                    abstractC4242s = runnableC4233i.f51843a;
                    if (abstractC4242s.f51856a == runnableC4233i) {
                        if (f51854f.d(abstractC4242s, runnableC4233i, h(runnableC4233i.f51844b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c4231g3.f51838b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                c4231g3 = c4231g;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f51853e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public static Object g(Object obj) {
        if (obj instanceof C4228d) {
            Throwable th2 = ((C4228d) obj).f51833b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        }
        if (obj instanceof C4230f) {
            throw new ExecutionException(((C4230f) obj).f51835a);
        }
        if (obj == f51855g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(ListenableFuture listenableFuture) {
        Object obj;
        Throwable O6;
        if (listenableFuture instanceof InterfaceC4235k) {
            Object obj2 = ((AbstractC4242s) listenableFuture).f51856a;
            if (obj2 instanceof C4228d) {
                C4228d c4228d = (C4228d) obj2;
                if (c4228d.f51832a) {
                    obj2 = c4228d.f51833b != null ? new C4228d(c4228d.f51833b, false) : C4228d.f51831d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if ((listenableFuture instanceof AbstractC4429a) && (O6 = jc.g.O((AbstractC4429a) listenableFuture)) != null) {
            return new C4230f(O6);
        }
        boolean isCancelled = listenableFuture.isCancelled();
        boolean z5 = true;
        if ((!f51852d) && isCancelled) {
            C4228d c4228d2 = C4228d.f51831d;
            Objects.requireNonNull(c4228d2);
            return c4228d2;
        }
        boolean z6 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = listenableFuture.get();
                        break;
                    } catch (Error e10) {
                        e = e10;
                        return new C4230f(e);
                    }
                } catch (InterruptedException unused) {
                    z6 = z5;
                } catch (Throwable th2) {
                    if (z6) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e11) {
                e = e11;
                return new C4230f(e);
            } catch (CancellationException e12) {
                if (isCancelled) {
                    return new C4228d(e12, false);
                }
                return new C4230f(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e12));
            } catch (ExecutionException e13) {
                if (!isCancelled) {
                    return new C4230f(e13.getCause());
                }
                return new C4228d(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e13), false);
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        if (!isCancelled) {
            return obj == null ? f51855g : obj;
        }
        return new C4228d(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture), false);
    }

    @Override // nd.AbstractC4429a
    public final Throwable a() {
        if (!(this instanceof InterfaceC4235k)) {
            return null;
        }
        Object obj = this.f51856a;
        if (obj instanceof C4230f) {
            return ((C4230f) obj).f51835a;
        }
        return null;
    }

    public final void b(StringBuilder sb2) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th2) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (ExecutionException e10) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e10.getCause());
                sb2.append("]");
                return;
            } catch (Exception e11) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e11.getClass());
                sb2.append(" thrown from get()]");
                return;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        d(sb2, obj);
        sb2.append("]");
    }

    public void c() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f51856a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            boolean r4 = r0 instanceof md.RunnableC4233i
            r3 = r3 | r4
            if (r3 == 0) goto L5e
            boolean r3 = md.AbstractC4242s.f51852d
            if (r3 == 0) goto L1f
            md.d r3 = new md.d
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r4, r8)
            goto L29
        L1f:
            if (r8 == 0) goto L24
            md.d r3 = md.C4228d.f51830c
            goto L26
        L24:
            md.d r3 = md.C4228d.f51831d
        L26:
            java.util.Objects.requireNonNull(r3)
        L29:
            r4 = r7
            r5 = r2
        L2b:
            P4.y r6 = md.AbstractC4242s.f51854f
            boolean r6 = r6.d(r4, r0, r3)
            if (r6 == 0) goto L57
            e(r4, r8)
            boolean r4 = r0 instanceof md.RunnableC4233i
            if (r4 == 0) goto L56
            md.i r0 = (md.RunnableC4233i) r0
            com.google.common.util.concurrent.ListenableFuture r0 = r0.f51844b
            boolean r4 = r0 instanceof md.InterfaceC4235k
            if (r4 == 0) goto L53
            r4 = r0
            md.s r4 = (md.AbstractC4242s) r4
            java.lang.Object r0 = r4.f51856a
            if (r0 != 0) goto L4b
            r5 = r1
            goto L4c
        L4b:
            r5 = r2
        L4c:
            boolean r6 = r0 instanceof md.RunnableC4233i
            r5 = r5 | r6
            if (r5 == 0) goto L56
            r5 = r1
            goto L2b
        L53:
            r0.cancel(r8)
        L56:
            return r1
        L57:
            java.lang.Object r0 = r4.f51856a
            boolean r6 = r0 instanceof md.RunnableC4233i
            if (r6 != 0) goto L2b
            return r5
        L5e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: md.AbstractC4242s.cancel(boolean):boolean");
    }

    public final void d(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public Object get(long j10, TimeUnit timeUnit) {
        boolean z5;
        r rVar = r.f51849c;
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f51856a;
        if ((obj != null) && (!(obj instanceof RunnableC4233i))) {
            return g(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r rVar2 = this.f51858c;
            if (rVar2 != rVar) {
                r rVar3 = new r();
                z5 = true;
                do {
                    P4.y yVar = f51854f;
                    yVar.y0(rVar3, rVar2);
                    if (yVar.e(this, rVar2, rVar3)) {
                        do {
                            Ol.l.U(this, nanos);
                            if (Thread.interrupted()) {
                                k(rVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f51856a;
                            if ((obj2 != null) && (!(obj2 instanceof RunnableC4233i))) {
                                return g(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        k(rVar3);
                    } else {
                        rVar2 = this.f51858c;
                    }
                } while (rVar2 != rVar);
            }
            Object obj3 = this.f51856a;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z5 = true;
        while (nanos > 0) {
            Object obj4 = this.f51856a;
            if ((obj4 != null ? z5 : false) && (!(obj4 instanceof RunnableC4233i))) {
                return g(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String abstractC4242s = toString();
        String obj5 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj5.toLowerCase(locale);
        StringBuilder n = j0.f.n("Waited ", j10, " ");
        n.append(timeUnit.toString().toLowerCase(locale));
        String sb2 = n.toString();
        if (nanos + 1000 < 0) {
            String h6 = j0.f.h(sb2, " (plus ");
            long j11 = -nanos;
            long convert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(convert);
            boolean z6 = (convert == 0 || nanos2 > 1000) ? z5 : false;
            if (convert > 0) {
                String str = h6 + convert + " " + lowerCase;
                if (z6) {
                    str = j0.f.h(str, ",");
                }
                h6 = j0.f.h(str, " ");
            }
            if (z6) {
                h6 = h6 + nanos2 + " nanoseconds ";
            }
            sb2 = j0.f.h(h6, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(j0.f.h(sb2, " but future completed as timeout expired"));
        }
        throw new TimeoutException(j0.f.i(sb2, " for ", abstractC4242s));
    }

    public void i() {
    }

    public boolean isCancelled() {
        return this.f51856a instanceof C4228d;
    }

    public boolean isDone() {
        return (!(r0 instanceof RunnableC4233i)) & (this.f51856a != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String j() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void k(r rVar) {
        rVar.f51850a = null;
        while (true) {
            r rVar2 = this.f51858c;
            if (rVar2 == r.f51849c) {
                return;
            }
            r rVar3 = null;
            while (rVar2 != null) {
                r rVar4 = rVar2.f51851b;
                if (rVar2.f51850a != null) {
                    rVar3 = rVar2;
                } else if (rVar3 != null) {
                    rVar3.f51851b = rVar4;
                    if (rVar3.f51850a == null) {
                        break;
                    }
                } else if (!f51854f.e(this, rVar2, rVar4)) {
                    break;
                }
                rVar2 = rVar4;
            }
            return;
        }
    }

    public boolean l(Object obj) {
        if (obj == null) {
            obj = f51855g;
        }
        if (!f51854f.d(this, null, obj)) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean m(Throwable th2) {
        th2.getClass();
        if (!f51854f.d(this, null, new C4230f(th2))) {
            return false;
        }
        e(this, false);
        return true;
    }

    public boolean n(ListenableFuture listenableFuture) {
        C4230f c4230f;
        listenableFuture.getClass();
        Object obj = this.f51856a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (f51854f.d(this, null, h(listenableFuture))) {
                    e(this, false);
                    return true;
                }
                return false;
            }
            RunnableC4233i runnableC4233i = new RunnableC4233i(this, listenableFuture);
            if (f51854f.d(this, null, runnableC4233i)) {
                try {
                    listenableFuture.z(runnableC4233i, D.f51784a);
                    return true;
                } catch (Throwable th2) {
                    try {
                        c4230f = new C4230f(th2);
                    } catch (Error | Exception unused) {
                        c4230f = C4230f.f51834b;
                    }
                    f51854f.d(this, runnableC4233i, c4230f);
                    return true;
                }
            }
            obj = this.f51856a;
        }
        if (obj instanceof C4228d) {
            listenableFuture.cancel(((C4228d) obj).f51832a);
        }
        return false;
    }

    public final boolean o() {
        Object obj = this.f51856a;
        return (obj instanceof C4228d) && ((C4228d) obj).f51832a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto Lcf
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.b(r0)
            goto Lcf
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.f51856a
            boolean r4 = r3 instanceof md.RunnableC4233i
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L93
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            md.i r3 = (md.RunnableC4233i) r3
            com.google.common.util.concurrent.ListenableFuture r3 = r3.f51844b
            if (r3 != r6) goto L81
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L7d:
            r3 = move-exception
            goto L85
        L7f:
            r3 = move-exception
            goto L85
        L81:
            r0.append(r3)     // Catch: java.lang.StackOverflowError -> L7d java.lang.Exception -> L7f
            goto L8f
        L85:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8f:
            r0.append(r2)
            goto Lbf
        L93:
            java.lang.String r3 = r6.j()     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            boolean r4 = A2.k.a0(r3)     // Catch: java.lang.StackOverflowError -> L9f java.lang.Exception -> La1
            if (r4 == 0) goto Lb2
            r3 = 0
            goto Lb2
        L9f:
            r3 = move-exception
            goto La2
        La1:
            r3 = move-exception
        La2:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        Lb2:
            if (r3 == 0) goto Lbf
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Lbf:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Lcf
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.b(r0)
        Lcf:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: md.AbstractC4242s.toString():java.lang.String");
    }

    public void z(Runnable runnable, Executor executor) {
        C4231g c4231g;
        C4231g c4231g2 = C4231g.f51836d;
        P4.y.s(executor, "Executor was null.");
        if (!isDone() && (c4231g = this.f51857b) != c4231g2) {
            C4231g c4231g3 = new C4231g(runnable, executor);
            do {
                c4231g3.f51839c = c4231g;
                if (f51854f.c(this, c4231g, c4231g3)) {
                    return;
                } else {
                    c4231g = this.f51857b;
                }
            } while (c4231g != c4231g2);
        }
        f(runnable, executor);
    }

    public Object get() {
        Object obj;
        r rVar = r.f51849c;
        if (!Thread.interrupted()) {
            Object obj2 = this.f51856a;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC4233i))) {
                return g(obj2);
            }
            r rVar2 = this.f51858c;
            if (rVar2 != rVar) {
                r rVar3 = new r();
                do {
                    P4.y yVar = f51854f;
                    yVar.y0(rVar3, rVar2);
                    if (yVar.e(this, rVar2, rVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f51856a;
                            } else {
                                k(rVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC4233i))));
                        return g(obj);
                    }
                    rVar2 = this.f51858c;
                } while (rVar2 != rVar);
            }
            Object obj3 = this.f51856a;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
