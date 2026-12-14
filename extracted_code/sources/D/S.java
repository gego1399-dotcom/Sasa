package D;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class S extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2857j;

    /* renamed from: k, reason: collision with root package name */
    public int f2858k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f2859l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(T t9, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2857j = i10;
        this.f2859l = t9;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2857j) {
            case 0:
                return new S(this.f2859l, continuation, 0);
            default:
                return new S(this.f2859l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f2857j) {
        }
        return ((S) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2857j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f2858k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f2858k = 1;
                    if (T.K0(this.f2859l, this) == coroutine_suspended) {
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
                int i11 = this.f2858k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f2858k = 1;
                    if (T.L0(this.f2859l, this) == coroutine_suspended2) {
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
