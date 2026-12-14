package com.braze.managers;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class e1 extends Cj.i implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public int f24646a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f24647b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Continuation continuation) {
        super(1, continuation);
        this.f24647b = h1Var;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new e1(this.f24647b, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new e1(this.f24647b, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24646a;
        if (i10 == 0) {
            ResultKt.a(obj);
            h1 h1Var = this.f24647b;
            this.f24646a = 1;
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
