package V7;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class H extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16799j;

    /* renamed from: k, reason: collision with root package name */
    public int f16800k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function1 f16801l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(int i10, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.f16799j = i10;
        this.f16801l = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f16799j) {
            case 0:
                return new H(0, continuation, this.f16801l);
            default:
                return new H(1, continuation, this.f16801l);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f16799j) {
            case 0:
                return new H(0, continuation, this.f16801l).invokeSuspend(Unit.INSTANCE);
            default:
                return ((H) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16799j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16800k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f16800k = 1;
                    if (this.f16801l.invoke(this) == coroutine_suspended) {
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
                int i11 = this.f16800k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f16800k = 1;
                Object invoke = this.f16801l.invoke(this);
                return invoke == coroutine_suspended2 ? coroutine_suspended2 : invoke;
        }
    }
}
