package com.deliveryhero.perseus.common;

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
@e(c = "com.deliveryhero.perseus.common.Coroutines$Companion$awaitPending$2", f = "Coroutines.kt", l = {}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class Coroutines$Companion$awaitPending$2 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC3065s $pendingDrained;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Coroutines$Companion$awaitPending$2(InterfaceC3065s interfaceC3065s, Continuation<? super Coroutines$Companion$awaitPending$2> continuation) {
        super(1, continuation);
        this.$pendingDrained = interfaceC3065s;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Coroutines$Companion$awaitPending$2(this.$pendingDrained, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        InterfaceC3065s interfaceC3065s = this.$pendingDrained;
        Unit unit = Unit.INSTANCE;
        ((C3067t) interfaceC3065s).U(unit);
        return unit;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((Coroutines$Companion$awaitPending$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
