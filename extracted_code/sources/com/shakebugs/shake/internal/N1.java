package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.o8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class N1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40160j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ o8 f40161k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o8.a f40162l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1(o8 o8Var, o8.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f40161k = o8Var;
        this.f40162l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new N1(this.f40161k, this.f40162l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((N1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40160j;
        if (i10 == 0) {
            ResultKt.a(obj);
            this.f40160j = 1;
            if (this.f40161k.a(this.f40162l, (Continuation) this) == coroutine_suspended) {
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
