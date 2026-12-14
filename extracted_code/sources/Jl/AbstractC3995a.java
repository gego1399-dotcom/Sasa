package jl;

import Bj.g;
import dl.AbstractC3030a;
import dl.Q;
import il.h;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: jl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3995a {
    public static final void a(Throwable th2, Continuation continuation) {
        if (th2 instanceof Q) {
            th2 = ((Q) th2).f42963a;
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
        throw th2;
    }

    public static final void b(Continuation continuation, AbstractC3030a abstractC3030a) {
        try {
            Continuation intercepted = g.intercepted(continuation);
            Result.Companion companion = Result.INSTANCE;
            h.f(Result.m66constructorimpl(Unit.INSTANCE), intercepted);
        } catch (Throwable th2) {
            a(th2, abstractC3030a);
            throw null;
        }
    }

    public static final void c(Function2 function2, AbstractC3030a abstractC3030a, AbstractC3030a abstractC3030a2) {
        try {
            Continuation intercepted = g.intercepted(g.createCoroutineUnintercepted(function2, abstractC3030a, abstractC3030a2));
            Result.Companion companion = Result.INSTANCE;
            h.f(Result.m66constructorimpl(Unit.INSTANCE), intercepted);
        } catch (Throwable th2) {
            a(th2, abstractC3030a2);
            throw null;
        }
    }
}
