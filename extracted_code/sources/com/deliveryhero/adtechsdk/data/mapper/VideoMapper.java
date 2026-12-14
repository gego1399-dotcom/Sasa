package com.deliveryhero.adtechsdk.data.mapper;

import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/mapper/VideoMapper;", "Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "videoAssetDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;)V", "creativeType", "", "getCreativeType", "()Ljava/lang/String;", Param.MAP, "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "creativeData", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "adOptions", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/data/model/CreativeData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VideoMapper implements MediaMapper {
    private final VideoAssetDataSource videoAssetDataSource;

    public VideoMapper(VideoAssetDataSource videoAssetDataSource) {
        Intrinsics.d(videoAssetDataSource, "videoAssetDataSource");
        this.videoAssetDataSource = videoAssetDataSource;
    }

    @Override // com.deliveryhero.adtechsdk.data.mapper.MediaMapper
    public String getCreativeType() {
        return "video";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.adtechsdk.data.mapper.MediaMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object map(com.deliveryhero.adtechsdk.data.model.CreativeData r8, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r9, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.Media> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.deliveryhero.adtechsdk.data.mapper.VideoMapper$map$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.adtechsdk.data.mapper.VideoMapper$map$1 r0 = (com.deliveryhero.adtechsdk.data.mapper.VideoMapper$map$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.adtechsdk.data.mapper.VideoMapper$map$1 r0 = new com.deliveryhero.adtechsdk.data.mapper.VideoMapper$map$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.L$1
            android.util.Size r8 = (android.util.Size) r8
            java.lang.Object r9 = r0.L$0
            com.deliveryhero.adtechsdk.domain.model.VideoAdOptions r9 = (com.deliveryhero.adtechsdk.domain.model.VideoAdOptions) r9
            kotlin.ResultKt.a(r10)
            goto La9
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.a(r10)
            java.util.Map r8 = r8.getData()
            java.lang.String r10 = "video"
            java.lang.Object r8 = r8.get(r10)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L4e
            com.deliveryhero.adtechsdk.domain.model.Media$Unknown r8 = com.deliveryhero.adtechsdk.domain.model.Media.Unknown.INSTANCE
            return r8
        L4e:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L59:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r9.next()
            boolean r4 = r2 instanceof com.deliveryhero.adtechsdk.domain.model.VideoAdOptions
            if (r4 == 0) goto L59
            r10.add(r2)
            goto L59
        L6b:
            java.lang.Object r9 = kotlin.collections.CollectionsKt.L(r10)
            com.deliveryhero.adtechsdk.domain.model.AdOptions r9 = (com.deliveryhero.adtechsdk.domain.model.AdOptions) r9
            com.deliveryhero.adtechsdk.domain.model.VideoAdOptions r9 = (com.deliveryhero.adtechsdk.domain.model.VideoAdOptions) r9
            if (r9 != 0) goto L7d
            com.deliveryhero.adtechsdk.domain.model.VideoAdOptions r9 = new com.deliveryhero.adtechsdk.domain.model.VideoAdOptions
            r10 = 0
            r2 = 3
            r4 = 0
            r9.<init>(r10, r4, r2, r4)
        L7d:
            com.deliveryhero.adtechsdk.domain.model.VideoResolution r10 = r9.getPreferredResolution()
            android.util.Size r10 = com.deliveryhero.adtechsdk.domain.model.VideoResolutionKt.toHeightConstrainedSize(r10)
            com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource r2 = r7.videoAssetDataSource
            android.net.Uri r8 = android.net.Uri.parse(r8)
            java.lang.String r4 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.c(r8, r4)
            boolean r4 = r9.isCacheEnabled()
            com.deliveryhero.adtechsdk.data.model.PreferredResolution r5 = new com.deliveryhero.adtechsdk.data.model.PreferredResolution
            r5.<init>(r10)
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r3
            java.lang.Object r8 = r2.getMediaItem(r8, r4, r5, r0)
            if (r8 != r1) goto La6
            return r1
        La6:
            r6 = r10
            r10 = r8
            r8 = r6
        La9:
            z2.y r10 = (z2.C5398y) r10
            com.deliveryhero.adtechsdk.domain.model.VideoMedia r0 = new com.deliveryhero.adtechsdk.domain.model.VideoMedia
            boolean r9 = r9.isCacheEnabled()
            r0.<init>(r10, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.mapper.VideoMapper.map(com.deliveryhero.adtechsdk.data.model.CreativeData, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
