package F;

import D.C0229b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: F.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0332f0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f4659j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0336h0 f4660k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332f0(C0336h0 c0336h0, Continuation continuation) {
        super(2, continuation);
        this.f4660k = c0336h0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0332f0(this.f4660k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0332f0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f4659j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        fl.i iVar = this.f4660k.f4678e;
        this.f4659j = 1;
        Object k10 = dl.J.k(new C0229b(iVar, (Continuation) null, 3), this);
        return k10 == coroutine_suspended ? coroutine_suspended : k10;
    }
}
