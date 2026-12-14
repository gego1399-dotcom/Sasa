package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.u7;
import com.shakebugs.shake.internal.x8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class C2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40055j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u7.a f40056k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u7 f40057l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(u7.a aVar, u7 u7Var, Continuation continuation) {
        super(2, continuation);
        this.f40056k = aVar;
        this.f40057l = u7Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2(this.f40056k, this.f40057l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C2786r2 c2786r2;
        C2786r2 c2786r22;
        x8 x8Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40055j;
        if (i10 == 0) {
            ResultKt.a(obj);
            u7.a aVar = this.f40056k;
            String a2 = aVar != null ? aVar.a() : null;
            u7 u7Var = this.f40057l;
            c2786r2 = u7Var.f41247b;
            if (Intrinsics.areEqual(a2, c2786r2.b())) {
                d4.a("Firebase token already exists. Skip update.");
                return Unit.INSTANCE;
            }
            c2786r22 = u7Var.f41247b;
            c2786r22.a(aVar != null ? aVar.a() : null);
            x8.a aVar2 = new x8.a(true);
            x8Var = u7Var.f41248c;
            this.f40055j = 1;
            if (x8Var.a(aVar2, (Continuation) this) == coroutine_suspended) {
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
