package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.data.data_source.AppInfoDataSource;
import com.deliveryhero.adtechsdk.data.data_source.BaseUrlDataSource;
import com.deliveryhero.adtechsdk.data.data_source.CreativesRemoteDataSource;
import com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt;
import com.deliveryhero.adtechsdk.data.mapper.MediaMapper;
import com.deliveryhero.adtechsdk.data.model.CreativeData;
import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.Media;
import com.deliveryhero.adtechsdk.domain.repository.CreativesRepository;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J0\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0096@¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0082@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/CreativesRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/CreativesRepository;", "creativesRemoteDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/CreativesRemoteDataSource;", "baseUrlDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/BaseUrlDataSource;", "appInfoDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/AppInfoDataSource;", "mappers", "", "Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/CreativesRemoteDataSource;Lcom/deliveryhero/adtechsdk/data/data_source/BaseUrlDataSource;Lcom/deliveryhero/adtechsdk/data/data_source/AppInfoDataSource;Ljava/util/Set;)V", "getCreatives", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "requestParams", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "adOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "(Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;Ljava/util/List;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCreativesFromJson", "jsonString", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapMedia", "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "creative", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "(Lcom/deliveryhero/adtechsdk/data/model/CreativeData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreativesRepositoryImpl implements CreativesRepository {
    private final AppInfoDataSource appInfoDataSource;
    private final BaseUrlDataSource baseUrlDataSource;
    private final CreativesRemoteDataSource creativesRemoteDataSource;
    private final Set<MediaMapper> mappers;

    /* JADX WARN: Multi-variable type inference failed */
    public CreativesRepositoryImpl(CreativesRemoteDataSource creativesRemoteDataSource, BaseUrlDataSource baseUrlDataSource, AppInfoDataSource appInfoDataSource, Set<? extends MediaMapper> mappers) {
        Intrinsics.d(creativesRemoteDataSource, "creativesRemoteDataSource");
        Intrinsics.d(baseUrlDataSource, "baseUrlDataSource");
        Intrinsics.d(appInfoDataSource, "appInfoDataSource");
        Intrinsics.d(mappers, "mappers");
        this.creativesRemoteDataSource = creativesRemoteDataSource;
        this.baseUrlDataSource = baseUrlDataSource;
        this.appInfoDataSource = appInfoDataSource;
        this.mappers = mappers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object mapMedia(CreativeData creativeData, List<? extends AdOptions> list, Continuation<? super Media> continuation) {
        int collectionSizeOrDefault;
        Set<MediaMapper> set = this.mappers;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
        int l10 = z.l(collectionSizeOrDefault);
        if (l10 < 16) {
            l10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
        for (Object obj : set) {
            linkedHashMap.put(((MediaMapper) obj).getCreativeType(), obj);
        }
        MediaMapper mediaMapper = (MediaMapper) linkedHashMap.get(creativeData.getCreativeType());
        return mediaMapper == null ? Media.Unknown.INSTANCE : mediaMapper.map(creativeData, list, continuation);
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.CreativesRepository
    public Object getCreatives(AdRequestParameters adRequestParameters, List<? extends AdOptions> list, AdtechSDKSettings adtechSDKSettings, Continuation<? super AdtechResult<List<Creative>>> continuation) {
        return ResultExtensionsKt.awaitResult(new CreativesRepositoryImpl$getCreatives$2(adRequestParameters, adtechSDKSettings, this, list, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0071 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:11:0x0039, B:12:0x008e, B:13:0x006b, B:15:0x0071, B:20:0x009a, B:21:0x00ab, B:23:0x00b1, B:25:0x00bb, B:31:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009a A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:11:0x0039, B:12:0x008e, B:13:0x006b, B:15:0x0071, B:20:0x009a, B:21:0x00ab, B:23:0x00b1, B:25:0x00bb, B:31:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008a -> B:12:0x008e). Please report as a decompilation issue!!! */
    @Override // com.deliveryhero.adtechsdk.domain.repository.CreativesRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getCreativesFromJson(java.lang.String r7, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r8, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.AdtechResult<java.util.List<com.deliveryhero.adtechsdk.domain.model.Creative>>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreativesFromJson$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreativesFromJson$1 r0 = (com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreativesFromJson$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreativesFromJson$1 r0 = new com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl$getCreativesFromJson$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r7 = r0.L$4
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.Object r8 = r0.L$3
            com.deliveryhero.adtechsdk.data.model.CreativeData r8 = (com.deliveryhero.adtechsdk.data.model.CreativeData) r8
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$1
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Throwable -> L3d
            goto L8e
        L3d:
            r7 = move-exception
            goto Lc1
        L40:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L48:
            kotlin.ResultKt.a(r9)
            com.deliveryhero.adtechsdk.data.model.CreativesResponse$Companion r9 = com.deliveryhero.adtechsdk.data.model.CreativesResponse.INSTANCE     // Catch: java.lang.Throwable -> L3d
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3d
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L3d
            com.deliveryhero.adtechsdk.data.model.CreativesResponse r7 = com.deliveryhero.adtechsdk.data.model.CreativesResponseKt.fromJson(r9, r2)     // Catch: java.lang.Throwable -> L3d
            java.util.List r7 = r7.getCreatives()     // Catch: java.lang.Throwable -> L3d
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3d
            int r2 = kotlin.collections.CollectionsKt.C(r7)     // Catch: java.lang.Throwable -> L3d
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L3d
            r2 = r7
            r7 = r9
        L6b:
            boolean r9 = r2.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r9 == 0) goto L9a
            java.lang.Object r9 = r2.next()     // Catch: java.lang.Throwable -> L3d
            com.deliveryhero.adtechsdk.data.model.CreativeData r9 = (com.deliveryhero.adtechsdk.data.model.CreativeData) r9     // Catch: java.lang.Throwable -> L3d
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L3d
            r0.L$3 = r9     // Catch: java.lang.Throwable -> L3d
            r0.L$4 = r7     // Catch: java.lang.Throwable -> L3d
            r0.label = r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r4 = r6.mapMedia(r9, r8, r0)     // Catch: java.lang.Throwable -> L3d
            if (r4 != r1) goto L8a
            return r1
        L8a:
            r5 = r8
            r8 = r9
            r9 = r4
            r4 = r7
        L8e:
            com.deliveryhero.adtechsdk.domain.model.Media r9 = (com.deliveryhero.adtechsdk.domain.model.Media) r9     // Catch: java.lang.Throwable -> L3d
            com.deliveryhero.adtechsdk.domain.model.Creative r8 = com.deliveryhero.adtechsdk.data.model.CreativesResponseKt.toDomain(r8, r9)     // Catch: java.lang.Throwable -> L3d
            r7.add(r8)     // Catch: java.lang.Throwable -> L3d
            r7 = r4
            r8 = r5
            goto L6b
        L9a:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L3d
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L3d
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3d
            int r9 = kotlin.collections.CollectionsKt.C(r7)     // Catch: java.lang.Throwable -> L3d
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L3d
        Lab:
            boolean r9 = r7.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r9 == 0) goto Lbb
            java.lang.Object r9 = r7.next()     // Catch: java.lang.Throwable -> L3d
            com.deliveryhero.adtechsdk.domain.model.Creative r9 = (com.deliveryhero.adtechsdk.domain.model.Creative) r9     // Catch: java.lang.Throwable -> L3d
            r8.add(r9)     // Catch: java.lang.Throwable -> L3d
            goto Lab
        Lbb:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success r7 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Success     // Catch: java.lang.Throwable -> L3d
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L3d
            return r7
        Lc1:
            com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure r8 = new com.deliveryhero.adtechsdk.domain.model.AdtechResult$Failure
            com.deliveryhero.adtechsdk.domain.model.AdtechSDKError r7 = com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt.toAdtechSDKError(r7)
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.repository.CreativesRepositoryImpl.getCreativesFromJson(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
