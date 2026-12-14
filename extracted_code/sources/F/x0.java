package F;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class x0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f4760j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ y0 f4761k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f4762l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, float f6, float f10, Continuation continuation) {
        super(2, continuation);
        this.f4761k = y0Var;
        this.f4762l = f6;
        this.m = f10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f4761k, this.f4762l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((x0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f4760j;
        if (i10 == 0) {
            ResultKt.a(obj);
            F0 f02 = this.f4761k.f4770E;
            long floatToRawIntBits = (Float.floatToRawIntBits(this.f4762l) << 32) | (Float.floatToRawIntBits(this.m) & 4294967295L);
            this.f4760j = 1;
            if (androidx.compose.foundation.gestures.a.a(f02, floatToRawIntBits, this) == coroutine_suspended) {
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
