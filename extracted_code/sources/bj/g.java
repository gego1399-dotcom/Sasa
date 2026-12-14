package Bj;

import Aj.k;
import Aj.l;
import Kj.n;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class g {
    public static final Cj.a a(Continuation continuation) {
        k context = continuation.getContext();
        return context == l.f841a ? new e(continuation) : new f(context, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Continuation<Unit> createCoroutineUnintercepted(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics.d(function1, "<this>");
        Intrinsics.d(completion, "completion");
        if (function1 instanceof Cj.a) {
            return ((Cj.a) function1).create(completion);
        }
        k context = completion.getContext();
        return context == l.f841a ? new a(function1, completion) : new b(completion, context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Continuation<T> intercepted(Continuation<? super T> continuation) {
        Continuation<T> continuation2;
        Intrinsics.d(continuation, "<this>");
        Cj.c cVar = continuation instanceof Cj.c ? (Cj.c) continuation : null;
        return (cVar == null || (continuation2 = (Continuation<T>) cVar.intercepted()) == null) ? continuation : continuation2;
    }

    public static final <T> Object wrapWithContinuationImpl(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> completion) {
        Intrinsics.d(function1, "<this>");
        Intrinsics.d(completion, "completion");
        Cj.a a2 = a(completion);
        A.e(1, function1);
        return function1.invoke(a2);
    }

    public static <R, T> Object wrapWithContinuationImpl(Function2 function2, R r5, Continuation<? super T> completion) {
        Intrinsics.d(function2, "<this>");
        Intrinsics.d(completion, "completion");
        Cj.a a2 = a(completion);
        A.e(2, function2);
        return function2.invoke(r5, a2);
    }

    public static <R, P, T> Object wrapWithContinuationImpl(n nVar, R r5, P p10, Continuation<? super T> completion) {
        Intrinsics.d(nVar, "<this>");
        Intrinsics.d(completion, "completion");
        Cj.a a2 = a(completion);
        A.e(3, nVar);
        return nVar.invoke(r5, p10, a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> Continuation<Unit> createCoroutineUnintercepted(Function2 function2, R r5, Continuation<? super T> completion) {
        Intrinsics.d(function2, "<this>");
        Intrinsics.d(completion, "completion");
        if (function2 instanceof Cj.a) {
            return ((Cj.a) function2).create(r5, completion);
        }
        k context = completion.getContext();
        if (context == l.f841a) {
            return new c(function2, r5, completion);
        }
        return new d(completion, context, function2, r5);
    }
}
