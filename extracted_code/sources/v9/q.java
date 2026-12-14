package v9;

import androidx.lifecycle.g0;
import com.checkout.components.rememberme.model.authentication.CreateChallengeResponse;
import dl.AbstractC3026C;
import dl.E0;
import dl.G;
import dl.J;
import gl.l0;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import z9.C5407d;

/* loaded from: classes3.dex */
public final class q extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f56762j;

    /* renamed from: k, reason: collision with root package name */
    public int f56763k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ H9.l f56764l;
    public final /* synthetic */ int m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(H9.l lVar, int i10, String str, Continuation continuation, int i11) {
        super(2, continuation);
        this.f56762j = i11;
        this.f56764l = lVar;
        this.m = i10;
        this.n = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f56762j) {
            case 0:
                return new q(this.f56764l, this.m, this.n, continuation, 0);
            default:
                return new q(this.f56764l, this.m, this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f56762j) {
        }
        return ((q) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        Object value;
        switch (this.f56762j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f56763k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    O9.b bVar = this.f56764l.f6270B;
                    this.f56763k = 1;
                    a2 = ((O9.c) bVar).a(this.m, this.n, this);
                    if (a2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    a2 = ((Result) obj).getValue();
                }
                return Result.m65boximpl(a2);
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f56763k;
                Continuation continuation = null;
                H9.l lVar = this.f56764l;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    AbstractC3026C abstractC3026C = lVar.f6274F;
                    q qVar = new q(lVar, this.m, this.n, continuation, 0);
                    this.f56763k = 1;
                    obj = J.C(abstractC3026C, qVar, this);
                    if (obj == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                Object value2 = ((Result) obj).getValue();
                if (Result.m69exceptionOrNullimpl(value2) == null) {
                    ((C5407d) lVar.f6281y).b((CreateChallengeResponse) ((Pair) value2).f50800b);
                }
                l0 l0Var = lVar.f6279K;
                do {
                    value = l0Var.getValue();
                } while (!l0Var.h(value, G9.g.a((G9.g) value, null, false, null, 60, 5)));
                E0 e02 = lVar.f6277I;
                if (e02 != null) {
                    e02.b(null);
                }
                lVar.f6277I = J.x(g0.e(lVar), lVar.f6273E, null, new L.E(lVar, continuation, 3), 2);
                return Unit.INSTANCE;
        }
    }
}
