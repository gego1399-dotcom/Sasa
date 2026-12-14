package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.f6;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class B1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40046j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ la f40047k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f6.a f40048l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(la laVar, f6.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f40047k = laVar;
        this.f40048l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new B1(this.f40047k, this.f40048l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((B1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        f6 f6Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40046j;
        if (i10 == 0) {
            ResultKt.a(obj);
            f6Var = this.f40047k.f40820a;
            this.f40046j = 1;
            if (f6Var.a(this.f40048l, (Continuation) this) == coroutine_suspended) {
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
