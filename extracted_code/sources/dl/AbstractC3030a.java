package dl;

import jl.AbstractC3995a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3030a extends w0 implements Continuation, G {

    /* renamed from: c, reason: collision with root package name */
    public final Aj.k f42974c;

    public AbstractC3030a(Aj.k kVar, boolean z5, boolean z6) {
        super(z6);
        if (z5) {
            Q((InterfaceC3061p0) kVar.get(C3059o0.f43021a));
        }
        this.f42974c = kVar.plus(this);
    }

    @Override // dl.w0
    public final String E() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // dl.w0
    public final void P(C3071x c3071x) {
        J.s(this.f42974c, c3071x);
    }

    @Override // dl.w0
    public final void a0(Object obj) {
        if (!(obj instanceof C3070w)) {
            i0(obj);
        } else {
            C3070w c3070w = (C3070w) obj;
            h0(c3070w.f43043a, C3070w.f43042b.get(c3070w) == 1);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f42974c;
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f42974c;
    }

    public void h0(Throwable th2, boolean z5) {
    }

    public void i0(Object obj) {
    }

    public final void j0(H h6, AbstractC3030a abstractC3030a, Function2 function2) {
        Object invoke;
        int ordinal = h6.ordinal();
        if (ordinal == 0) {
            AbstractC3995a.c(function2, abstractC3030a, this);
            return;
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                Intrinsics.d(function2, "<this>");
                Bj.g.intercepted(Bj.g.createCoroutineUnintercepted(function2, abstractC3030a, this)).resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                return;
            }
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            try {
                Aj.k kVar = this.f42974c;
                Object l10 = il.h.l(kVar, null);
                try {
                    if (function2 instanceof Cj.a) {
                        kotlin.jvm.internal.A.e(2, function2);
                        invoke = function2.invoke(abstractC3030a, this);
                    } else {
                        invoke = Bj.g.wrapWithContinuationImpl(function2, abstractC3030a, this);
                    }
                    il.h.e(kVar, l10);
                    if (invoke != Bj.h.getCOROUTINE_SUSPENDED()) {
                        resumeWith(Result.m66constructorimpl(invoke));
                    }
                } catch (Throwable th2) {
                    il.h.e(kVar, l10);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof Q) {
                    th = ((Q) th).f42963a;
                }
                Result.Companion companion = Result.INSTANCE;
                resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th)));
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl != null) {
            obj = new C3070w(m69exceptionOrNullimpl, false);
        }
        Object V10 = V(obj);
        if (V10 == J.f42942e) {
            return;
        }
        z(V10);
    }
}
