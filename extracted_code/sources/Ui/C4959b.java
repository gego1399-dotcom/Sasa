package ui;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: ui.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4959b extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55889j;

    /* renamed from: k, reason: collision with root package name */
    public int f55890k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Pi.f f55891l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Kj.n n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4959b(Kj.n nVar, Continuation continuation, int i10) {
        super(3, continuation);
        this.f55889j = i10;
        this.n = nVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pi.f fVar = (Pi.f) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.f55889j) {
            case 0:
                C4959b c4959b = new C4959b(this.n, continuation, 0);
                c4959b.f55891l = fVar;
                c4959b.m = obj2;
                return c4959b.invokeSuspend(Unit.INSTANCE);
            default:
                C4959b c4959b2 = new C4959b(this.n, continuation, 1);
                c4959b2.f55891l = fVar;
                c4959b2.m = obj2;
                return c4959b2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Pi.f fVar;
        Pi.f fVar2;
        switch (this.f55889j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f55890k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    fVar = this.f55891l;
                    Object obj2 = this.m;
                    if (!(obj2 instanceof Ii.e)) {
                        return Unit.INSTANCE;
                    }
                    Object obj3 = fVar.f12471a;
                    this.f55891l = fVar;
                    this.f55890k = 1;
                    obj = this.n.invoke(obj3, obj2, this);
                    if (obj == coroutine_suspended) {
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
                    fVar = this.f55891l;
                    ResultKt.a(obj);
                }
                Ii.e eVar = (Ii.e) obj;
                if (eVar == null) {
                    return Unit.INSTANCE;
                }
                this.f55891l = null;
                this.f55890k = 2;
                if (fVar.d(eVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f55890k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    fVar2 = this.f55891l;
                    Object obj4 = this.m;
                    Object obj5 = fVar2.f12471a;
                    this.f55891l = fVar2;
                    this.f55890k = 1;
                    obj = this.n.invoke(obj5, obj4, this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        return Unit.INSTANCE;
                    }
                    fVar2 = this.f55891l;
                    ResultKt.a(obj);
                }
                Ii.e eVar2 = (Ii.e) obj;
                if (eVar2 != null) {
                    this.f55891l = null;
                    this.f55890k = 2;
                    if (fVar2.d(eVar2, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
