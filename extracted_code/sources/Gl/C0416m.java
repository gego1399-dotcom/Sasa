package Gl;

import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0416m {

    /* renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f5957a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f5958b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f5959c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f5960d = new ArrayDeque();

    public final synchronized ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor;
        try {
            if (this.f5957a == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                SynchronousQueue synchronousQueue = new SynchronousQueue();
                String name = Hl.b.f6709g + " Dispatcher";
                Intrinsics.d(name, "name");
                this.f5957a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new Hl.a(name, false));
            }
            threadPoolExecutor = this.f5957a;
            Intrinsics.checkNotNull(threadPoolExecutor);
        } catch (Throwable th2) {
            throw th2;
        }
        return threadPoolExecutor;
    }

    public final void b(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            Unit unit = Unit.INSTANCE;
        }
        d();
    }

    public final void c(Kl.g gVar) {
        gVar.f9306b.decrementAndGet();
        b(this.f5959c, gVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r8 = this;
            byte[] r0 = Hl.b.f6703a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r8)
            java.util.ArrayDeque r1 = r8.f5958b     // Catch: java.lang.Throwable -> L43
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = "readyAsyncCalls.iterator()"
            kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch: java.lang.Throwable -> L43
        L13:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L45
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L43
            Kl.g r2 = (Kl.g) r2     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque r3 = r8.f5959c     // Catch: java.lang.Throwable -> L43
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L43
            r4 = 64
            if (r3 >= r4) goto L45
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f9306b     // Catch: java.lang.Throwable -> L43
            int r3 = r3.get()     // Catch: java.lang.Throwable -> L43
            r4 = 5
            if (r3 >= r4) goto L13
            r1.remove()     // Catch: java.lang.Throwable -> L43
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f9306b     // Catch: java.lang.Throwable -> L43
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L43
            r0.add(r2)     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque r3 = r8.f5959c     // Catch: java.lang.Throwable -> L43
            r3.add(r2)     // Catch: java.lang.Throwable -> L43
            goto L13
        L43:
            r0 = move-exception
            goto La1
        L45:
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L43
            java.util.ArrayDeque r1 = r8.f5959c     // Catch: java.lang.Throwable -> L9e
            r1.size()     // Catch: java.lang.Throwable -> L9e
            java.util.ArrayDeque r1 = r8.f5960d     // Catch: java.lang.Throwable -> L9e
            r1.size()     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L43
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L43
            monitor-exit(r8)
            int r1 = r0.size()
            r2 = 0
        L59:
            if (r2 >= r1) goto L9d
            java.lang.Object r3 = r0.get(r2)
            Kl.g r3 = (Kl.g) r3
            java.util.concurrent.ExecutorService r4 = r8.a()
            r3.getClass()
            java.lang.String r5 = "executorService"
            kotlin.jvm.internal.Intrinsics.d(r4, r5)
            Kl.j r5 = r3.f9307c
            byte[] r6 = Hl.b.f6703a
            java.util.concurrent.ThreadPoolExecutor r4 = (java.util.concurrent.ThreadPoolExecutor) r4     // Catch: java.util.concurrent.RejectedExecutionException -> L77 java.lang.Throwable -> L94
            r4.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L77 java.lang.Throwable -> L94
            goto L91
        L77:
            r4 = move-exception
            java.io.InterruptedIOException r6 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L94
            java.lang.String r7 = "executor rejected"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L94
            r6.initCause(r4)     // Catch: java.lang.Throwable -> L94
            r5.i(r6)     // Catch: java.lang.Throwable -> L94
            Gl.e r4 = r3.f9305a     // Catch: java.lang.Throwable -> L94
            r4.i(r5, r6)     // Catch: java.lang.Throwable -> L94
            Gl.A r4 = r5.f9309a
            Gl.m r4 = r4.f5792a
            r4.c(r3)
        L91:
            int r2 = r2 + 1
            goto L59
        L94:
            r0 = move-exception
            Gl.A r1 = r5.f9309a
            Gl.m r1 = r1.f5792a
            r1.c(r3)
            throw r0
        L9d:
            return
        L9e:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9e
            throw r0     // Catch: java.lang.Throwable -> L43
        La1:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Gl.C0416m.d():void");
    }
}
