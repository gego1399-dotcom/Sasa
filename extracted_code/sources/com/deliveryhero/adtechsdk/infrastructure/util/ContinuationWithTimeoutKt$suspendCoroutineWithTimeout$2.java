package com.deliveryhero.adtechsdk.infrastructure.util;

import Bj.g;
import Bj.h;
import Cj.e;
import Cj.i;
import dl.C3056n;
import dl.G;
import dl.InterfaceC3054m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Ldl/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.infrastructure.util.ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2", f = "ContinuationWithTimeout.kt", l = {23}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2 extends i implements Function2 {
    final /* synthetic */ Function1<InterfaceC3054m, Unit> $block;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2(Function1<? super InterfaceC3054m, Unit> function1, Continuation<? super ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2> continuation) {
        super(2, continuation);
        this.$block = function1;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2(this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super T> continuation) {
        return ((ContinuationWithTimeoutKt$suspendCoroutineWithTimeout$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        Function1<InterfaceC3054m, Unit> function1 = this.$block;
        this.L$0 = function1;
        this.label = 1;
        C3056n c3056n = new C3056n(1, g.intercepted(this));
        c3056n.s();
        function1.invoke(c3056n);
        Object r5 = c3056n.r();
        h.getCOROUTINE_SUSPENDED();
        return r5 == coroutine_suspended ? coroutine_suspended : r5;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        Function1<InterfaceC3054m, Unit> function1 = this.$block;
        C3056n c3056n = new C3056n(1, g.intercepted(this));
        c3056n.s();
        function1.invoke(c3056n);
        Object r5 = c3056n.r();
        h.getCOROUTINE_SUSPENDED();
        return r5;
    }
}
