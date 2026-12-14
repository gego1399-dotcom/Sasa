package h0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f45732j;

    /* renamed from: k, reason: collision with root package name */
    public int f45733k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45734l;
    public final /* synthetic */ Function2 m;
    public final /* synthetic */ InterfaceC3475b0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K0(Function2 function2, InterfaceC3475b0 interfaceC3475b0, Continuation continuation, int i10) {
        super(2, continuation);
        this.f45732j = i10;
        this.m = function2;
        this.n = interfaceC3475b0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f45732j) {
            case 0:
                K0 k02 = new K0(this.m, this.n, continuation, 0);
                k02.f45734l = obj;
                return k02;
            case 1:
                K0 k03 = new K0(this.m, this.n, continuation, 1);
                k03.f45734l = obj;
                return k03;
            default:
                K0 k04 = new K0(this.m, this.n, continuation, 2);
                k04.f45734l = obj;
                return k04;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f45732j) {
        }
        return ((K0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f45732j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f45733k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C3495l0 c3495l0 = new C3495l0(this.n, ((dl.G) this.f45734l).getCoroutineContext());
                    this.f45733k = 1;
                    if (this.m.invoke(c3495l0, this) == coroutine_suspended) {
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
                int i11 = this.f45733k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C3495l0 c3495l02 = new C3495l0(this.n, ((dl.G) this.f45734l).getCoroutineContext());
                    this.f45733k = 1;
                    if (this.m.invoke(c3495l02, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f45733k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    C3495l0 c3495l03 = new C3495l0(this.n, ((dl.G) this.f45734l).getCoroutineContext());
                    this.f45733k = 1;
                    if (this.m.invoke(c3495l03, this) == coroutine_suspended3) {
                        return coroutine_suspended3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
