package kl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref;

/* renamed from: kl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4057a extends Thread {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f50748i = AtomicIntegerFieldUpdater.newUpdater(C4057a.class, "workerCtl$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final C4069m f50749a;

    /* renamed from: b, reason: collision with root package name */
    public final Ref.ObjectRef f50750b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC4058b f50751c;

    /* renamed from: d, reason: collision with root package name */
    public long f50752d;

    /* renamed from: e, reason: collision with root package name */
    public long f50753e;

    /* renamed from: f, reason: collision with root package name */
    public int f50754f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f50755g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExecutorC4059c f50756h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C4057a(ExecutorC4059c executorC4059c, int i10) {
        this.f50756h = executorC4059c;
        setDaemon(true);
        setContextClassLoader(ExecutorC4059c.class.getClassLoader());
        this.f50749a = new C4069m();
        this.f50750b = new Ref.ObjectRef();
        this.f50751c = EnumC4058b.f50760d;
        this.nextParkedWorker = ExecutorC4059c.f50766k;
        int nanoTime = (int) System.nanoTime();
        this.f50754f = nanoTime == 0 ? 42 : nanoTime;
        f(i10);
    }

    public final AbstractRunnableC4065i a(boolean z5) {
        AbstractRunnableC4065i e10;
        AbstractRunnableC4065i e11;
        long j10;
        EnumC4058b enumC4058b = this.f50751c;
        EnumC4058b enumC4058b2 = EnumC4058b.f50757a;
        ExecutorC4059c executorC4059c = this.f50756h;
        AbstractRunnableC4065i abstractRunnableC4065i = null;
        C4069m c4069m = this.f50749a;
        if (enumC4058b != enumC4058b2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC4059c.f50764i;
            do {
                j10 = atomicLongFieldUpdater.get(executorC4059c);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    c4069m.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4069m.f50789b;
                        AbstractRunnableC4065i abstractRunnableC4065i2 = (AbstractRunnableC4065i) atomicReferenceFieldUpdater.get(c4069m);
                        if (abstractRunnableC4065i2 != null && abstractRunnableC4065i2.f50780b) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c4069m, abstractRunnableC4065i2, null)) {
                                if (atomicReferenceFieldUpdater.get(c4069m) != abstractRunnableC4065i2) {
                                    break;
                                }
                            }
                            abstractRunnableC4065i = abstractRunnableC4065i2;
                            break loop1;
                        }
                    }
                    int i10 = C4069m.f50791d.get(c4069m);
                    int i11 = C4069m.f50790c.get(c4069m);
                    while (true) {
                        if (i10 == i11 || C4069m.f50792e.get(c4069m) == 0) {
                            break;
                        }
                        i11--;
                        AbstractRunnableC4065i c2 = c4069m.c(i11, true);
                        if (c2 != null) {
                            abstractRunnableC4065i = c2;
                            break;
                        }
                    }
                    if (abstractRunnableC4065i != null) {
                        return abstractRunnableC4065i;
                    }
                    AbstractRunnableC4065i abstractRunnableC4065i3 = (AbstractRunnableC4065i) executorC4059c.f50772f.c();
                    return abstractRunnableC4065i3 == null ? i(1) : abstractRunnableC4065i3;
                }
            } while (!ExecutorC4059c.f50764i.compareAndSet(executorC4059c, j10, j10 - 4398046511104L));
            this.f50751c = EnumC4058b.f50757a;
        }
        if (z5) {
            boolean z6 = d(executorC4059c.f50767a * 2) == 0;
            if (z6 && (e11 = e()) != null) {
                return e11;
            }
            c4069m.getClass();
            AbstractRunnableC4065i abstractRunnableC4065i4 = (AbstractRunnableC4065i) C4069m.f50789b.getAndSet(c4069m, null);
            if (abstractRunnableC4065i4 == null) {
                abstractRunnableC4065i4 = c4069m.b();
            }
            if (abstractRunnableC4065i4 != null) {
                return abstractRunnableC4065i4;
            }
            if (!z6 && (e10 = e()) != null) {
                return e10;
            }
        } else {
            AbstractRunnableC4065i e12 = e();
            if (e12 != null) {
                return e12;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i10) {
        int i11 = this.f50754f;
        int i12 = i11 ^ (i11 << 13);
        int i13 = i12 ^ (i12 >> 17);
        int i14 = i13 ^ (i13 << 5);
        this.f50754f = i14;
        int i15 = i10 - 1;
        return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
    }

    public final AbstractRunnableC4065i e() {
        int d7 = d(2);
        ExecutorC4059c executorC4059c = this.f50756h;
        if (d7 == 0) {
            AbstractRunnableC4065i abstractRunnableC4065i = (AbstractRunnableC4065i) executorC4059c.f50771e.c();
            return abstractRunnableC4065i != null ? abstractRunnableC4065i : (AbstractRunnableC4065i) executorC4059c.f50772f.c();
        }
        AbstractRunnableC4065i abstractRunnableC4065i2 = (AbstractRunnableC4065i) executorC4059c.f50772f.c();
        return abstractRunnableC4065i2 != null ? abstractRunnableC4065i2 : (AbstractRunnableC4065i) executorC4059c.f50771e.c();
    }

    public final void f(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f50756h.f50770d);
        sb2.append("-worker-");
        sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
        setName(sb2.toString());
        this.indexInArray = i10;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(EnumC4058b enumC4058b) {
        EnumC4058b enumC4058b2 = this.f50751c;
        boolean z5 = enumC4058b2 == EnumC4058b.f50757a;
        if (z5) {
            ExecutorC4059c.f50764i.addAndGet(this.f50756h, 4398046511104L);
        }
        if (enumC4058b2 != enumC4058b) {
            this.f50751c = enumC4058b;
        }
        return z5;
    }

    public final AbstractRunnableC4065i i(int i10) {
        long j10;
        AbstractRunnableC4065i abstractRunnableC4065i;
        long j11;
        long j12;
        AbstractRunnableC4065i abstractRunnableC4065i2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC4059c.f50764i;
        ExecutorC4059c executorC4059c = this.f50756h;
        int i11 = (int) (atomicLongFieldUpdater.get(executorC4059c) & 2097151);
        AbstractRunnableC4065i abstractRunnableC4065i3 = null;
        if (i11 < 2) {
            return null;
        }
        int d7 = d(i11);
        int i12 = 0;
        long j13 = Long.MAX_VALUE;
        while (i12 < i11) {
            d7++;
            if (d7 > i11) {
                d7 = 1;
            }
            C4057a c4057a = (C4057a) executorC4059c.f50773g.b(d7);
            if (c4057a != null && c4057a != this) {
                C4069m c4069m = c4057a.f50749a;
                if (i10 == 3) {
                    abstractRunnableC4065i = c4069m.b();
                    j10 = 0;
                } else {
                    c4069m.getClass();
                    int i13 = C4069m.f50791d.get(c4069m);
                    int i14 = C4069m.f50790c.get(c4069m);
                    boolean z5 = i10 == 1;
                    while (true) {
                        if (i13 == i14) {
                            j10 = 0;
                            break;
                        }
                        j10 = 0;
                        if (!z5 || C4069m.f50792e.get(c4069m) != 0) {
                            int i15 = i13 + 1;
                            abstractRunnableC4065i = c4069m.c(i13, z5);
                            if (abstractRunnableC4065i != null) {
                                break;
                            }
                            i13 = i15;
                        } else {
                            break;
                        }
                    }
                    abstractRunnableC4065i = abstractRunnableC4065i3;
                }
                Ref.ObjectRef objectRef = this.f50750b;
                if (abstractRunnableC4065i != null) {
                    objectRef.f50892a = abstractRunnableC4065i;
                    abstractRunnableC4065i2 = abstractRunnableC4065i3;
                    j12 = -1;
                    j11 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4069m.f50789b;
                        AbstractRunnableC4065i abstractRunnableC4065i4 = (AbstractRunnableC4065i) atomicReferenceFieldUpdater.get(c4069m);
                        if (abstractRunnableC4065i4 == null) {
                            j11 = -1;
                            break;
                        }
                        j11 = -1;
                        if (((abstractRunnableC4065i4.f50780b ? 1 : 2) & i10) == 0) {
                            break;
                        }
                        AbstractC4067k.f50787f.getClass();
                        C4069m c4069m2 = c4069m;
                        long nanoTime = System.nanoTime() - abstractRunnableC4065i4.f50779a;
                        long j14 = AbstractC4067k.f50783b;
                        if (nanoTime < j14) {
                            j12 = j14 - nanoTime;
                            abstractRunnableC4065i2 = null;
                            break;
                        }
                        do {
                            abstractRunnableC4065i2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(c4069m2, abstractRunnableC4065i4, null)) {
                                objectRef.f50892a = abstractRunnableC4065i4;
                                j12 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(c4069m2) == abstractRunnableC4065i4);
                        c4069m = c4069m2;
                        abstractRunnableC4065i3 = null;
                    }
                    j12 = -2;
                    abstractRunnableC4065i2 = abstractRunnableC4065i3;
                }
                if (j12 == j11) {
                    AbstractRunnableC4065i abstractRunnableC4065i5 = (AbstractRunnableC4065i) objectRef.f50892a;
                    objectRef.f50892a = abstractRunnableC4065i2;
                    return abstractRunnableC4065i5;
                }
                if (j12 > j10) {
                    j13 = Math.min(j13, j12);
                }
            }
            i12++;
            abstractRunnableC4065i3 = null;
        }
        if (j13 == Long.MAX_VALUE) {
            j13 = 0;
        }
        this.f50753e = j13;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl.C4057a.run():void");
    }
}
