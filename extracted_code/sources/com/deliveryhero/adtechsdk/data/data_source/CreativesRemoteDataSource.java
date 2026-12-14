package com.deliveryhero.adtechsdk.data.data_source;

import com.deliveryhero.adtechsdk.data.model.CreativesRequest;
import com.deliveryhero.adtechsdk.data.model.CreativesResponse;
import com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient;
import dl.AbstractC3026C;
import dl.J;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/data_source/CreativesRemoteDataSource;", "", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;", "httpClient", "Ldl/C;", "ioDispatcher", "<init>", "(Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;Ldl/C;)V", "", "baseUrl", "Lcom/deliveryhero/adtechsdk/data/model/CreativesRequest;", "creativesRequest", "perseusClientId", "perseusSessionId", "Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse;", "fetchCreatives", "(Ljava/lang/String;Lcom/deliveryhero/adtechsdk/data/model/CreativesRequest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreatives", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;", "Ldl/C;", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CreativesRemoteDataSource {
    public static final String API_DECISION = "/v2/decision";
    private final HttpClient httpClient;
    private final AbstractC3026C ioDispatcher;

    public CreativesRemoteDataSource(HttpClient httpClient, AbstractC3026C ioDispatcher) {
        Intrinsics.d(httpClient, "httpClient");
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        this.httpClient = httpClient;
        this.ioDispatcher = ioDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchCreatives(java.lang.String r13, com.deliveryhero.adtechsdk.data.model.CreativesRequest r14, java.lang.String r15, java.lang.String r16, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.data.model.CreativesResponse> r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$fetchCreatives$1
            if (r1 == 0) goto L15
            r1 = r0
            com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$fetchCreatives$1 r1 = (com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$fetchCreatives$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$fetchCreatives$1 r1 = new com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource$fetchCreatives$1
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 != r4) goto L2b
            kotlin.ResultKt.a(r0)
            goto L84
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L33:
            kotlin.ResultKt.a(r0)
            com.deliveryhero.adtechsdk.infrastructure.networking.HttpClient r0 = r12.httpClient
            com.deliveryhero.adtechsdk.infrastructure.networking.HttpPostRequest r5 = new com.deliveryhero.adtechsdk.infrastructure.networking.HttpPostRequest
            java.lang.String r3 = "/v2/decision"
            java.lang.String r6 = j0.f.h(r13, r3)
            org.json.JSONObject r7 = com.deliveryhero.adtechsdk.data.model.CreativesRequestKt.toJson(r14)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "Perseus-Client-Id"
            r13.<init>(r14, r15)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r3 = "Perseus-Session-Id"
            r8 = r16
            r14.<init>(r3, r8)
            java.util.UUID r3 = java.util.UUID.randomUUID()
            java.lang.String r3 = r3.toString()
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "X-Request-Id"
            r8.<init>(r9, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r9 = "X-Adtech-Sdk-Version"
            java.lang.String r10 = "5.5.2"
            r3.<init>(r9, r10)
            kotlin.Pair[] r13 = new kotlin.Pair[]{r13, r14, r8, r3}
            java.util.Map r8 = kotlin.collections.y.q(r13)
            r10 = 8
            r11 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r1.label = r4
            java.lang.Object r0 = r0.fetch(r5, r1)
            if (r0 != r2) goto L84
            return r2
        L84:
            java.lang.String r0 = (java.lang.String) r0
            com.deliveryhero.adtechsdk.data.model.CreativesResponse$Companion r13 = com.deliveryhero.adtechsdk.data.model.CreativesResponse.INSTANCE
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r0)
            com.deliveryhero.adtechsdk.data.model.CreativesResponse r13 = com.deliveryhero.adtechsdk.data.model.CreativesResponseKt.fromJson(r13, r14)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource.fetchCreatives(java.lang.String, com.deliveryhero.adtechsdk.data.model.CreativesRequest, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getCreatives(String str, CreativesRequest creativesRequest, String str2, String str3, Continuation<? super CreativesResponse> continuation) {
        return J.C(this.ioDispatcher, new CreativesRemoteDataSource$getCreatives$2(this, str, creativesRequest, str2, str3, null), continuation);
    }
}
