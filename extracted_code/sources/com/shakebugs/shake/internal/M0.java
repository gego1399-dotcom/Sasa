package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.w8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class M0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40147j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f40148k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40149l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(String str, C2749i0 c2749i0, Continuation continuation) {
        super(2, continuation);
        this.f40148k = str;
        this.f40149l = c2749i0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new M0(this.f40148k, this.f40149l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((M0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w8 w8Var;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f40147j;
        if (i10 == 0) {
            ResultKt.a(obj);
            w8.a aVar = new w8.a(this.f40148k);
            w8Var = this.f40149l.f40642j;
            if (w8Var != null) {
                this.f40147j = 1;
                if (w8Var.a(aVar, (Continuation) this) == coroutine_suspended) {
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
