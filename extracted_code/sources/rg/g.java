package Rg;

import android.os.Debug;
import dl.G;
import dl.J;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f14451j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f14452k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f14452k = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f14452k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f14451j;
        io.flutter.plugin.common.a aVar = this.f14452k;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                C4061e c4061e = W.f42970a;
                ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
                f fVar = new f(2, null, 0);
                this.f14451j = 1;
                obj = J.C(executorC4060d, fVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            aVar.success(new Integer(((Debug.MemoryInfo) obj).getTotalPss() * 1024));
        } catch (Exception unused) {
            aVar.success(new Integer(0));
        }
        return Unit.INSTANCE;
    }
}
