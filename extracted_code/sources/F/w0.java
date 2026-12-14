package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class w0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f4744j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4745k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(long j10, Continuation continuation) {
        super(2, continuation);
        this.f4745k = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        w0 w0Var = new w0(this.f4745k, continuation);
        w0Var.f4744j = obj;
        return w0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((w0) create((D0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        F0 f02 = ((D0) this.f4744j).f4505a;
        f02.c(f02.f4525k, this.f4745k, 1);
        return Unit.INSTANCE;
    }
}
