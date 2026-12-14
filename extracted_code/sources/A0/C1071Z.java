package a0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: a0.Z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1071Z extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f19509j;

    /* renamed from: k, reason: collision with root package name */
    public int f19510k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Cj.i f19511l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1071Z(int i10, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.f19509j = i10;
        switch (i10) {
            case 1:
                this.f19511l = (Cj.i) function1;
                super(2, continuation);
                break;
            default:
                this.f19511l = (Cj.i) function1;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Cj.i, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19509j) {
            case 0:
                return new C1071Z(0, continuation, this.f19511l);
            default:
                return new C1071Z(1, continuation, this.f19511l);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f19509j) {
        }
        return ((C1071Z) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [Cj.i, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v1, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19509j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f19510k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f19510k = 1;
                    if (this.f19511l.invoke(this) == coroutine_suspended) {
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
                int i11 = this.f19510k;
                ResultKt.a(obj);
                if (i11 != 0) {
                    return obj;
                }
                com.google.android.recaptcha.internal.P p10 = com.google.android.recaptcha.internal.P.f31900f;
                this.f19510k = 1;
                Object l10 = p10.l(20, 100L, 1000L, 2.0d, this.f19511l, this);
                return l10 == coroutine_suspended2 ? coroutine_suspended2 : l10;
        }
    }
}
