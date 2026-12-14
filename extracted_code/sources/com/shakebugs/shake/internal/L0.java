package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.n7;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class L0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40138j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40139k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(C2749i0 c2749i0, Continuation continuation) {
        super(2, continuation);
        this.f40139k = c2749i0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new L0(this.f40139k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((L0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        n7 n7Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40138j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C2749i0 c2749i0 = this.f40139k;
            str = c2749i0.f40633a;
            str2 = c2749i0.f40649s;
            n7.a aVar = new n7.a(str, str2);
            n7Var = c2749i0.f40641i;
            if (n7Var != null) {
                this.f40138j = 1;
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
