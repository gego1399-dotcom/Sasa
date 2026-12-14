package D;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: D.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0233f extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2904j;

    /* renamed from: k, reason: collision with root package name */
    public int f2905k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G.l f2906l;
    public final /* synthetic */ G.j m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0233f(G.j jVar, G.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f2904j = 2;
        this.m = jVar;
        this.f2906l = lVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2904j) {
            case 0:
                return new C0233f(this.f2906l, this.m, continuation, 0);
            case 1:
                return new C0233f(this.f2906l, this.m, continuation, 1);
            default:
                return new C0233f(this.m, this.f2906l, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f2904j) {
        }
        return ((C0233f) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2904j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f2905k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    G.k kVar = new G.k(this.f2906l);
                    this.f2905k = 1;
                    if (this.m.a(kVar, this) == coroutine_suspended) {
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
                int i11 = this.f2905k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    G.m mVar = new G.m(this.f2906l);
                    this.f2905k = 1;
                    if (this.m.a(mVar, this) == coroutine_suspended2) {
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
                int i12 = this.f2905k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    this.f2905k = 1;
                    if (this.m.a(this.f2906l, this) == coroutine_suspended3) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0233f(G.l lVar, G.j jVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2904j = i10;
        this.f2906l = lVar;
        this.m = jVar;
    }
}
