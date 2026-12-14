package dl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3041f0 extends AbstractC3043g0 implements O {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f42993f = AtomicReferenceFieldUpdater.newUpdater(AbstractC3041f0.class, Object.class, "_queue$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f42994g = AtomicReferenceFieldUpdater.newUpdater(AbstractC3041f0.class, Object.class, "_delayed$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f42995h = AtomicIntegerFieldUpdater.newUpdater(AbstractC3041f0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    public Y a(long j10, Runnable runnable, Aj.k kVar) {
        return kotlin.jvm.internal.j.Q(j10, runnable, kVar);
    }

    @Override // dl.AbstractC3043g0
    public final long g0() {
        Runnable runnable;
        AbstractRunnableC3037d0 abstractRunnableC3037d0;
        Od.w wVar = J.f42940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f42993f;
        if (!i0()) {
            o0();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof il.n)) {
                    if (obj != wVar) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                    break;
                }
                il.n nVar = (il.n) obj;
                Object d7 = nVar.d();
                if (d7 != il.n.f47244g) {
                    runnable = (Runnable) d7;
                    break;
                }
                il.n c2 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c2) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kotlin.collections.m mVar = this.f43002d;
            if (((mVar == null || mVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof il.n) {
                        long j10 = il.n.f47243f.get((il.n) obj2);
                        if (((int) (1073741823 & j10)) != ((int) ((j10 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == wVar) {
                        return Long.MAX_VALUE;
                    }
                }
                C3039e0 c3039e0 = (C3039e0) f42994g.get(this);
                if (c3039e0 != null) {
                    synchronized (c3039e0) {
                        AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = c3039e0.f47261a;
                        abstractRunnableC3037d0 = abstractRunnableC3037d0Arr != null ? abstractRunnableC3037d0Arr[0] : null;
                    }
                    if (abstractRunnableC3037d0 != null) {
                        long nanoTime = abstractRunnableC3037d0.f42985a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // dl.O
    public final void j(long j10, C3056n c3056n) {
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C3033b0 c3033b0 = new C3033b0(this, j11 + nanoTime, c3056n);
            x0(nanoTime, c3033b0);
            c3056n.v(new C3050k(1, c3033b0));
        }
    }

    public void n0(Runnable runnable) {
        o0();
        if (!p0(runnable)) {
            K.f42951i.n0(runnable);
            return;
        }
        Thread c0 = c0();
        if (Thread.currentThread() != c0) {
            LockSupport.unpark(c0);
        }
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        n0(runnable);
    }

    public final void o0() {
        AbstractRunnableC3037d0 abstractRunnableC3037d0;
        C3039e0 c3039e0 = (C3039e0) f42994g.get(this);
        if (c3039e0 == null || il.x.f47260b.get(c3039e0) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (c3039e0) {
                try {
                    AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = c3039e0.f47261a;
                    AbstractRunnableC3037d0 abstractRunnableC3037d02 = abstractRunnableC3037d0Arr != null ? abstractRunnableC3037d0Arr[0] : null;
                    if (abstractRunnableC3037d02 != null) {
                        abstractRunnableC3037d0 = ((nanoTime - abstractRunnableC3037d02.f42985a) > 0L ? 1 : ((nanoTime - abstractRunnableC3037d02.f42985a) == 0L ? 0 : -1)) >= 0 ? p0(abstractRunnableC3037d02) : false ? c3039e0.b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (abstractRunnableC3037d0 != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p0(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = dl.AbstractC3041f0.f42993f
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = dl.AbstractC3041f0.f42995h
            int r2 = r2.get(r5)
            r3 = 1
            if (r2 != r3) goto L10
            goto L4a
        L10:
            if (r1 != 0) goto L21
        L12:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L1a
            goto L62
        L1a:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L12
            goto L0
        L21:
            boolean r2 = r1 instanceof il.n
            if (r2 == 0) goto L46
            r2 = r1
            il.n r2 = (il.n) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L62
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            il.n r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            Od.w r2 = dl.J.f42940c
            if (r1 != r2) goto L4c
        L4a:
            r6 = 0
            return r6
        L4c:
            il.n r2 = new il.n
            r4 = 8
            r2.<init>(r4, r3)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r2.a(r4)
            r2.a(r6)
        L5c:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L63
        L62:
            return r3
        L63:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.AbstractC3041f0.p0(java.lang.Runnable):boolean");
    }

    @Override // dl.AbstractC3043g0
    public void shutdown() {
        AbstractRunnableC3037d0 b7;
        I0.f42937a.set(null);
        f42995h.set(this, 1);
        Od.w wVar = J.f42940c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f42993f;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof il.n)) {
                    if (obj != wVar) {
                        il.n nVar = new il.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((il.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, wVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (g0() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            C3039e0 c3039e0 = (C3039e0) f42994g.get(this);
            if (c3039e0 == null) {
                return;
            }
            synchronized (c3039e0) {
                b7 = il.x.f47260b.get(c3039e0) > 0 ? c3039e0.b(0) : null;
            }
            if (b7 == null) {
                return;
            } else {
                j0(nanoTime, b7);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if ((il.x.f47260b.get(r0) == 0) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t0() {
        /*
            r7 = this;
            kotlin.collections.m r0 = r7.f43002d
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = dl.AbstractC3041f0.f42994g
            java.lang.Object r0 = r0.get(r7)
            dl.e0 r0 = (dl.C3039e0) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = il.x.f47260b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = dl.AbstractC3041f0.f42993f
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L30
            goto L53
        L30:
            boolean r3 = r0 instanceof il.n
            if (r3 == 0) goto L4f
            il.n r0 = (il.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = il.n.f47243f
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            Od.w r3 = dl.J.f42940c
            if (r0 != r3) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.AbstractC3041f0.t0():boolean");
    }

    public final void x0(long j10, AbstractRunnableC3037d0 abstractRunnableC3037d0) {
        int b7;
        Thread c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f42994g;
        if (f42995h.get(this) == 1) {
            b7 = 1;
        } else {
            C3039e0 c3039e0 = (C3039e0) atomicReferenceFieldUpdater.get(this);
            if (c3039e0 == null) {
                C3039e0 c3039e02 = new C3039e0();
                c3039e02.f42989c = j10;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c3039e02) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                Intrinsics.checkNotNull(obj);
                c3039e0 = (C3039e0) obj;
            }
            b7 = abstractRunnableC3037d0.b(j10, c3039e0, this);
        }
        if (b7 != 0) {
            if (b7 == 1) {
                j0(j10, abstractRunnableC3037d0);
                return;
            } else {
                if (b7 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C3039e0 c3039e03 = (C3039e0) atomicReferenceFieldUpdater.get(this);
        if (c3039e03 != null) {
            synchronized (c3039e03) {
                AbstractRunnableC3037d0[] abstractRunnableC3037d0Arr = c3039e03.f47261a;
                r2 = abstractRunnableC3037d0Arr != null ? abstractRunnableC3037d0Arr[0] : null;
            }
        }
        if (r2 != abstractRunnableC3037d0 || Thread.currentThread() == (c0 = c0())) {
            return;
        }
        LockSupport.unpark(c0);
    }
}
