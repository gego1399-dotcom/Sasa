package dl;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3066s0 extends il.k implements Y, InterfaceC3053l0 {

    /* renamed from: d, reason: collision with root package name */
    public w0 f43027d;

    @Override // dl.InterfaceC3053l0
    public final z0 b() {
        return null;
    }

    @Override // dl.Y
    public final void dispose() {
        w0 h6 = h();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w0.f43044a;
            Object obj = atomicReferenceFieldUpdater.get(h6);
            if (obj instanceof AbstractC3066s0) {
                if (obj != this) {
                    return;
                }
                C3031a0 c3031a0 = J.f42947j;
                while (!atomicReferenceFieldUpdater.compareAndSet(h6, obj, c3031a0)) {
                    if (atomicReferenceFieldUpdater.get(h6) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC3053l0) || ((InterfaceC3053l0) obj).b() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = il.k.f47237a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof il.p) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                Intrinsics.b(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                il.k kVar = (il.k) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = il.k.f47239c;
                il.p pVar = (il.p) atomicReferenceFieldUpdater3.get(kVar);
                if (pVar == null) {
                    pVar = new il.p(kVar);
                    atomicReferenceFieldUpdater3.set(kVar, pVar);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                kVar.d();
                return;
            }
        }
    }

    public InterfaceC3061p0 getParent() {
        return h();
    }

    public final w0 h() {
        w0 w0Var = this.f43027d;
        if (w0Var != null) {
            return w0Var;
        }
        Intrinsics.k("job");
        throw null;
    }

    @Override // dl.InterfaceC3053l0
    public final boolean i() {
        return true;
    }

    public abstract boolean j();

    public abstract void k(Throwable th2);

    @Override // il.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + J.p(this) + "[job@" + J.p(h()) + ']';
    }
}
