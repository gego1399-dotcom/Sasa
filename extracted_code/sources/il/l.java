package il;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47240a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new n(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47240a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            int a2 = nVar.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                n c2 = nVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c2) && atomicReferenceFieldUpdater.get(this) == nVar) {
                }
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final int b() {
        n nVar = (n) f47240a.get(this);
        nVar.getClass();
        long j10 = n.f47243f.get(nVar);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    public final Object c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47240a;
            n nVar = (n) atomicReferenceFieldUpdater.get(this);
            Object d7 = nVar.d();
            if (d7 != n.f47244g) {
                return d7;
            }
            n c2 = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, nVar, c2) && atomicReferenceFieldUpdater.get(this) == nVar) {
            }
        }
    }
}
