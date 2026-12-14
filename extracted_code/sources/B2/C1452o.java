package b2;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: b2.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1452o extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f22779j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f22780k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22781l;

    public /* synthetic */ C1452o(int i10, Continuation continuation) {
        super(i10, continuation);
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f22779j) {
            case 0:
                return new C1452o((C1432E) this.f22781l, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            default:
                ((Boolean) obj2).getClass();
                C1452o c1452o = new C1452o(3, (Continuation) obj3);
                c1452o.f22781l = (C1434G) obj;
                return c1452o.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f22779j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f22780k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C1432E c1432e = (C1432E) this.f22781l;
                    this.f22780k = 1;
                    if (C1432E.b(c1432e, this) == coroutine_suspended) {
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
                int i11 = this.f22780k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                C1434G c1434g = (C1434G) this.f22781l;
                this.f22780k = 1;
                c1434g.getClass();
                Object a2 = C1434G.a(c1434g, this);
                return a2 == coroutine_suspended2 ? coroutine_suspended2 : a2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452o(C1432E c1432e, Continuation continuation) {
        super(3, continuation);
        this.f22781l = c1432e;
    }
}
