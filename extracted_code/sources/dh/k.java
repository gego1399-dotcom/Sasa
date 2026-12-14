package dh;

import Ke.p;
import Mg.r;
import dl.G;
import dl.J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class k extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f42644j;

    /* renamed from: k, reason: collision with root package name */
    public int f42645k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f42646l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(f fVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f42644j = i10;
        this.f42646l = fVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f42644j) {
            case 0:
                return new k(this.f42646l, continuation, 0);
            case 1:
                return new k(this.f42646l, continuation, 1);
            case 2:
                return new k(this.f42646l, continuation, 2);
            default:
                return new k(this.f42646l, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f42644j) {
        }
        return ((k) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f42644j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f42645k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f42645k = 1;
                Object C9 = J.C(this.f42646l.f42629b, new Ke.c(2, null, 2), this);
                return C9 == coroutine_suspended ? coroutine_suspended : C9;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f42645k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f42645k = 1;
                f fVar = this.f42646l;
                Object C10 = J.C(fVar.f42629b, new G4.b(fVar, (Continuation) null, 10), this);
                return C10 == coroutine_suspended2 ? coroutine_suspended2 : C10;
            case 2:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f42645k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f42645k = 1;
                f fVar2 = this.f42646l;
                Object C11 = J.C(fVar2.f42629b, new p(fVar2, null, 2), this);
                return C11 == coroutine_suspended3 ? coroutine_suspended3 : C11;
            default:
                Object coroutine_suspended4 = Bj.h.getCOROUTINE_SUSPENDED();
                int i13 = this.f42645k;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f42645k = 1;
                f fVar3 = this.f42646l;
                Object C12 = J.C(fVar3.f42629b, new r(fVar3, null, 3), this);
                return C12 == coroutine_suspended4 ? coroutine_suspended4 : C12;
        }
    }
}
