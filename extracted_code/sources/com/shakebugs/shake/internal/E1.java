package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.ea;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class E1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40072j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ la f40073k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ea.a f40074l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E1(la laVar, ea.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f40073k = laVar;
        this.f40074l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new E1(this.f40073k, this.f40074l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((E1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        ea eaVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40072j;
        if (i10 == 0) {
            ResultKt.a(obj);
            eaVar = this.f40073k.f40821b;
            this.f40072j = 1;
            if (eaVar.a(this.f40074l, (Continuation) this) == coroutine_suspended) {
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
