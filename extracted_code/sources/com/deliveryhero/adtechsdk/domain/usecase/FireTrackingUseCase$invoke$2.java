package com.deliveryhero.adtechsdk.domain.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.processor.Processor;
import com.deliveryhero.adtechsdk.domain.processor.ProcessorFactory;
import dl.G;
import dl.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kc.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.domain.usecase.FireTrackingUseCase$invoke$2", f = "FireTrackingUseCase.kt", l = {44}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class FireTrackingUseCase$invoke$2 extends i implements Function2 {
    final /* synthetic */ Creative $creative;
    final /* synthetic */ InternalAdTrackerType $trackerType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FireTrackingUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireTrackingUseCase$invoke$2(Creative creative, InternalAdTrackerType internalAdTrackerType, FireTrackingUseCase fireTrackingUseCase, Continuation<? super FireTrackingUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$creative = creative;
        this.$trackerType = internalAdTrackerType;
        this.this$0 = fireTrackingUseCase;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FireTrackingUseCase$invoke$2 fireTrackingUseCase$invoke$2 = new FireTrackingUseCase$invoke$2(this.$creative, this.$trackerType, this.this$0, continuation);
        fireTrackingUseCase$invoke$2.L$0 = obj;
        return fireTrackingUseCase$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super AdtechResult<Unit>> continuation) {
        return ((FireTrackingUseCase$invoke$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        ProcessorFactory processorFactory;
        ProcessorFactory processorFactory2;
        int collectionSizeOrDefault;
        List processResultErrors;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            G g8 = (G) this.L$0;
            List<AdTracker> list = this.$creative.getTrackers$adtechsdk_core_release().get(this.$trackerType);
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            processorFactory = this.this$0.processorFactory;
            processorFactory2 = this.this$0.processorFactory;
            Processor createLoggerProcessor = processorFactory.createLoggerProcessor(ProcessorFactory.createBackoffProcessor$default(processorFactory2, null, null, 3, null));
            List<AdTracker> list2 = list;
            FireTrackingUseCase fireTrackingUseCase = this.this$0;
            InternalAdTrackerType internalAdTrackerType = this.$trackerType;
            Creative creative = this.$creative;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(J.e(g8, null, new FireTrackingUseCase$invoke$2$results$1$1(createLoggerProcessor, fireTrackingUseCase, (AdTracker) it.next(), internalAdTrackerType, creative, null), 3));
            }
            this.label = 1;
            obj = d.n(arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        processResultErrors = this.this$0.processResultErrors((List) obj);
        return !processResultErrors.isEmpty() ? new AdtechResult.Failure(new AdtechSDKError.TrackingError(processResultErrors)) : new AdtechResult.Success(Unit.INSTANCE);
    }
}
