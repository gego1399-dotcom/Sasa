package com.deliveryhero.perseus.hits.usecase;

import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.PerseusEvent;
import dl.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$2", f = "PerseusSaveHitUseCase.kt", l = {70, 69}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class PerseusSaveHitUseCase$runWithImmediateDispatch$2 extends i implements Function2 {
    final /* synthetic */ PerseusEvent $event;
    Object L$0;
    int label;
    final /* synthetic */ PerseusSaveHitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusSaveHitUseCase$runWithImmediateDispatch$2(PerseusSaveHitUseCase perseusSaveHitUseCase, PerseusEvent perseusEvent, Continuation<? super PerseusSaveHitUseCase$runWithImmediateDispatch$2> continuation) {
        super(2, continuation);
        this.this$0 = perseusSaveHitUseCase;
        this.$event = perseusEvent;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusSaveHitUseCase$runWithImmediateDispatch$2(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((PerseusSaveHitUseCase$runWithImmediateDispatch$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        if (r8 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x005b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == r0) goto L15;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.a(r8)
            goto L5c
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            java.lang.Object r1 = r7.L$0
            com.deliveryhero.perseus.repository.PerseusHitsRepository r1 = (com.deliveryhero.perseus.repository.PerseusHitsRepository) r1
            kotlin.ResultKt.a(r8)
            goto L4e
        L22:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r8 = r7.this$0
            com.deliveryhero.perseus.repository.PerseusHitsRepository r1 = com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase.access$getPerseusHitsRepository$p(r8)
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r8 = r7.this$0
            com.deliveryhero.perseus.hits.usecase.PerseusHitsRequestProvider r8 = com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase.access$getPerseusHitsRequestProvider$p(r8)
            com.deliveryhero.perseus.PerseusEvent r4 = r7.$event
            java.util.Map r4 = com.deliveryhero.perseus.hits.EventPayloadKt.payload(r4)
            com.deliveryhero.perseus.PerseusEvent r5 = r7.$event
            java.util.List r5 = r5.getEcommerceItems()
            com.deliveryhero.perseus.PerseusEvent r6 = r7.$event
            java.util.List r6 = r6.getEcommerceComponents()
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r8.provideRequestParams(r4, r5, r6, r7)
            if (r8 != r0) goto L4e
            goto L5b
        L4e:
            com.deliveryhero.perseus.data.remote.api.model.HitsRequest r8 = (com.deliveryhero.perseus.data.remote.api.model.HitsRequest) r8
            r3 = 0
            r7.L$0 = r3
            r7.label = r2
            java.lang.Object r8 = r1.perseusHits(r8, r7)
            if (r8 != r0) goto L5c
        L5b:
            return r0
        L5c:
            com.deliveryhero.perseus.data.remote.api.model.HitsResponse r8 = (com.deliveryhero.perseus.data.remote.api.model.HitsResponse) r8
            com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase r0 = r7.this$0
            com.deliveryhero.perseus.logger.PerseusLogger r1 = com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase.access$getPerseusLogger$p(r0)
            java.lang.String r8 = r8.getStatus()
            java.lang.String r0 = "Send immediate hit to remote: Response "
            java.lang.String r2 = Rh.C.p(r0, r8)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            com.deliveryhero.perseus.logger.PerseusLogger.i$default(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.usecase.PerseusSaveHitUseCase$runWithImmediateDispatch$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
