package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class M0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4567j;

    /* renamed from: k, reason: collision with root package name */
    public int f4568k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Kj.n f4569l;
    public final /* synthetic */ C0344l0 m;
    public final /* synthetic */ M0.w n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M0(Kj.n nVar, C0344l0 c0344l0, M0.w wVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4567j = i10;
        this.f4569l = nVar;
        this.m = c0344l0;
        this.n = wVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4567j) {
            case 0:
                return new M0(this.f4569l, this.m, this.n, continuation, 0);
            default:
                return new M0(this.f4569l, this.m, this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4567j) {
        }
        return ((M0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4567j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f4568k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    C5364b c5364b = new C5364b(this.n.f10028c);
                    this.f4568k = 1;
                    if (this.f4569l.invoke(this.m, c5364b, this) == coroutine_suspended) {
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
                int i11 = this.f4568k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    C5364b c5364b2 = new C5364b(this.n.f10028c);
                    this.f4568k = 1;
                    if (this.f4569l.invoke(this.m, c5364b2, this) == coroutine_suspended2) {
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
