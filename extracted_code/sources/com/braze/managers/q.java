package com.braze.managers;

import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class q extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24745a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f24746b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f24746b = rVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f24746b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new q(this.f24746b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24745a;
        if (i10 == 0) {
            ResultKt.a(obj);
            this.f24745a = 1;
            if (J.l(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        r rVar = this.f24746b;
        rVar.getClass();
        rVar.a(new com.braze.models.outgoing.j());
        return Unit.INSTANCE;
    }
}
