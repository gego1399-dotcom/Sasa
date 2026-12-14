package P;

import F.AbstractC0367z;
import F.C0358t;
import F.C0365x;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11669j;

    /* renamed from: k, reason: collision with root package name */
    public int f11670k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ M0.A f11671l;
    public final /* synthetic */ i0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(M0.A a2, i0 i0Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f11669j = i10;
        this.f11671l = a2;
        this.m = i0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f11669j) {
            case 0:
                return new K(this.f11671l, this.m, continuation, 0);
            case 1:
                return new K(this.f11671l, this.m, continuation, 1);
            default:
                return new K(this.f11671l, this.m, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f11669j) {
        }
        return ((K) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f11669j;
        Continuation continuation = null;
        i0 i0Var = this.m;
        M0.A a2 = this.f11671l;
        int i11 = 1;
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f11670k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    this.f11670k = 1;
                    Object k10 = dl.J.k(new Li.b(a2, i0Var, continuation, i11), this);
                    if (k10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        k10 = Unit.INSTANCE;
                    }
                    if (k10 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f11670k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    this.f11670k = 1;
                    Object p10 = K0.c.p(a2, new F.S(i0Var, continuation, 2), this);
                    if (p10 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        p10 = Unit.INSTANCE;
                    }
                    if (p10 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f11670k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    this.f11670k = 1;
                    C0656c0 c0656c0 = new C0656c0(i0Var, 0);
                    C0658d0 c0658d0 = new C0658d0(i0Var, 0);
                    C0658d0 c0658d02 = new C0658d0(i0Var, 1);
                    B.F f6 = new B.F(10, i0Var);
                    C0358t c0358t = new C0358t(0, c0656c0);
                    B9.e eVar = new B9.e(7, c0658d0);
                    E5.c cVar = new E5.c(5);
                    float f10 = AbstractC0367z.f4777a;
                    Object p11 = K0.c.p(a2, new C0365x(cVar, new kotlin.jvm.internal.v(), null, c0358t, f6, c0658d02, eVar, null), this);
                    if (p11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        p11 = Unit.INSTANCE;
                    }
                    if (p11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        p11 = Unit.INSTANCE;
                    }
                    if (p11 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        p11 = Unit.INSTANCE;
                    }
                    if (p11 == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
