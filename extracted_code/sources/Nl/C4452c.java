package nl;

import Od.w;
import dl.J;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: nl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4452c extends C4457h implements InterfaceC4450a {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f53293h = AtomicReferenceFieldUpdater.newUpdater(C4452c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C4452c(boolean z5) {
        super(1, z5 ? 1 : 0);
        this.owner$volatile = z5 ? null : AbstractC4453d.f53294a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0022, code lost:
    
        r1.j(kotlin.Unit.INSTANCE, r4.f53303b);
     */
    @Override // nl.InterfaceC4450a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r4.tryLock()
            if (r0 == 0) goto L9
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L9:
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r5)
            dl.n r0 = dl.J.r(r0)
            nl.b r1 = new nl.b     // Catch: java.lang.Throwable -> L50
            r1.<init>(r4, r0)     // Catch: java.lang.Throwable -> L50
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = nl.C4457h.f53301g     // Catch: java.lang.Throwable -> L50
            int r2 = r2.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L50
            int r3 = r4.f53302a     // Catch: java.lang.Throwable -> L50
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L2a
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L50
            fl.b r3 = r4.f53303b     // Catch: java.lang.Throwable -> L50
            r1.j(r2, r3)     // Catch: java.lang.Throwable -> L50
            goto L30
        L2a:
            boolean r2 = r4.e(r1)     // Catch: java.lang.Throwable -> L50
            if (r2 == 0) goto L16
        L30:
            java.lang.Object r0 = r0.r()
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L3d
            A2.k.Q(r5)
        L3d:
            java.lang.Object r5 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r0 != r5) goto L44
            goto L46
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L46:
            java.lang.Object r5 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r0 != r5) goto L4d
            return r0
        L4d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L50:
            r5 = move-exception
            r0.A()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.C4452c.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // nl.InterfaceC4450a
    public final boolean b() {
        return Math.max(C4457h.f53301g.get(this), 0) == 0;
    }

    @Override // nl.InterfaceC4450a
    public final void c(Object obj) {
        while (b()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f53293h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            w wVar = AbstractC4453d.f53294a;
            if (obj2 != wVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, wVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    f();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + J.p(this) + "[isLocked=" + b() + ",owner=" + f53293h.get(this) + ']';
    }

    @Override // nl.InterfaceC4450a
    public final boolean tryLock() {
        int i10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C4457h.f53301g;
            int i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = this.f53302a;
            if (i11 > i12) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 > i12) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i12));
            } else {
                if (i11 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    f53293h.set(this, null);
                    return true;
                }
            }
        }
    }
}
