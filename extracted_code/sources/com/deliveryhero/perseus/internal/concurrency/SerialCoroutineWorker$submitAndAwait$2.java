package com.deliveryhero.perseus.internal.concurrency;

import Bj.h;
import Cj.e;
import Cj.i;
import dl.C3067t;
import dl.InterfaceC3065s;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$2", f = "SerialCoroutineWorker.kt", l = {48}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SerialCoroutineWorker$submitAndAwait$2 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC3065s $result;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SerialCoroutineWorker$submitAndAwait$2(Function1<? super Continuation<? super Unit>, ? extends Object> function1, InterfaceC3065s interfaceC3065s, Continuation<? super SerialCoroutineWorker$submitAndAwait$2> continuation) {
        super(1, continuation);
        this.$task = function1;
        this.$result = interfaceC3065s;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SerialCoroutineWorker$submitAndAwait$2(this.$task, this.$result, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$task;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            InterfaceC3065s interfaceC3065s = this.$result;
            Unit unit = Unit.INSTANCE;
            ((C3067t) interfaceC3065s).U(unit);
            return unit;
        } catch (Throwable th2) {
            ((C3067t) this.$result).h0(th2);
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((SerialCoroutineWorker$submitAndAwait$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
