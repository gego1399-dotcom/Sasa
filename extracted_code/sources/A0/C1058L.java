package a0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: a0.L, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1058L extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19453j;

    /* renamed from: k, reason: collision with root package name */
    public int f19454k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1067V f19455l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1058L(C1067V c1067v, Continuation continuation, int i10) {
        super(1, continuation);
        this.f19453j = i10;
        this.f19455l = c1067v;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f19453j) {
            case 0:
                return new C1058L(this.f19455l, continuation, 0);
            default:
                return new C1058L(this.f19455l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f19453j) {
        }
        return ((C1058L) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19453j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f19454k;
                C1067V c1067v = this.f19455l;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f19454k = 1;
                    if (c1067v.t(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                this.f19454k = 2;
                if (C1067V.b(c1067v, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f19454k;
                C1067V c1067v2 = this.f19455l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f19454k = 1;
                    if (c1067v2.t(this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        c1067v2.f19480A = true;
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                this.f19454k = 2;
                if (C1067V.b(c1067v2, this) == coroutine_suspended2) {
                    return coroutine_suspended2;
                }
                c1067v2.f19480A = true;
                return Unit.INSTANCE;
        }
    }
}
