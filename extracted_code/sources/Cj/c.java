package Cj;

import Aj.k;
import dl.AbstractC3026C;
import dl.C3056n;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class c extends a {
    private final k _context;
    private transient Continuation<Object> intercepted;

    public c(k kVar, Continuation continuation) {
        super(continuation);
        this._context = kVar;
    }

    @Override // kotlin.coroutines.Continuation
    public k getContext() {
        k kVar = this._context;
        Intrinsics.checkNotNull(kVar);
        return kVar;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null) {
            return continuation;
        }
        Aj.g gVar = (Aj.g) getContext().get(Aj.f.f839a);
        Continuation<Object> gVar2 = gVar != null ? new il.g((AbstractC3026C) gVar, this) : this;
        this.intercepted = gVar2;
        return gVar2;
    }

    @Override // Cj.a
    public void releaseIntercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            Aj.i iVar = getContext().get(Aj.f.f839a);
            Intrinsics.checkNotNull(iVar);
            ((AbstractC3026C) ((Aj.g) iVar)).getClass();
            il.g gVar = (il.g) continuation;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = il.g.f47219h;
            while (atomicReferenceFieldUpdater.get(gVar) == il.h.f47225b) {
            }
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            C3056n c3056n = obj instanceof C3056n ? (C3056n) obj : null;
            if (c3056n != null) {
                c3056n.n();
            }
        }
        this.intercepted = b.f2761a;
    }

    public c(Continuation continuation) {
        this(continuation != null ? continuation.getContext() : null, continuation);
    }
}
