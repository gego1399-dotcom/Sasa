package com.deliveryhero.adtechsdk.tracker;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.tracker.InternalAdTracker$trackWithResult$2$results$1$1", f = "InternalAdTracker.kt", l = {43}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class InternalAdTracker$trackWithResult$2$results$1$1 extends i implements Function2 {
    final /* synthetic */ InternalAdTrackerType $it;
    int label;
    final /* synthetic */ InternalAdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalAdTracker$trackWithResult$2$results$1$1(InternalAdTracker internalAdTracker, InternalAdTrackerType internalAdTrackerType, Continuation<? super InternalAdTracker$trackWithResult$2$results$1$1> continuation) {
        super(2, continuation);
        this.this$0 = internalAdTracker;
        this.$it = internalAdTrackerType;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InternalAdTracker$trackWithResult$2$results$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super AdtechResult<Unit>> continuation) {
        return ((InternalAdTracker$trackWithResult$2$results$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object executeTracker;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        InternalAdTracker internalAdTracker = this.this$0;
        InternalAdTrackerType internalAdTrackerType = this.$it;
        this.label = 1;
        executeTracker = internalAdTracker.executeTracker(internalAdTrackerType, this);
        return executeTracker == coroutine_suspended ? coroutine_suspended : executeTracker;
    }
}
