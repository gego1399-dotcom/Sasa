package com.deliveryhero.perseus.hits.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.perseus.data.remote.api.model.HitsRequest;
import com.deliveryhero.perseus.data.remote.api.model.HitsResponse;
import com.deliveryhero.perseus.repository.PerseusHitsRepository;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/perseus/data/remote/api/model/HitsResponse;"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.hits.usecase.PerseusSendHitUseCase$run$2", f = "PerseusSendHitUseCase.kt", l = {18}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class PerseusSendHitUseCase$run$2 extends i implements Function2 {
    final /* synthetic */ HitsRequest $request;
    int label;
    final /* synthetic */ PerseusSendHitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusSendHitUseCase$run$2(PerseusSendHitUseCase perseusSendHitUseCase, HitsRequest hitsRequest, Continuation<? super PerseusSendHitUseCase$run$2> continuation) {
        super(2, continuation);
        this.this$0 = perseusSendHitUseCase;
        this.$request = hitsRequest;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PerseusSendHitUseCase$run$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super HitsResponse> continuation) {
        return ((PerseusSendHitUseCase$run$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        PerseusHitsRepository perseusHitsRepository;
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
        perseusHitsRepository = this.this$0.perseusHitsRepository;
        HitsRequest hitsRequest = this.$request;
        this.label = 1;
        Object perseusHits = perseusHitsRepository.perseusHits(hitsRequest, this);
        return perseusHits == coroutine_suspended ? coroutine_suspended : perseusHits;
    }
}
