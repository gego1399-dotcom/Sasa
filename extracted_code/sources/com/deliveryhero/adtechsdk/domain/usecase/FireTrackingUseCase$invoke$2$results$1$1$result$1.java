package com.deliveryhero.adtechsdk.domain.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.repository.TrackingRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase$invoke$2$results$1$1$result$1", f = "FireTrackingUseCase.kt", l = {40}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class FireTrackingUseCase$invoke$2$results$1$1$result$1 extends i implements Function1<Continuation<? super AdtechResult<Unit>>, Object> {
    final /* synthetic */ AdTracker $it;
    int label;
    final /* synthetic */ FireTrackingUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireTrackingUseCase$invoke$2$results$1$1$result$1(FireTrackingUseCase fireTrackingUseCase, AdTracker adTracker, Continuation<? super FireTrackingUseCase$invoke$2$results$1$1$result$1> continuation) {
        super(1, continuation);
        this.this$0 = fireTrackingUseCase;
        this.$it = adTracker;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FireTrackingUseCase$invoke$2$results$1$1$result$1(this.this$0, this.$it, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        TrackingRepository trackingRepository;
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
        trackingRepository = this.this$0.trackingRepository;
        AdTracker adTracker = this.$it;
        this.label = 1;
        Object track = trackingRepository.track(adTracker, this);
        return track == coroutine_suspended ? coroutine_suspended : track;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AdtechResult<Unit>> continuation) {
        return ((FireTrackingUseCase$invoke$2$results$1$1$result$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
