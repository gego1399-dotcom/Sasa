package com.deliveryhero.adtechsdk.domain.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.processor.Processor;
import com.deliveryhero.adtechsdk.domain.processor.TraceData;
import dl.G;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Ldl/G;", "Lkotlin/Pair;", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "<anonymous>", "(Ldl/G;)Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase$invoke$2$results$1$1", f = "FireTrackingUseCase.kt", l = {34}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class FireTrackingUseCase$invoke$2$results$1$1 extends i implements Function2 {
    final /* synthetic */ Creative $creative;
    final /* synthetic */ AdTracker $it;
    final /* synthetic */ Processor $processor;
    final /* synthetic */ InternalAdTrackerType $trackerType;
    int label;
    final /* synthetic */ FireTrackingUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireTrackingUseCase$invoke$2$results$1$1(Processor processor, FireTrackingUseCase fireTrackingUseCase, AdTracker adTracker, InternalAdTrackerType internalAdTrackerType, Creative creative, Continuation<? super FireTrackingUseCase$invoke$2$results$1$1> continuation) {
        super(2, continuation);
        this.$processor = processor;
        this.this$0 = fireTrackingUseCase;
        this.$it = adTracker;
        this.$trackerType = internalAdTrackerType;
        this.$creative = creative;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireTrackingUseCase$invoke$2$results$1$1(this.$processor, this.this$0, this.$it, this.$trackerType, this.$creative, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Pair<AdTracker, ? extends AdtechResult<Unit>>> continuation) {
        return ((FireTrackingUseCase$invoke$2$results$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Map traceAttributes;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            Processor processor = this.$processor;
            traceAttributes = this.this$0.getTraceAttributes(this.$it, this.$trackerType, this.$creative.getCreativeUuid());
            TraceData traceData = new TraceData("Fire Tracker", traceAttributes);
            FireTrackingUseCase$invoke$2$results$1$1$result$1 fireTrackingUseCase$invoke$2$results$1$1$result$1 = new FireTrackingUseCase$invoke$2$results$1$1$result$1(this.this$0, this.$it, null);
            this.label = 1;
            obj = processor.process(traceData, fireTrackingUseCase$invoke$2$results$1$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return new Pair(this.$it, (AdtechResult) obj);
    }
}
