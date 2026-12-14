package com.deliveryhero.adtechsdk.domain.usecase;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nH\u0086B¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/usecase/GetCreativesFromJsonUseCase;", "", "creativesRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;", "loggingRepository", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", "invoke", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "jsonString", "", "adOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GetCreativesFromJsonUseCase {
    private final CreativesRepository creativesRepository;
    private final LoggingRepository loggingRepository;

    public GetCreativesFromJsonUseCase(CreativesRepository creativesRepository, LoggingRepository loggingRepository) {
        Intrinsics.d(creativesRepository, "creativesRepository");
        Intrinsics.d(loggingRepository, "loggingRepository");
        this.creativesRepository = creativesRepository;
        this.loggingRepository = loggingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(GetCreativesFromJsonUseCase getCreativesFromJsonUseCase, AdtechSDKError it) {
        Intrinsics.d(it, "it");
        LoggingRepository.DefaultImpls.error$default(getCreativesFromJsonUseCase.loggingRepository, "Get Creatives From JSON Error", it, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.String r5, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r6, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<java.util.List<com.deliveryhero.adtechsdk.domain.model.Creative>>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase$invoke$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase$invoke$1 r0 = (com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase$invoke$1 r0 = new com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase$invoke$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r7)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.adtechsdk.domain.repository.CreativesRepository r7 = r4.creativesRepository
            r0.label = r3
            java.lang.Object r7 = r7.getCreativesFromJson(r5, r6, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r7 = (com.deliveryhero.adtechsdk.domain.model.AdtechResult) r7
            W7.p r5 = new W7.p
            r6 = 8
            r5.<init>(r6, r4)
            com.deliveryhero.adtechsdk.domain.model.AdtechResult r5 = r7.onFailure(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.domain.usecase.GetCreativesFromJsonUseCase.invoke(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
