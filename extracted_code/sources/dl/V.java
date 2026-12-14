package dl;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class V implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3026C f42969a;

    public V(AbstractC3026C abstractC3026C) {
        this.f42969a = abstractC3026C;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC3026C abstractC3026C = this.f42969a;
        Aj.l lVar = Aj.l.f841a;
        if (il.h.h(abstractC3026C, lVar)) {
            il.h.g(abstractC3026C, lVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f42969a.toString();
    }
}
