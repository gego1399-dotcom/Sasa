package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4554j;

    /* renamed from: k, reason: collision with root package name */
    public int f4555k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0344l0 f4556l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K0(C0344l0 c0344l0, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4554j = i10;
        this.f4556l = c0344l0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4554j) {
            case 0:
                return new K0(this.f4556l, continuation, 0);
            default:
                return new K0(this.f4556l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4554j) {
        }
        return ((K0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4554j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f4555k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f4555k = 1;
                    if (this.f4556l.c(this) == coroutine_suspended) {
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
                int i11 = this.f4555k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f4555k = 1;
                    if (this.f4556l.c(this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
