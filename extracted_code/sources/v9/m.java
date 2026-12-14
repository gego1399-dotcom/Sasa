package v9;

import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import gl.C3434V;
import gl.j0;
import gl.l0;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class m extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f56748j;

    /* renamed from: k, reason: collision with root package name */
    public int f56749k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ R9.q f56750l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(R9.q qVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f56748j = i10;
        this.f56750l = qVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f56748j) {
            case 0:
                return new m(this.f56750l, continuation, 0);
            case 1:
                return new m(this.f56750l, continuation, 1);
            case 2:
                return new m(this.f56750l, continuation, 2);
            case 3:
                return new m(this.f56750l, continuation, 3);
            case 4:
                return new m(this.f56750l, continuation, 4);
            default:
                return new m(this.f56750l, continuation, 5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f56748j) {
            case 0:
                return new m(this.f56750l, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new m(this.f56750l, continuation, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new m(this.f56750l, continuation, 2).invokeSuspend(Unit.INSTANCE);
            case 3:
                return new m(this.f56750l, continuation, 3).invokeSuspend(Unit.INSTANCE);
            case 4:
                return new m(this.f56750l, continuation, 4).invokeSuspend(Unit.INSTANCE);
            default:
                return new m(this.f56750l, continuation, 5).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f56748j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f56749k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    R9.q qVar = this.f56750l;
                    j0 j0Var = qVar.f13913Q;
                    k kVar = new k(qVar, 0);
                    this.f56749k = 1;
                    Object collect = j0Var.collect(new N7.b(new N7.b(new R9.o(new N7.b(kVar, 5), qVar, 0), 4), 6), this);
                    if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect = Unit.INSTANCE;
                    }
                    if (collect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f56749k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    R9.q qVar2 = this.f56750l;
                    j0 flow = qVar2.f13897A.getFlow();
                    k kVar2 = new k(qVar2, 1);
                    this.f56749k = 1;
                    Object collect2 = flow.collect(new R9.o(kVar2, qVar2, 1), this);
                    if (collect2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                        collect2 = Unit.INSTANCE;
                    }
                    if (collect2 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f56749k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    R9.q qVar3 = this.f56750l;
                    O9.e eVar = qVar3.f13900D;
                    eVar.f11225a.update((PrimitiveStateFlowRepository) null);
                    eVar.f11226b.update((PrimitiveStateFlowRepository) null);
                    eVar.f11227c.f53890c.clear();
                    PrimitiveSharedFlowRepository primitiveSharedFlowRepository = qVar3.f13910N;
                    com.checkout.components.rememberme.model.a aVar = com.checkout.components.rememberme.model.a.INSTANCE;
                    this.f56749k = 1;
                    if (primitiveSharedFlowRepository.emit(aVar, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f56749k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    R9.b bVar = this.f56750l.f13909M;
                    this.f56749k = 1;
                    if (bVar.c(this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f56749k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    R9.q qVar4 = this.f56750l;
                    l0 l0Var = ((N9.b) qVar4.f13908L).f10595a;
                    k kVar3 = new k(qVar4, 2);
                    this.f56749k = 1;
                    if (l0Var.collect(kVar3, this) == coroutine_suspended5) {
                        return coroutine_suspended5;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
            default:
                Object coroutine_suspended6 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f56749k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    R9.q qVar5 = this.f56750l;
                    C3434V c3434v = qVar5.f13914R;
                    k kVar4 = new k(qVar5, 3);
                    this.f56749k = 1;
                    if (c3434v.f45566a.collect(kVar4, this) == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                throw new KotlinNothingValueException();
        }
    }
}
