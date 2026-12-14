package com.braze.managers;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b1 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f24628b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(h1 h1Var, Continuation continuation) {
        super(2, continuation);
        this.f24628b = h1Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f24628b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new b1(this.f24628b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24627a;
        if (i10 == 0) {
            ResultKt.a(obj);
            h1 h1Var = this.f24628b;
            this.f24627a = 1;
            if (h1Var.a() == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
