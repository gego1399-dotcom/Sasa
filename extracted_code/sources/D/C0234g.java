package D;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: D.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0234g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2910j;

    /* renamed from: k, reason: collision with root package name */
    public int f2911k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ AbstractC0236i f2912l;
    public final /* synthetic */ G.l m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0234g(AbstractC0236i abstractC0236i, G.l lVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2910j = i10;
        this.f2912l = abstractC0236i;
        this.m = lVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2910j) {
            case 0:
                return new C0234g(this.f2912l, this.m, continuation, 0);
            case 1:
                return new C0234g(this.f2912l, this.m, continuation, 1);
            default:
                return new C0234g(this.f2912l, this.m, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f2910j) {
        }
        return ((C0234g) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f2910j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f2911k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    G.j jVar = this.f2912l.f2927q;
                    if (jVar != null) {
                        G.k kVar = new G.k(this.m);
                        this.f2911k = 1;
                        if (jVar.a(kVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
                int i11 = this.f2911k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    G.j jVar2 = this.f2912l.f2927q;
                    if (jVar2 != null) {
                        this.f2911k = 1;
                        if (jVar2.a(this.m, this) == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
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
                int i12 = this.f2911k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    G.j jVar3 = this.f2912l.f2927q;
                    if (jVar3 != null) {
                        G.m mVar = new G.m(this.m);
                        this.f2911k = 1;
                        if (jVar3.a(mVar, this) == coroutine_suspended3) {
                            return coroutine_suspended3;
                        }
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
}
