package Bj;

import Aj.k;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.A;

/* loaded from: classes4.dex */
public final class b extends Cj.c {

    /* renamed from: j, reason: collision with root package name */
    public int f2071j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f2072k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Continuation continuation, k kVar, Function1 function1) {
        super(kVar, continuation);
        this.f2072k = function1;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f2071j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2071j = 2;
            ResultKt.a(obj);
            return obj;
        }
        this.f2071j = 1;
        ResultKt.a(obj);
        Function1 function1 = this.f2072k;
        A.e(1, function1);
        return function1.invoke(this);
    }
}
