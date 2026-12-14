package V7;

import com.checkout.components.interfaces.model.TokenizationResult;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16808j;

    /* renamed from: k, reason: collision with root package name */
    public int f16809k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16810l;
    public final /* synthetic */ Function2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(Function2 function2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f16808j = i10;
        this.m = function2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f16808j) {
            case 0:
                K k10 = new K(this.m, continuation, 0);
                k10.f16810l = obj;
                return k10;
            case 1:
                K k11 = new K(this.m, continuation, 1);
                k11.f16810l = obj;
                return k11;
            default:
                K k12 = new K(this.m, continuation, 2);
                k12.f16810l = obj;
                return k12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f16808j) {
            case 0:
                K k10 = new K(this.m, (Continuation) obj2, 0);
                k10.f16810l = (TokenizationResult) obj;
                return k10.invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((K) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                K k11 = new K(this.m, (Continuation) obj2, 2);
                k11.f16810l = (TokenizationResult) obj;
                return k11.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16808j) {
            case 0:
                TokenizationResult tokenizationResult = (TokenizationResult) this.f16810l;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16809k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f16810l = null;
                this.f16809k = 1;
                Object invoke = this.m.invoke(tokenizationResult, this);
                return invoke == coroutine_suspended ? coroutine_suspended : invoke;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16809k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    dl.G g8 = (dl.G) this.f16810l;
                    this.f16809k = 1;
                    if (this.m.invoke(g8, this) == coroutine_suspended2) {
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
                TokenizationResult tokenizationResult2 = (TokenizationResult) this.f16810l;
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f16809k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f16810l = null;
                this.f16809k = 1;
                Object invoke2 = this.m.invoke(tokenizationResult2, this);
                return invoke2 == coroutine_suspended3 ? coroutine_suspended3 : invoke2;
        }
    }
}
