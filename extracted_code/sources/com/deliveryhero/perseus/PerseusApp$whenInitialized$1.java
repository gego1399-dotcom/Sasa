package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@Cj.e(c = "com.deliveryhero.perseus.PerseusApp$whenInitialized$1", f = "PerseusApp.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusApp$whenInitialized$1 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $procedure;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusApp$whenInitialized$1(Function0<Unit> function0, Continuation<? super PerseusApp$whenInitialized$1> continuation) {
        super(1, continuation);
        this.$procedure = function0;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PerseusApp$whenInitialized$1(this.$procedure, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        this.$procedure.invoke();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PerseusApp$whenInitialized$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
