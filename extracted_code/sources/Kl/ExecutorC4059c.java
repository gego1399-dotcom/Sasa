package kl;

import A.B;
import Od.w;
import Rh.C;
import dl.J;
import il.q;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC4059c implements Executor, Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f50763h = AtomicLongFieldUpdater.newUpdater(ExecutorC4059c.class, "parkedWorkersStack$volatile");

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f50764i = AtomicLongFieldUpdater.newUpdater(ExecutorC4059c.class, "controlState$volatile");

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f50765j = AtomicIntegerFieldUpdater.newUpdater(ExecutorC4059c.class, "_isTerminated$volatile");

    /* renamed from: k, reason: collision with root package name */
    public static final w f50766k = new w("NOT_IN_STACK", 3);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f50767a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50768b;

    /* renamed from: c, reason: collision with root package name */
    public final long f50769c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final String f50770d;

    /* renamed from: e, reason: collision with root package name */
    public final C4062f f50771e;

    /* renamed from: f, reason: collision with root package name */
    public final C4062f f50772f;

    /* renamed from: g, reason: collision with root package name */
    public final q f50773g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC4059c(int i10, int i11, long j10, String str) {
        this.f50767a = i10;
        this.f50768b = i11;
        this.f50769c = j10;
        this.f50770d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(C.j(i10, "Core pool size ", " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(j0.f.g(i11, "Max pool size ", i10, " should be greater than or equals to core pool size ").toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(C.j(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(B.l("Idle worker keep alive time ", j10, " must be positive").toString());
        }
        this.f50771e = new C4062f();
        this.f50772f = new C4062f();
        this.f50773g = new q((i10 + 1) * 2);
        this.controlState$volatile = i10 << 42;
    }

    public static /* synthetic */ void c(ExecutorC4059c executorC4059c, Runnable runnable, int i10) {
        executorC4059c.b(runnable, false, (i10 & 4) == 0);
    }

    public final int a() {
        synchronized (this.f50773g) {
            try {
                if (f50765j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f50764i;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f50767a) {
                    return 0;
                }
                if (i10 >= this.f50768b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f50773g.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C4057a c4057a = new C4057a(this, i12);
                this.f50773g.c(i12, c4057a);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                c4057a.start();
                return i13;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b(Runnable runnable, boolean z5, boolean z6) {
        AbstractRunnableC4065i c4066j;
        EnumC4058b enumC4058b;
        AbstractC4067k.f50787f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC4065i) {
            c4066j = (AbstractRunnableC4065i) runnable;
            c4066j.f50779a = nanoTime;
            c4066j.f50780b = z5;
        } else {
            c4066j = new C4066j(runnable, nanoTime, z5);
        }
        boolean z10 = c4066j.f50780b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50764i;
        long addAndGet = z10 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        C4057a c4057a = currentThread instanceof C4057a ? (C4057a) currentThread : null;
        if (c4057a == null || !Intrinsics.areEqual(c4057a.f50756h, this)) {
            c4057a = null;
        }
        if (c4057a != null && (enumC4058b = c4057a.f50751c) != EnumC4058b.f50761e && (c4066j.f50780b || enumC4058b != EnumC4058b.f50758b)) {
            c4057a.f50755g = true;
            C4069m c4069m = c4057a.f50749a;
            if (z6) {
                c4066j = c4069m.a(c4066j);
            } else {
                c4069m.getClass();
                AbstractRunnableC4065i abstractRunnableC4065i = (AbstractRunnableC4065i) C4069m.f50789b.getAndSet(c4069m, c4066j);
                c4066j = abstractRunnableC4065i == null ? null : c4069m.a(abstractRunnableC4065i);
            }
        }
        if (c4066j != null) {
            if (!(c4066j.f50780b ? this.f50772f.a(c4066j) : this.f50771e.a(c4066j))) {
                throw new RejectedExecutionException(B.q(new StringBuilder(), this.f50770d, " was terminated"));
            }
        }
        if (z10) {
            if (f() || e(addAndGet)) {
                return;
            }
            f();
            return;
        }
        if (f() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
    
        if (r1 == null) goto L44;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl.ExecutorC4059c.close():void");
    }

    public final void d(C4057a c4057a, int i10, int i11) {
        while (true) {
            long j10 = f50763h.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object c2 = c4057a.c();
                    while (true) {
                        if (c2 == f50766k) {
                            i12 = -1;
                            break;
                        }
                        if (c2 == null) {
                            i12 = 0;
                            break;
                        }
                        C4057a c4057a2 = (C4057a) c2;
                        int b7 = c4057a2.b();
                        if (b7 != 0) {
                            i12 = b7;
                            break;
                        }
                        c2 = c4057a2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                if (f50763h.compareAndSet(this, j10, i12 | j11)) {
                    return;
                }
            }
        }
    }

    public final boolean e(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f50767a;
        if (i10 < i11) {
            int a2 = a();
            if (a2 == 1 && i11 > 1) {
                a();
            }
            if (a2 > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(this, runnable, 6);
    }

    public final boolean f() {
        w wVar;
        int i10;
        while (true) {
            long j10 = f50763h.get(this);
            C4057a c4057a = (C4057a) this.f50773g.b((int) (2097151 & j10));
            if (c4057a == null) {
                c4057a = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object c2 = c4057a.c();
                while (true) {
                    wVar = f50766k;
                    if (c2 == wVar) {
                        i10 = -1;
                        break;
                    }
                    if (c2 == null) {
                        i10 = 0;
                        break;
                    }
                    C4057a c4057a2 = (C4057a) c2;
                    i10 = c4057a2.b();
                    if (i10 != 0) {
                        break;
                    }
                    c2 = c4057a2.c();
                }
                if (i10 >= 0) {
                    if (f50763h.compareAndSet(this, j10, i10 | j11)) {
                        c4057a.g(wVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (c4057a == null) {
                return false;
            }
            if (C4057a.f50748i.compareAndSet(c4057a, -1, 0)) {
                LockSupport.unpark(c4057a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        q qVar = this.f50773g;
        int a2 = qVar.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < a2; i15++) {
            C4057a c4057a = (C4057a) qVar.b(i15);
            if (c4057a != null) {
                C4069m c4069m = c4057a.f50749a;
                c4069m.getClass();
                int i16 = C4069m.f50789b.get(c4069m) != null ? (C4069m.f50790c.get(c4069m) - C4069m.f50791d.get(c4069m)) + 1 : C4069m.f50790c.get(c4069m) - C4069m.f50791d.get(c4069m);
                int ordinal = c4057a.f50751c.ordinal();
                if (ordinal == 0) {
                    i10++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 1) {
                    i11++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('b');
                    arrayList.add(sb3.toString());
                } else if (ordinal == 2) {
                    i12++;
                } else if (ordinal == 3) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = f50764i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f50770d);
        sb5.append('@');
        sb5.append(J.p(this));
        sb5.append("[Pool Size {core = ");
        int i17 = this.f50767a;
        sb5.append(i17);
        sb5.append(", max = ");
        B.w(sb5, this.f50768b, "}, Worker States {CPU = ", i10, ", blocking = ");
        B.w(sb5, i11, ", parked = ", i12, ", dormant = ");
        B.w(sb5, i13, ", terminated = ", i14, "}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f50771e.b());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f50772f.b());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i17 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
