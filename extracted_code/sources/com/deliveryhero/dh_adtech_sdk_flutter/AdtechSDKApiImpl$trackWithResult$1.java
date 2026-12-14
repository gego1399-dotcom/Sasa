package com.deliveryhero.dh_adtech_sdk_flutter;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdTrackerType;
import com.google.android.gms.location.LocationRequest;
import dl.G;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.dh_adtech_sdk_flutter.AdtechSDKApiImpl$trackWithResult$1", f = "AdTechSDKApiImpl.kt", l = {LocationRequest.PRIORITY_LOW_POWER}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdtechSDKApiImpl$trackWithResult$1 extends i implements Function2 {
    final /* synthetic */ Function1<Result<Unit>, Unit> $callback;
    final /* synthetic */ DisplayAd $displayAd;
    final /* synthetic */ AdTrackerType $trackerType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdtechSDKApiImpl$trackWithResult$1(DisplayAd displayAd, AdTrackerType adTrackerType, Function1<? super Result<Unit>, Unit> function1, Continuation<? super AdtechSDKApiImpl$trackWithResult$1> continuation) {
        super(2, continuation);
        this.$displayAd = displayAd;
        this.$trackerType = adTrackerType;
        this.$callback = function1;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdtechSDKApiImpl$trackWithResult$1(this.$displayAd, this.$trackerType, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdtechSDKApiImpl$trackWithResult$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            DisplayAd displayAd = this.$displayAd;
            com.deliveryhero.adtechsdk.domain.model.AdTrackerType nativeAdTrackerType = ExtensionsKt.toNativeAdTrackerType(this.$trackerType);
            this.label = 1;
            obj = displayAd.trackWithResult(nativeAdTrackerType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        AdtechResult adtechResult = (AdtechResult) obj;
        Function1<Result<Unit>, Unit> function1 = this.$callback;
        if (adtechResult instanceof AdtechResult.Success) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } else {
            if (!(adtechResult instanceof AdtechResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AdtechSDKError error = ((AdtechResult.Failure) adtechResult).getError();
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(error.getThrowable()))));
        }
        return Unit.INSTANCE;
    }
}
