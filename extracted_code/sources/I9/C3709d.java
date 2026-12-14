package i9;

import Bj.h;
import Cj.i;
import L.E;
import R8.f;
import R8.m;
import R8.n;
import R8.o;
import androidx.lifecycle.g0;
import dl.AbstractC3026C;
import dl.E0;
import dl.G;
import dl.J;
import gl.l0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: i9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3709d extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f47002j;

    /* renamed from: k, reason: collision with root package name */
    public int f47003k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C3710e f47004l;
    public final /* synthetic */ int m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3709d(C3710e c3710e, int i10, String str, Continuation continuation, int i11) {
        super(2, continuation);
        this.f47002j = i11;
        this.f47004l = c3710e;
        this.m = i10;
        this.n = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f47002j) {
            case 0:
                return new C3709d(this.f47004l, this.m, this.n, continuation, 0);
            default:
                return new C3709d(this.f47004l, this.m, this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f47002j) {
        }
        return ((C3709d) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        switch (this.f47002j) {
            case 0:
                Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
                int i10 = this.f47003k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                U8.b bVar = this.f47004l.f47006B;
                this.f47003k = 1;
                Object a2 = bVar.a(this.m, this.n, this);
                return a2 == coroutine_suspended ? coroutine_suspended : a2;
            default:
                Object coroutine_suspended2 = h.getCOROUTINE_SUSPENDED();
                int i11 = this.f47003k;
                Continuation continuation = null;
                C3710e c3710e = this.f47004l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    AbstractC3026C abstractC3026C = c3710e.f47010F;
                    C3709d c3709d = new C3709d(c3710e, this.m, this.n, continuation, 0);
                    this.f47003k = 1;
                    obj = J.C(abstractC3026C, c3709d, this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                o oVar = (o) obj;
                if (oVar instanceof n) {
                    c3710e.f47014y.a((f) ((n) oVar).f13805a);
                } else if (!(oVar instanceof m)) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 l0Var = c3710e.f47013I;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, Z8.d.a((Z8.d) value, null, false, null, 60, 5)));
                E0 e02 = c3710e.f47011G;
                if (e02 != null) {
                    e02.b(null);
                }
                c3710e.f47011G = J.x(g0.e(c3710e), c3710e.f47009E, null, new E(c3710e, continuation, 2), 2);
                return Unit.INSTANCE;
        }
    }
}
