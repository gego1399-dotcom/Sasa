package com.deliveryhero.adtechsdk.domain.usecase;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.domain.usecase.GetCreativesUseCase$invoke$2", f = "GetCreativesUseCase.kt", l = {34}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class GetCreativesUseCase$invoke$2 extends i implements Function1<Continuation<? super AdtechResult<List<? extends Creative>>>, Object> {
    final /* synthetic */ List<AdOptions> $adOptions;
    final /* synthetic */ AdRequestParameters $requestParams;
    final /* synthetic */ AdtechSDKSettings $settings;
    int label;
    final /* synthetic */ GetCreativesUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GetCreativesUseCase$invoke$2(GetCreativesUseCase getCreativesUseCase, AdRequestParameters adRequestParameters, List<? extends AdOptions> list, AdtechSDKSettings adtechSDKSettings, Continuation<? super GetCreativesUseCase$invoke$2> continuation) {
        super(1, continuation);
        this.this$0 = getCreativesUseCase;
        this.$requestParams = adRequestParameters;
        this.$adOptions = list;
        this.$settings = adtechSDKSettings;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new GetCreativesUseCase$invoke$2(this.this$0, this.$requestParams, this.$adOptions, this.$settings, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super AdtechResult<List<? extends Creative>>> continuation) {
        return invoke2((Continuation<? super AdtechResult<List<Creative>>>) continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        CreativesRepository creativesRepository;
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
        creativesRepository = this.this$0.creativesRepository;
        AdRequestParameters adRequestParameters = this.$requestParams;
        List<AdOptions> list = this.$adOptions;
        AdtechSDKSettings adtechSDKSettings = this.$settings;
        this.label = 1;
        Object creatives = creativesRepository.getCreatives(adRequestParameters, list, adtechSDKSettings, this);
        return creatives == coroutine_suspended ? coroutine_suspended : creatives;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super AdtechResult<List<Creative>>> continuation) {
        return ((GetCreativesUseCase$invoke$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
