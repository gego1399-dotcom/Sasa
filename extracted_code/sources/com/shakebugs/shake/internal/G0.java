package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.o7;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class G0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40089j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40090k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(C2749i0 c2749i0, Continuation continuation) {
        super(2, continuation);
        this.f40090k = c2749i0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new G0(this.f40090k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((G0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String str;
        o7 o7Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40089j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C2749i0 c2749i0 = this.f40090k;
            str = c2749i0.f40633a;
            o7.a aVar = new o7.a(str);
            o7Var = c2749i0.f40643k;
            if (o7Var != null) {
                this.f40089j = 1;
                if (o7Var.a(aVar, (Continuation) this) == coroutine_suspended) {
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
