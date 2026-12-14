package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.n7;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class A extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40032j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f40033k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f40034l;
    public final /* synthetic */ NotificationReceiver m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(String str, String str2, NotificationReceiver notificationReceiver, Continuation continuation) {
        super(2, continuation);
        this.f40033k = str;
        this.f40034l = str2;
        this.m = notificationReceiver;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new A(this.f40033k, this.f40034l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        n7 n7Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40032j;
        if (i10 == 0) {
            ResultKt.a(obj);
            n7.a aVar = new n7.a(this.f40033k, this.f40034l);
            n7Var = this.m.sendChatMessageUseCase;
            if (n7Var != null) {
                this.f40032j = 1;
                if (n7Var.a(aVar, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
