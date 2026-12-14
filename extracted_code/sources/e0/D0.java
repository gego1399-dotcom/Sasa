package e0;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class D0 extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ float f43163j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function1 f43164k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(Function1 function1, Continuation continuation) {
        super(3, continuation);
        this.f43164k = function1;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        D0 d02 = new D0(this.f43164k, (Continuation) obj3);
        d02.f43163j = floatValue;
        return d02.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        this.f43164k.invoke(new Float(this.f43163j));
        return Unit.INSTANCE;
    }
}
