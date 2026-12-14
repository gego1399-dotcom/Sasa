package com.deliveryhero.adtechsdk.tracker;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.tracker.InternalAdTracker$track$1", f = "InternalAdTracker.kt", l = {BuildConfig.TARGET_SDK_VERSION}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class InternalAdTracker$track$1 extends i implements Function2 {
    final /* synthetic */ PresentationMode $presentationMode;
    final /* synthetic */ InternalAdTrackerType $trackerType;
    int label;
    final /* synthetic */ InternalAdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalAdTracker$track$1(InternalAdTracker internalAdTracker, InternalAdTrackerType internalAdTrackerType, PresentationMode presentationMode, Continuation<? super InternalAdTracker$track$1> continuation) {
        super(2, continuation);
        this.this$0 = internalAdTracker;
        this.$trackerType = internalAdTrackerType;
        this.$presentationMode = presentationMode;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InternalAdTracker$track$1(this.this$0, this.$trackerType, this.$presentationMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((InternalAdTracker$track$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            InternalAdTracker internalAdTracker = this.this$0;
            InternalAdTrackerType internalAdTrackerType = this.$trackerType;
            PresentationMode presentationMode = this.$presentationMode;
            this.label = 1;
            if (internalAdTracker.trackWithResult(internalAdTrackerType, presentationMode, this) == coroutine_suspended) {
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
