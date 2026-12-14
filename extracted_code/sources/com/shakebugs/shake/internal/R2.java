package com.shakebugs.shake.internal;

import gl.InterfaceC3447i;
import kl.C4061e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class R2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40210j;

    /* renamed from: k, reason: collision with root package name */
    public int f40211k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ z2 f40212l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R2(z2 z2Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40210j = i10;
        this.f40212l = z2Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40210j) {
            case 0:
                return new R2(this.f40212l, continuation, 0);
            case 1:
                return new R2(this.f40212l, continuation, 1);
            case 2:
                return new R2(this.f40212l, continuation, 2);
            case 3:
                return new R2(this.f40212l, continuation, 3);
            default:
                return new R2(this.f40212l, continuation, 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40210j) {
        }
        return ((R2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h5 h5Var;
        InterfaceC3447i interfaceC3447i;
        j5 j5Var;
        InterfaceC3447i interfaceC3447i2;
        k5 k5Var;
        InterfaceC3447i interfaceC3447i3;
        u8 u8Var;
        u8 u8Var2;
        int i10 = this.f40210j;
        int i11 = 0;
        int i12 = 2;
        Continuation continuation = null;
        z2 z2Var = this.f40212l;
        int i13 = 1;
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f40211k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    h5Var = z2Var.f41473e;
                    if (h5Var != null && (interfaceC3447i = (InterfaceC3447i) AbstractC2797u1.a(h5Var, null, 1, null)) != null) {
                        Q2 q22 = new Q2(z2Var, i11);
                        this.f40211k = 1;
                        if (interfaceC3447i.collect(q22, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f40211k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    j5Var = z2Var.f41472d;
                    if (j5Var != null && (interfaceC3447i2 = (InterfaceC3447i) AbstractC2797u1.a(j5Var, null, 1, null)) != null) {
                        Q2 q23 = new Q2(z2Var, i13);
                        this.f40211k = 1;
                        if (interfaceC3447i2.collect(q23, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i16 = this.f40211k;
                if (i16 == 0) {
                    ResultKt.a(obj);
                    k5Var = z2Var.f41474f;
                    if (k5Var != null && (interfaceC3447i3 = (InterfaceC3447i) AbstractC2797u1.a(k5Var, null, 1, null)) != null) {
                        Q2 q24 = new Q2(z2Var, i12);
                        this.f40211k = 1;
                        if (interfaceC3447i3.collect(q24, this) == coroutine_suspended3) {
                            return coroutine_suspended3;
                        }
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i17 = this.f40211k;
                if (i17 == 0) {
                    ResultKt.a(obj);
                    u8Var = z2Var.f41475g;
                    if (u8Var != null) {
                        this.f40211k = 1;
                        if (v8.a(u8Var, null, this, 1, null) == coroutine_suspended4) {
                            return coroutine_suspended4;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                C4061e c4061e = dl.W.f42970a;
                el.c cVar = il.o.f47249a;
                S2 s22 = new S2(z2Var, continuation, i11);
                this.f40211k = 2;
                if (dl.J.C(cVar, s22, this) == coroutine_suspended4) {
                    return coroutine_suspended4;
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i18 = this.f40211k;
                if (i18 == 0) {
                    ResultKt.a(obj);
                    u8Var2 = z2Var.f41475g;
                    if (u8Var2 != null) {
                        this.f40211k = 1;
                        if (v8.a(u8Var2, null, this, 1, null) == coroutine_suspended5) {
                            return coroutine_suspended5;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        if (i18 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                C4061e c4061e2 = dl.W.f42970a;
                el.c cVar2 = il.o.f47249a;
                S2 s23 = new S2(z2Var, continuation, i13);
                this.f40211k = 2;
                if (dl.J.C(cVar2, s23, this) == coroutine_suspended5) {
                    return coroutine_suspended5;
                }
                return Unit.INSTANCE;
        }
    }
}
