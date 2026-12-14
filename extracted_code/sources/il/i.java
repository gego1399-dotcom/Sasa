package il;

import dl.AbstractC3026C;
import dl.C3056n;
import dl.L;
import dl.O;
import dl.Y;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class i extends AbstractC3026C implements O {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f47230g = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers$volatile");

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f47231b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC3026C f47232c;

    /* renamed from: d, reason: collision with root package name */
    public final int f47233d;

    /* renamed from: e, reason: collision with root package name */
    public final l f47234e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f47235f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public i(AbstractC3026C abstractC3026C, int i10) {
        O o3 = abstractC3026C instanceof O ? (O) abstractC3026C : null;
        this.f47231b = o3 == null ? L.f42954a : o3;
        this.f47232c = abstractC3026C;
        this.f47233d = i10;
        this.f47234e = new l();
        this.f47235f = new Object();
    }

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        h.a(i10);
        return i10 >= this.f47233d ? this : super.R(i10);
    }

    public final Runnable T() {
        while (true) {
            Runnable runnable = (Runnable) this.f47234e.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f47235f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f47230g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f47234e.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean X() {
        synchronized (this.f47235f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f47230g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f47233d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // dl.O
    public final Y a(long j10, Runnable runnable, Aj.k kVar) {
        return this.f47231b.a(j10, runnable, kVar);
    }

    @Override // dl.O
    public final void j(long j10, C3056n c3056n) {
        this.f47231b.j(j10, c3056n);
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        Runnable T7;
        this.f47234e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f47230g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f47233d || !X() || (T7 = T()) == null) {
            return;
        }
        try {
            h.g(this.f47232c, this, new Eb.h(6, this, T7, false));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // dl.AbstractC3026C
    public final void q(Aj.k kVar, Runnable runnable) {
        Runnable T7;
        this.f47234e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f47230g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f47233d || !X() || (T7 = T()) == null) {
            return;
        }
        try {
            this.f47232c.q(this, new Eb.h(6, this, T7, false));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f47232c);
        sb2.append(".limitedParallelism(");
        return j0.f.j(sb2, this.f47233d, ')');
    }
}
