package V7;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class q extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16870j;

    /* renamed from: k, reason: collision with root package name */
    public int f16871k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W7.x f16872l;
    public final /* synthetic */ p8.e m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(W7.x xVar, p8.e eVar, Continuation continuation, int i10) {
        super(1, continuation);
        this.f16870j = i10;
        this.f16872l = xVar;
        this.m = eVar;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        switch (this.f16870j) {
            case 0:
                return new q(this.f16872l, this.m, continuation, 0);
            default:
                return new q(this.f16872l, this.m, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f16870j) {
            case 0:
                return new q(this.f16872l, this.m, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new q(this.f16872l, this.m, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16870j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16871k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Function1 function1 = this.m.f53886e;
                this.f16871k = 1;
                Object b7 = this.f16872l.b(function1, this);
                return b7 == coroutine_suspended ? coroutine_suspended : b7;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16871k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Function1 function12 = this.m.f53887f;
                this.f16871k = 1;
                Object invoke = this.f16872l.f17742l.f45566a.getValue() == W7.l.f17695c ? function12.invoke(this) : Boolean.TRUE;
                return invoke == coroutine_suspended2 ? coroutine_suspended2 : invoke;
        }
    }
}
