package com.deliveryhero.adtechsdk.data.repository;

import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreatives$2", f = "CreativesRepositoryImpl.kt", l = {38, 46}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class CreativesRepositoryImpl$getCreatives$2 extends i implements Function1<Continuation<? super List<? extends Creative>>, Object> {
    final /* synthetic */ List<AdOptions> $adOptions;
    final /* synthetic */ AdRequestParameters $requestParams;
    final /* synthetic */ AdtechSDKSettings $settings;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ CreativesRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreativesRepositoryImpl$getCreatives$2(AdRequestParameters adRequestParameters, AdtechSDKSettings adtechSDKSettings, CreativesRepositoryImpl creativesRepositoryImpl, List<? extends AdOptions> list, Continuation<? super CreativesRepositoryImpl$getCreatives$2> continuation) {
        super(1, continuation);
        this.$requestParams = adRequestParameters;
        this.$settings = adtechSDKSettings;
        this.this$0 = creativesRepositoryImpl;
        this.$adOptions = list;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CreativesRepositoryImpl$getCreatives$2(this.$requestParams, this.$settings, this.this$0, this.$adOptions, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends Creative>> continuation) {
        return invoke2((Continuation<? super List<Creative>>) continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x00bf -> B:6:0x00c0). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r1 = r11.L$5
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.Object r3 = r11.L$4
            com.deliveryhero.adtechsdk.data.model.CreativeData r3 = (com.deliveryhero.adtechsdk.data.model.CreativeData) r3
            java.lang.Object r4 = r11.L$3
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r11.L$2
            java.util.Collection r5 = (java.util.Collection) r5
            java.lang.Object r6 = r11.L$1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r11.L$0
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl r7 = (com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl) r7
            kotlin.ResultKt.a(r12)
            r10 = r11
            goto Lc0
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L34:
            kotlin.ResultKt.a(r12)
            r10 = r11
            goto L80
        L39:
            kotlin.ResultKt.a(r12)
            com.deliveryhero.adtechsdk.domain.model.AdRequestParameters r12 = r11.$requestParams
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r1 = r11.$settings
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl r4 = r11.this$0
            com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource r4 = com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl.access$getAppInfoDataSource$p(r4)
            java.lang.String r4 = r4.getAppId()
            com.deliveryhero.adtechsdk.data.model.CreativesRequest r7 = com.deliveryhero.adtechsdk.data.model.CreativesRequestKt.toCreativesRequest(r12, r1, r4)
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl r12 = r11.this$0
            com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource r5 = com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl.access$getCreativesRemoteDataSource$p(r12)
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl r12 = r11.this$0
            com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource r12 = com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl.access$getBaseUrlDataSource$p(r12)
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r1 = r11.$settings
            java.lang.String r1 = r1.getGlobalEntityId()
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings r4 = r11.$settings
            boolean r4 = r4.isStaging()
            java.lang.String r6 = r12.getBaseUrl(r1, r4)
            com.deliveryhero.adtechsdk.domain.model.AdRequestParameters r12 = r11.$requestParams
            java.lang.String r8 = r12.getPerseusClientId()
            com.deliveryhero.adtechsdk.domain.model.AdRequestParameters r12 = r11.$requestParams
            java.lang.String r9 = r12.getPerseusSessionId()
            r11.label = r3
            r10 = r11
            java.lang.Object r12 = r5.getCreatives(r6, r7, r8, r9, r10)
            if (r12 != r0) goto L80
            goto Lbe
        L80:
            com.deliveryhero.adtechsdk.data.model.CreativesResponse r12 = (com.deliveryhero.adtechsdk.data.model.CreativesResponse) r12
            java.util.List r12 = r12.getCreatives()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl r1 = r10.this$0
            java.util.List<com.deliveryhero.adtechsdk.domain.model.AdOptions> r3 = r10.$adOptions
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = kotlin.collections.CollectionsKt.C(r12)
            r4.<init>(r5)
            java.util.Iterator r12 = r12.iterator()
            r7 = r1
            r6 = r3
            r1 = r4
            r4 = r12
        L9d:
            boolean r12 = r4.hasNext()
            if (r12 == 0) goto Lcb
            java.lang.Object r12 = r4.next()
            r3 = r12
            com.deliveryhero.adtechsdk.data.model.CreativeData r3 = (com.deliveryhero.adtechsdk.data.model.CreativeData) r3
            r10.L$0 = r7
            r10.L$1 = r6
            r10.L$2 = r1
            r10.L$3 = r4
            r10.L$4 = r3
            r10.L$5 = r1
            r10.label = r2
            java.lang.Object r12 = com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl.access$mapMedia(r7, r3, r6, r11)
            if (r12 != r0) goto Lbf
        Lbe:
            return r0
        Lbf:
            r5 = r1
        Lc0:
            com.deliveryhero.adtechsdk.domain.model.Media r12 = (com.deliveryhero.adtechsdk.domain.model.Media) r12
            com.deliveryhero.adtechsdk.domain.model.Creative r12 = com.deliveryhero.adtechsdk.data.model.CreativesResponseKt.toDomain(r3, r12)
            r1.add(r12)
            r1 = r5
            goto L9d
        Lcb:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreatives$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<Creative>> continuation) {
        return ((CreativesRepositoryImpl$getCreatives$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
