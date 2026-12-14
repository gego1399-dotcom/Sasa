package com.deliveryhero.perseus;

import Bj.h;
import Cj.i;
import com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase;
import dl.G;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@Cj.e(c = "com.deliveryhero.perseus.RemoteFunctionKt$onRemoteFunction$1$1$1", f = "RemoteFunction.kt", l = {59}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class RemoteFunctionKt$onRemoteFunction$1$1$1 extends i implements Function2 {
    final /* synthetic */ PerseusSaveHitUseCase $it;
    final /* synthetic */ Map<String, String> $normalizedMap;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteFunctionKt$onRemoteFunction$1$1$1(PerseusSaveHitUseCase perseusSaveHitUseCase, Map<String, String> map, Continuation<? super RemoteFunctionKt$onRemoteFunction$1$1$1> continuation) {
        super(2, continuation);
        this.$it = perseusSaveHitUseCase;
        this.$normalizedMap = map;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteFunctionKt$onRemoteFunction$1$1$1(this.$it, this.$normalizedMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((RemoteFunctionKt$onRemoteFunction$1$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            PerseusSaveHitUseCase perseusSaveHitUseCase = this.$it;
            Map<String, String> map = this.$normalizedMap;
            this.label = 1;
            if (PerseusSaveHitUseCase.run$default(perseusSaveHitUseCase, map, null, null, this, 6, null) == coroutine_suspended) {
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
