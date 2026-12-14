package v9;

import T0.j1;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import gl.InterfaceC3447i;
import gl.a0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ug.n0;

/* loaded from: classes3.dex */
public final class u extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f56774j;

    /* renamed from: k, reason: collision with root package name */
    public int f56775k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I9.i f56776l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(I9.i iVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f56774j = i10;
        this.f56776l = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f56774j) {
            case 0:
                return new u(this.f56776l, continuation, 0);
            default:
                return new u(this.f56776l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f56774j) {
            case 0:
                return new u(this.f56776l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new u(this.f56776l, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f56774j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f56775k;
                I9.i iVar = this.f56776l;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    PrimitiveSharedFlowRepository primitiveSharedFlowRepository = iVar.f7670B;
                    com.checkout.components.rememberme.model.a aVar = com.checkout.components.rememberme.model.a.INSTANCE;
                    this.f56775k = 1;
                    if (primitiveSharedFlowRepository.emit(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                iVar.f7675z.update((Function1) new n0(16));
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f56775k;
                I9.i iVar2 = this.f56776l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    O9.n nVar = iVar2.f7669A;
                    this.f56775k = 1;
                    O9.j jVar = new O9.j(2, new O9.j(1, new O9.j(0, a0.j(new O9.g(0, new O7.f(nVar.f11253c.getFlow(), 1))), nVar), nVar), nVar);
                    if (jVar == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                    obj = jVar;
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    ResultKt.a(obj);
                }
                j1 j1Var = new j1(19, iVar2);
                this.f56775k = 2;
                if (((InterfaceC3447i) obj).collect(j1Var, this) == coroutine_suspended2) {
                    return coroutine_suspended2;
                }
                return Unit.INSTANCE;
        }
    }
}
