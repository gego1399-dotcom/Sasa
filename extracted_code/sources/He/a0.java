package He;

import gl.InterfaceC3448j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a0 extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f6389j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ InterfaceC3448j f6390k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Throwable f6391l;
    public final /* synthetic */ f0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var, Continuation continuation) {
        super(3, continuation);
        this.m = f0Var;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        a0 a0Var = new a0(this.m, (Continuation) obj3);
        a0Var.f6390k = (InterfaceC3448j) obj;
        a0Var.f6391l = (Throwable) obj2;
        return a0Var.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f6389j;
        if (i10 == 0) {
            ResultKt.a(obj);
            InterfaceC3448j interfaceC3448j = this.f6390k;
            Throwable th2 = this.f6391l;
            J j10 = new J(this.m.f6430b.a(null), null, null);
            th2.getMessage();
            this.f6390k = null;
            this.f6389j = 1;
            if (interfaceC3448j.emit(j10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }
}
