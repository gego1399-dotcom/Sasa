package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.C2769n0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class F0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40081j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40082k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(C2749i0 c2749i0, Continuation continuation) {
        super(2, continuation);
        this.f40082k = c2749i0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new F0(this.f40082k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((F0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        String str;
        C2769n0 c2769n0;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40081j;
        if (i10 == 0) {
            ResultKt.a(obj);
            C2749i0 c2749i0 = this.f40082k;
            str = c2749i0.f40633a;
            C2769n0.a aVar = new C2769n0.a(str);
            c2769n0 = c2749i0.f40640h;
            if (c2769n0 != null) {
                this.f40081j = 1;
                if (c2769n0.a(aVar, (Continuation) this) == coroutine_suspended) {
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
