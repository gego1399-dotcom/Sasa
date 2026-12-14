package gi;

import android.content.Context;
import b2.InterfaceC1445h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gi.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3392h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f45400j;

    /* renamed from: k, reason: collision with root package name */
    public int f45401k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3380C f45402l;
    public final /* synthetic */ List m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3392h(C3380C c3380c, List list, Continuation continuation, int i10) {
        super(2, continuation);
        this.f45400j = i10;
        this.f45402l = c3380c;
        this.m = list;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f45400j) {
            case 0:
                return new C3392h(this.f45402l, this.m, continuation, 0);
            case 1:
                return new C3392h(this.f45402l, this.m, continuation, 1);
            default:
                return new C3392h(this.f45402l, this.m, continuation, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f45400j) {
        }
        return ((C3392h) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f45400j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f45401k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                Context context = this.f45402l.f45373a;
                Continuation continuation = null;
                if (context == null) {
                    Intrinsics.k("context");
                    throw null;
                }
                InterfaceC1445h a2 = AbstractC3381D.a(context);
                Qg.g gVar = new Qg.g(this.m, continuation, 18);
                this.f45401k = 1;
                Object o3 = A2.k.o(a2, gVar, this);
                return o3 == coroutine_suspended ? coroutine_suspended : o3;
            case 1:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f45401k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f45401k = 1;
                Object e10 = C3380C.e(this.f45402l, this.m, this);
                return e10 == coroutine_suspended2 ? coroutine_suspended2 : e10;
            default:
                Object coroutine_suspended3 = Bj.h.getCOROUTINE_SUSPENDED();
                int i12 = this.f45401k;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                this.f45401k = 1;
                Object e11 = C3380C.e(this.f45402l, this.m, this);
                return e11 == coroutine_suspended3 ? coroutine_suspended3 : e11;
        }
    }
}
