package dl;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class S extends il.r {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f42965e = AtomicIntegerFieldUpdater.newUpdater(S.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // il.r, dl.w0
    public final void y(Object obj) {
        z(obj);
    }

    @Override // il.r, dl.w0
    public final void z(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f42965e;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                il.h.f(AbstractC3072y.a(obj), Bj.g.intercepted(this.f47251d));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
