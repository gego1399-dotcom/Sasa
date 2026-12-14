package dl;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class U {
    public static final void a(C3056n c3056n, Continuation continuation, boolean z5) {
        Object f6;
        Object obj = C3056n.f43014g.get(c3056n);
        Throwable e10 = c3056n.e(obj);
        if (e10 != null) {
            Result.Companion companion = Result.INSTANCE;
            f6 = ResultKt.createFailure(e10);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            f6 = c3056n.f(obj);
        }
        Object m66constructorimpl = Result.m66constructorimpl(f6);
        if (!z5) {
            continuation.resumeWith(m66constructorimpl);
            return;
        }
        Intrinsics.b(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        il.g gVar = (il.g) continuation;
        Cj.c cVar = gVar.f47221e;
        Object obj2 = gVar.f47223g;
        Aj.k context = cVar.getContext();
        Object l10 = il.h.l(context, obj2);
        P0 c2 = l10 != il.h.f47226c ? AbstractC3024A.c(cVar, context, l10) : null;
        try {
            cVar.resumeWith(m66constructorimpl);
            Unit unit = Unit.INSTANCE;
            if (c2 == null || c2.l0()) {
                il.h.e(context, l10);
            }
        } catch (Throwable th2) {
            if (c2 == null || c2.l0()) {
                il.h.e(context, l10);
            }
            throw th2;
        }
    }
}
