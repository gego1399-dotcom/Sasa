package fl;

import dl.AbstractC3030a;
import dl.C3063q0;
import dl.J;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v extends AbstractC3030a implements w, m {

    /* renamed from: d, reason: collision with root package name */
    public final i f44847d;

    public v(Aj.k kVar, i iVar, boolean z5, boolean z6) {
        super(kVar, z5, z6);
        this.f44847d = iVar;
    }

    @Override // dl.w0
    public final void C(CancellationException cancellationException) {
        this.f44847d.h(cancellationException, true);
        B(cancellationException);
    }

    @Override // dl.w0, dl.InterfaceC3061p0
    public final void b(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C3063q0(E(), null, this);
        }
        C(cancellationException);
    }

    @Override // dl.AbstractC3030a
    public final void h0(Throwable th2, boolean z5) {
        if (this.f44847d.h(th2, false) || z5) {
            return;
        }
        J.s(this.f42974c, th2);
    }

    @Override // dl.AbstractC3030a
    public final void i0(Object obj) {
        this.f44847d.g(null);
    }

    @Override // fl.y
    public final c iterator() {
        i iVar = this.f44847d;
        iVar.getClass();
        return new c(iVar);
    }

    public final void k0(Mg.m mVar) {
        i iVar = this.f44847d;
        iVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i.f44814l;
        while (!atomicReferenceFieldUpdater.compareAndSet(iVar, null, mVar)) {
            if (atomicReferenceFieldUpdater.get(iVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(iVar);
                    Od.w wVar = k.f44833q;
                    if (obj != wVar) {
                        if (obj == k.f44834r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    Od.w wVar2 = k.f44834r;
                    while (!atomicReferenceFieldUpdater.compareAndSet(iVar, wVar, wVar2)) {
                        if (atomicReferenceFieldUpdater.get(iVar) != wVar) {
                            break;
                        }
                    }
                    mVar.invoke(iVar.m());
                    return;
                }
            }
        }
    }

    @Override // fl.z
    public Object n(Object obj) {
        return this.f44847d.n(obj);
    }

    @Override // fl.y
    public final Rh.J q() {
        return this.f44847d.q();
    }

    @Override // fl.y
    public final Object r() {
        return this.f44847d.r();
    }

    @Override // fl.y
    public final Object s(Continuation continuation) {
        return this.f44847d.s(continuation);
    }

    @Override // fl.z
    public Object t(Object obj, Continuation continuation) {
        return this.f44847d.t(obj, continuation);
    }

    @Override // fl.y
    public final Object w(hl.q qVar) {
        i iVar = this.f44847d;
        iVar.getClass();
        Object E10 = i.E(iVar, qVar);
        Bj.h.getCOROUTINE_SUSPENDED();
        return E10;
    }
}
