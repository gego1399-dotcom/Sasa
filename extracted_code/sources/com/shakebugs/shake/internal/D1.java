package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.da;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class D1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40062j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ la f40063k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ da.a f40064l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(la laVar, da.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f40063k = laVar;
        this.f40064l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new D1(this.f40063k, this.f40064l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((D1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        da daVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40062j;
        if (i10 == 0) {
            ResultKt.a(obj);
            daVar = this.f40063k.f40822c;
            this.f40062j = 1;
            if (daVar.a(this.f40064l, (Continuation) this) == coroutine_suspended) {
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
