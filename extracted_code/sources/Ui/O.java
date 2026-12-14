package ui;

import V7.C1001f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import pi.C4595f;
import yi.C5349a;

/* loaded from: classes4.dex */
public final class O extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55876j;

    /* renamed from: k, reason: collision with root package name */
    public int f55877k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Pi.f f55878l;
    public final /* synthetic */ Kj.n m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(Kj.n nVar, Continuation continuation, int i10) {
        super(3, continuation);
        this.f55876j = i10;
        this.m = nVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Pi.f fVar = (Pi.f) obj;
        switch (this.f55876j) {
            case 0:
                O o3 = new O(this.m, (Continuation) obj3, 0);
                o3.f55878l = fVar;
                return o3.invokeSuspend(Unit.INSTANCE);
            case 1:
                O o10 = new O(this.m, (Continuation) obj3, 1);
                o10.f55878l = fVar;
                return o10.invokeSuspend(Unit.INSTANCE);
            case 2:
                O o11 = new O(this.m, (Continuation) obj3, 2);
                o11.f55878l = fVar;
                return o11.invokeSuspend(Unit.INSTANCE);
            case 3:
                O o12 = new O(this.m, (Continuation) obj3, 3);
                o12.f55878l = fVar;
                return o12.invokeSuspend(Unit.INSTANCE);
            case 4:
                O o13 = new O(this.m, (Continuation) obj3, 4);
                o13.f55878l = fVar;
                return o13.invokeSuspend(Unit.INSTANCE);
            case 5:
                O o14 = new O(this.m, (Continuation) obj3, 5);
                o14.f55878l = fVar;
                return o14.invokeSuspend(Unit.INSTANCE);
            case 6:
                O o15 = new O(this.m, (Continuation) obj3, 6);
                o15.f55878l = fVar;
                return o15.invokeSuspend(Unit.INSTANCE);
            default:
                O o16 = new O(this.m, (Continuation) obj3, 7);
                o16.f55878l = fVar;
                return o16.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [Pi.f] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [Pi.f] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f55876j;
        Kj.n nVar = this.m;
        ?? r42 = "call to 'resume' before 'invoke' with coroutine";
        switch (i10) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f55877k;
                try {
                } catch (Throwable th2) {
                    Bi.b c2 = ((C4595f) r42.f12471a).c();
                    this.f55878l = null;
                    this.f55877k = 2;
                    obj = nVar.invoke(c2, th2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (i11 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar = this.f55878l;
                    this.f55878l = fVar;
                    this.f55877k = 1;
                    Object c4 = fVar.c(this);
                    r42 = fVar;
                    if (c4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        Throwable th3 = (Throwable) obj;
                        if (th3 != null) {
                            throw th3;
                        }
                        return Unit.INSTANCE;
                    }
                    Pi.f fVar2 = this.f55878l;
                    ResultKt.a(obj);
                    r42 = fVar2;
                }
                return Unit.INSTANCE;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f55877k;
                try {
                } catch (Throwable th4) {
                    Bi.c cVar = (Bi.c) r42.f12471a;
                    Am.b bVar = r.f55932a;
                    C4974q c4974q = new C4974q(cVar);
                    this.f55878l = null;
                    this.f55877k = 2;
                    obj = nVar.invoke(c4974q, th4, this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                }
                if (i12 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar3 = this.f55878l;
                    this.f55878l = fVar3;
                    this.f55877k = 1;
                    Object c10 = fVar3.c(this);
                    r42 = fVar3;
                    if (c10 == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                        Throwable th5 = (Throwable) obj;
                        if (th5 != null) {
                            throw th5;
                        }
                        return Unit.INSTANCE;
                    }
                    Pi.f fVar4 = this.f55878l;
                    ResultKt.a(obj);
                    r42 = fVar4;
                }
                return Unit.INSTANCE;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f55877k;
                if (i13 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar5 = this.f55878l;
                    Object obj2 = fVar5.f12471a;
                    C1001f c1001f = new C1001f(1, fVar5, Pi.f.class, "proceed", "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8, 2);
                    this.f55877k = 1;
                    if (nVar.invoke(obj2, c1001f, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i14 = this.f55877k;
                if (i14 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar6 = this.f55878l;
                    xi.C c11 = new xi.C(fVar6);
                    Object obj3 = fVar6.f12471a;
                    this.f55877k = 1;
                    if (nVar.invoke(c11, obj3, this) == coroutine_suspended4) {
                        return coroutine_suspended4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object coroutine_suspended5 = Bj.h.getCOROUTINE_SUSPENDED();
                int i15 = this.f55877k;
                if (i15 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar7 = this.f55878l;
                    xi.E e10 = new xi.E(fVar7);
                    Object b7 = fVar7.b();
                    this.f55877k = 1;
                    if (nVar.invoke(e10, b7, this) == coroutine_suspended5) {
                        return coroutine_suspended5;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 5:
                Object coroutine_suspended6 = Bj.h.getCOROUTINE_SUSPENDED();
                int i16 = this.f55877k;
                if (i16 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar8 = this.f55878l;
                    xi.F f6 = new xi.F(fVar8);
                    Object b8 = fVar8.b();
                    this.f55877k = 1;
                    if (nVar.invoke(f6, b8, this) == coroutine_suspended6) {
                        return coroutine_suspended6;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            case 6:
                Object coroutine_suspended7 = Bj.h.getCOROUTINE_SUSPENDED();
                int i17 = this.f55877k;
                if (i17 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar9 = this.f55878l;
                    xi.G g8 = new xi.G(fVar9);
                    Object obj4 = fVar9.f12471a;
                    this.f55877k = 1;
                    if (nVar.invoke(g8, obj4, this) == coroutine_suspended7) {
                        return coroutine_suspended7;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended8 = Bj.h.getCOROUTINE_SUSPENDED();
                int i18 = this.f55877k;
                if (i18 == 0) {
                    ResultKt.a(obj);
                    Pi.f fVar10 = this.f55878l;
                    C5349a c5349a = new C5349a(fVar10);
                    Object b10 = fVar10.b();
                    this.f55877k = 1;
                    if (nVar.invoke(c5349a, b10, this) == coroutine_suspended8) {
                        return coroutine_suspended8;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
