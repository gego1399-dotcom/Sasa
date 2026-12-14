package nl;

import Od.w;
import dl.InterfaceC3054m;
import dl.R0;
import fl.C3321b;
import il.AbstractC3773b;
import il.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import ll.C4176e;
import ll.InterfaceC4177f;

/* renamed from: nl.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4457h {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53297c = AtomicReferenceFieldUpdater.newUpdater(C4457h.class, Object.class, "head$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f53298d = AtomicLongFieldUpdater.newUpdater(C4457h.class, "deqIdx$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53299e = AtomicReferenceFieldUpdater.newUpdater(C4457h.class, Object.class, "tail$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f53300f = AtomicLongFieldUpdater.newUpdater(C4457h.class, "enqIdx$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53301g = AtomicIntegerFieldUpdater.newUpdater(C4457h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f53302a;

    /* renamed from: b, reason: collision with root package name */
    public final C3321b f53303b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C4457h(int i10, int i11) {
        this.f53302a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(j0.f.f(i10, "The number of acquired permits should be in 0..").toString());
        }
        C4460k c4460k = new C4460k(0L, null, 2);
        this.head$volatile = c4460k;
        this.tail$volatile = c4460k;
        this._availablePermits$volatile = i10 - i11;
        this.f53303b = new C3321b(2, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0025, code lost:
    
        r4.j(kotlin.Unit.INSTANCE, r3.f53303b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Cj.c r4) {
        /*
            r3 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = nl.C4457h.f53301g
            int r1 = r0.getAndDecrement(r3)
            int r2 = r3.f53302a
            if (r1 > r2) goto L0
            if (r1 <= 0) goto Lf
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        Lf:
            kotlin.coroutines.Continuation r4 = Bj.g.intercepted(r4)
            dl.n r4 = dl.J.r(r4)
            boolean r1 = r3.e(r4)     // Catch: java.lang.Throwable -> L4d
            if (r1 != 0) goto L33
        L1d:
            int r1 = r0.getAndDecrement(r3)     // Catch: java.lang.Throwable -> L4d
            if (r1 > r2) goto L1d
            if (r1 <= 0) goto L2d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4d
            fl.b r1 = r3.f53303b     // Catch: java.lang.Throwable -> L4d
            r4.j(r0, r1)     // Catch: java.lang.Throwable -> L4d
            goto L33
        L2d:
            boolean r1 = r3.e(r4)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L1d
        L33:
            java.lang.Object r4 = r4.r()
            Bj.h.getCOROUTINE_SUSPENDED()
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L41
            goto L43
        L41:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L43:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L4a
            return r4
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L4d:
            r0 = move-exception
            r4.A()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.C4457h.d(Cj.c):java.lang.Object");
    }

    public final boolean e(R0 r02) {
        Object a2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53299e;
        C4460k c4460k = (C4460k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f53300f.getAndIncrement(this);
        C4455f c4455f = C4455f.f53295a;
        long j10 = andIncrement / AbstractC4459j.f53309f;
        loop0: while (true) {
            a2 = AbstractC3773b.a(c4460k, j10, c4455f);
            if (!il.h.c(a2)) {
                s b7 = il.h.b(a2);
                while (true) {
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f47253c >= b7.f47253c) {
                        break loop0;
                    }
                    if (!b7.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, b7)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (b7.f()) {
                                b7.e();
                            }
                        }
                    }
                    if (sVar.f()) {
                        sVar.e();
                    }
                }
            } else {
                break;
            }
        }
        C4460k c4460k2 = (C4460k) il.h.b(a2);
        AtomicReferenceArray atomicReferenceArray = c4460k2.f53310e;
        int i10 = (int) (andIncrement % AbstractC4459j.f53309f);
        while (!atomicReferenceArray.compareAndSet(i10, null, r02)) {
            if (atomicReferenceArray.get(i10) != null) {
                w wVar = AbstractC4459j.f53305b;
                w wVar2 = AbstractC4459j.f53306c;
                while (!atomicReferenceArray.compareAndSet(i10, wVar, wVar2)) {
                    if (atomicReferenceArray.get(i10) != wVar) {
                        return false;
                    }
                }
                ((InterfaceC3054m) r02).j(Unit.INSTANCE, this.f53303b);
                return true;
            }
        }
        r02.b(c4460k2, i10);
        return true;
    }

    public final void f() {
        int i10;
        Object a2;
        boolean z5;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f53301g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f53302a;
            if (andIncrement >= i11) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53297c;
            C4460k c4460k = (C4460k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f53298d.getAndIncrement(this);
            long j10 = andIncrement2 / AbstractC4459j.f53309f;
            C4456g c4456g = C4456g.f53296a;
            while (true) {
                a2 = AbstractC3773b.a(c4460k, j10, c4456g);
                if (il.h.c(a2)) {
                    break;
                }
                s b7 = il.h.b(a2);
                while (true) {
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f47253c >= b7.f47253c) {
                        break;
                    }
                    if (!b7.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, b7)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (b7.f()) {
                                b7.e();
                            }
                        }
                    }
                    if (sVar.f()) {
                        sVar.e();
                    }
                }
            }
            C4460k c4460k2 = (C4460k) il.h.b(a2);
            AtomicReferenceArray atomicReferenceArray = c4460k2.f53310e;
            c4460k2.b();
            z5 = false;
            if (c4460k2.f47253c <= j10) {
                int i12 = (int) (andIncrement2 % AbstractC4459j.f53309f);
                Object andSet = atomicReferenceArray.getAndSet(i12, AbstractC4459j.f53305b);
                if (andSet == null) {
                    int i13 = AbstractC4459j.f53304a;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (atomicReferenceArray.get(i12) == AbstractC4459j.f53306c) {
                            z5 = true;
                            break;
                        }
                    }
                    w wVar = AbstractC4459j.f53305b;
                    w wVar2 = AbstractC4459j.f53307d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i12, wVar, wVar2)) {
                            if (atomicReferenceArray.get(i12) != wVar) {
                                break;
                            }
                        } else {
                            z5 = true;
                            break;
                        }
                    }
                    z5 = !z5;
                } else if (andSet != AbstractC4459j.f53308e) {
                    if (!(andSet instanceof InterfaceC3054m)) {
                        if (!(andSet instanceof InterfaceC4177f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((C4176e) ((InterfaceC4177f) andSet)).g(this, Unit.INSTANCE) != 0) {
                        }
                        z5 = true;
                        break;
                        break;
                    }
                    InterfaceC3054m interfaceC3054m = (InterfaceC3054m) andSet;
                    w o3 = interfaceC3054m.o(Unit.INSTANCE, this.f53303b);
                    if (o3 != null) {
                        interfaceC3054m.x(o3);
                        z5 = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z5);
    }
}
