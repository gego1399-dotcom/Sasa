package com.deliveryhero.adtechsdk.tracker;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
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
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.tracker.InternalAdTracker$trackWithResult$2", f = "InternalAdTracker.kt", l = {43}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class InternalAdTracker$trackWithResult$2 extends i implements Function2 {
    final /* synthetic */ PresentationMode $presentationMode;
    final /* synthetic */ InternalAdTrackerType $trackerType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InternalAdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalAdTracker$trackWithResult$2(InternalAdTrackerType internalAdTrackerType, InternalAdTracker internalAdTracker, PresentationMode presentationMode, Continuation<? super InternalAdTracker$trackWithResult$2> continuation) {
        super(2, continuation);
        this.$trackerType = internalAdTrackerType;
        this.this$0 = internalAdTracker;
        this.$presentationMode = presentationMode;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InternalAdTracker$trackWithResult$2 internalAdTracker$trackWithResult$2 = new InternalAdTracker$trackWithResult$2(this.$trackerType, this.this$0, this.$presentationMode, continuation);
        internalAdTracker$trackWithResult$2.L$0 = obj;
        return internalAdTracker$trackWithResult$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super AdtechResult<Unit>> continuation) {
        return ((InternalAdTracker$trackWithResult$2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Creative creative;
        int collectionSizeOrDefault;
        AdtechResult mergeTrackingResults;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            G g8 = (G) this.L$0;
            List h6 = o.h(this.$trackerType);
            creative = this.this$0.creative;
            ArrayList h02 = CollectionsKt.h0(h6, creative.getMedia().secondaryTrackerTypes(this.$trackerType, this.$presentationMode));
            InternalAdTracker internalAdTracker = this.this$0;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(h02, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = h02.iterator();
            while (it.hasNext()) {
                arrayList.add(J.e(g8, null, new InternalAdTracker$trackWithResult$2$results$1$1(internalAdTracker, (InternalAdTrackerType) it.next(), null), 3));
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
        mergeTrackingResults = this.this$0.mergeTrackingResults((List) obj);
        return mergeTrackingResults;
    }
}
