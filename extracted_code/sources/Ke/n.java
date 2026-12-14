package Ke;

import dl.G;
import gl.InterfaceC3447i;
import gl.a0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class n extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9168j;

    /* renamed from: k, reason: collision with root package name */
    public int f9169k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f9170l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(q qVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9168j = i10;
        this.f9170l = qVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9168j) {
            case 0:
                return new n(this.f9170l, continuation, 0);
            default:
                return new n(this.f9170l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f9168j) {
        }
        return ((n) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f9168j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f9169k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    q qVar = this.f9170l;
                    InterfaceC3447i data = qVar.f9177b.getData();
                    m mVar = new m(qVar.f9178c);
                    this.f9169k = 1;
                    if (data.collect(mVar, this) == coroutine_suspended) {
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
                int i11 = this.f9169k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                InterfaceC3447i data2 = this.f9170l.f9177b.getData();
                this.f9169k = 1;
                Object l10 = a0.l(data2, this);
                return l10 == coroutine_suspended2 ? coroutine_suspended2 : l10;
        }
    }
}
