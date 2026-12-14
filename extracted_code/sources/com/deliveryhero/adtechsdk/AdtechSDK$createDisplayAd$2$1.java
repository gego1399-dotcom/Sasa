package com.deliveryhero.adtechsdk;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import dl.G;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "Lcom/deliveryhero/adtechsdk/DisplayAdImpl;", "<anonymous>", "(Ldl/G;)Lcom/deliveryhero/adtechsdk/DisplayAdImpl;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.deliveryhero.adtechsdk.AdtechSDK$createDisplayAd$2$1", f = "AdtechSDK.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdtechSDK$createDisplayAd$2$1 extends i implements Function2 {
    final /* synthetic */ OpenMeasurementSession $it;
    int label;
    final /* synthetic */ AdtechSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdtechSDK$createDisplayAd$2$1(AdtechSDK adtechSDK, OpenMeasurementSession openMeasurementSession, Continuation<? super AdtechSDK$createDisplayAd$2$1> continuation) {
        super(2, continuation);
        this.this$0 = adtechSDK;
        this.$it = openMeasurementSession;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdtechSDK$createDisplayAd$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super DisplayAdImpl> continuation) {
        return ((AdtechSDK$createDisplayAd$2$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.a(obj);
        DisplayAdImpl create = this.this$0.getServices().getDisplayAdFactory$adtechsdk_core_release().create(this.$it);
        create.initSession();
        create.trackLoaded();
        return create;
    }
}
