package com.braze.communication.dust;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class f extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f24337b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(2, continuation);
        this.f24337b = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f24337b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new f(this.f24337b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24336a;
        if (i10 == 0) {
            ResultKt.a(obj);
            i iVar = this.f24337b;
            this.f24336a = 1;
            String str = i.f24348b;
            if (iVar.a(this) == coroutine_suspended) {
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
