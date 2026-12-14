package am;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class u extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f20158j;

    /* renamed from: k, reason: collision with root package name */
    public int f20159k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function2 f20160l;
    public final /* synthetic */ n m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Function2 function2, n nVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f20158j = i10;
        this.f20160l = function2;
        this.m = nVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f20158j) {
            case 0:
                return new u(this.f20160l, this.m, continuation, 0);
            default:
                return new u(this.f20160l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f20158j) {
        }
        return ((u) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f20158j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f20159k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f20159k = 1;
                Object invoke = this.f20160l.invoke(this.m, this);
                return invoke == coroutine_suspended ? coroutine_suspended : invoke;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f20159k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f20159k = 1;
                Object invoke2 = this.f20160l.invoke(this.m, this);
                return invoke2 == coroutine_suspended2 ? coroutine_suspended2 : invoke2;
        }
    }
}
