package com.shakebugs.shake.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class C1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40052j;

    /* renamed from: k, reason: collision with root package name */
    public int f40053k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ la f40054l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1(la laVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40052j = i10;
        this.f40054l = laVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40052j) {
            case 0:
                return new C1(this.f40054l, continuation, 0);
            default:
                return new C1(this.f40054l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40052j) {
        }
        return ((C1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        x8 x8Var;
        ca caVar;
        switch (this.f40052j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f40053k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    x8Var = this.f40054l.f40823d;
                    this.f40053k = 1;
                    if (v8.a(x8Var, null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f40053k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    caVar = this.f40054l.f40824e;
                    this.f40053k = 1;
                    if (v8.a(caVar, null, this, 1, null) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
