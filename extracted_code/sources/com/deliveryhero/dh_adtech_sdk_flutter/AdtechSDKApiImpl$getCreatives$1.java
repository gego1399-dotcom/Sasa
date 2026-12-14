package com.deliveryhero.dh_adtech_sdk_flutter;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.AdtechSDK;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptions;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdRequestParameters;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.BackoffOptions;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.Creative;
import dl.G;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.dh_adtech_sdk_flutter.AdtechSDKApiImpl$getCreatives$1", f = "AdTechSDKApiImpl.kt", l = {147}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdtechSDKApiImpl$getCreatives$1 extends i implements Function2 {
    final /* synthetic */ List<AdOptions> $adOptions;
    final /* synthetic */ BackoffOptions $backoffOptions;
    final /* synthetic */ Function1<Result<? extends List<Creative>>, Unit> $callback;
    final /* synthetic */ AdRequestParameters $params;
    int label;
    final /* synthetic */ AdtechSDKApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdtechSDKApiImpl$getCreatives$1(AdtechSDKApiImpl adtechSDKApiImpl, AdRequestParameters adRequestParameters, BackoffOptions backoffOptions, List<AdOptions> list, Function1<? super Result<? extends List<Creative>>, Unit> function1, Continuation<? super AdtechSDKApiImpl$getCreatives$1> continuation) {
        super(2, continuation);
        this.this$0 = adtechSDKApiImpl;
        this.$params = adRequestParameters;
        this.$backoffOptions = backoffOptions;
        this.$adOptions = list;
        this.$callback = function1;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdtechSDKApiImpl$getCreatives$1(this.this$0, this.$params, this.$backoffOptions, this.$adOptions, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdtechSDKApiImpl$getCreatives$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        AdtechSDK adtechSDK;
        int collectionSizeOrDefault;
        List createFlutterCreatives;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            adtechSDK = this.this$0.sdk;
            if (adtechSDK == null) {
                Intrinsics.k(SentryBaseEvent.JsonKeys.SDK);
                throw null;
            }
            com.deliveryhero.adtechsdk.domain.model.AdRequestParameters nativeAdRequestParameters = ExtensionsKt.toNativeAdRequestParameters(this.$params);
            com.deliveryhero.adtechsdk.domain.processor.BackoffOptions nativeBackoffOptions = ExtensionsKt.toNativeBackoffOptions(this.$backoffOptions);
            List<AdOptions> list = this.$adOptions;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ExtensionsKt.toNativeAdOptions((AdOptions) it.next()));
            }
            this.label = 1;
            obj = adtechSDK.getDisplayAds(nativeAdRequestParameters, nativeBackoffOptions, arrayList, this);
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
        AdtechSDKApiImpl adtechSDKApiImpl = this.this$0;
        Function1<Result<? extends List<Creative>>, Unit> function1 = this.$callback;
        if (adtechResult instanceof AdtechResult.Success) {
            createFlutterCreatives = adtechSDKApiImpl.createFlutterCreatives((List) ((AdtechResult.Success) adtechResult).getData());
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(createFlutterCreatives)));
        } else {
            if (!(adtechResult instanceof AdtechResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AdtechSDKError error = ((AdtechResult.Failure) adtechResult).getError();
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(error.getThrowable()))));
        }
        return Unit.INSTANCE;
    }
}
