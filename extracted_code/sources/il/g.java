package il;

import dl.AbstractC3026C;
import dl.AbstractC3043g0;
import dl.C3070w;
import dl.I0;
import dl.J;
import dl.T;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g extends T implements Cj.d, Continuation {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47219h = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC3026C f47220d;

    /* renamed from: e, reason: collision with root package name */
    public final Cj.c f47221e;

    /* renamed from: f, reason: collision with root package name */
    public Object f47222f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f47223g;

    public g(AbstractC3026C abstractC3026C, Cj.c cVar) {
        super(-1);
        this.f47220d = abstractC3026C;
        this.f47221e = cVar;
        this.f47222f = h.f47224a;
        this.f47223g = h.k(cVar.getContext());
    }

    @Override // dl.T
    public final Continuation d() {
        return this;
    }

    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        return this.f47221e;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f47221e.getContext();
    }

    @Override // dl.T
    public final Object h() {
        Object obj = this.f47222f;
        this.f47222f = h.f47224a;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        Object c3070w = m69exceptionOrNullimpl == null ? obj : new C3070w(m69exceptionOrNullimpl, false);
        Cj.c cVar = this.f47221e;
        Aj.k context = cVar.getContext();
        AbstractC3026C abstractC3026C = this.f47220d;
        if (h.h(abstractC3026C, context)) {
            this.f47222f = c3070w;
            this.f42968c = 0;
            h.g(abstractC3026C, cVar.getContext(), this);
            return;
        }
        AbstractC3043g0 a2 = I0.a();
        if (a2.f43000b >= 4294967296L) {
            this.f47222f = c3070w;
            this.f42968c = 0;
            a2.X(this);
            return;
        }
        a2.e0(true);
        try {
            Aj.k context2 = cVar.getContext();
            Object l10 = h.l(context2, this.f47223g);
            try {
                cVar.resumeWith(obj);
                Unit unit = Unit.INSTANCE;
                while (a2.i0()) {
                }
            } finally {
                h.e(context2, l10);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f47220d + ", " + J.A(this.f47221e) + ']';
    }
}
