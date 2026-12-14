package gi;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class z extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f45458j;

    /* renamed from: k, reason: collision with root package name */
    public int f45459k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3380C f45460l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(C3380C c3380c, String str, String str2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f45458j = i10;
        this.f45460l = c3380c;
        this.m = str;
        this.n = str2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f45458j) {
            case 0:
                return new z(this.f45460l, this.m, this.n, continuation, 0);
            default:
                return new z(this.f45460l, this.m, this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f45458j) {
        }
        return ((z) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f45458j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f45459k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    this.f45459k = 1;
                    if (C3380C.c(this.f45460l, this.m, this.n, this) == coroutine_suspended) {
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
                int i11 = this.f45459k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    this.f45459k = 1;
                    if (C3380C.c(this.f45460l, this.m, this.n, this) == coroutine_suspended2) {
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
