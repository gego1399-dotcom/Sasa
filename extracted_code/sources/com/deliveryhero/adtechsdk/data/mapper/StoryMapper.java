package com.deliveryhero.adtechsdk.data.mapper;

import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/mapper/StoryMapper;", "Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "videoAssetDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/VideoAssetDataSource;)V", "creativeType", "", "getCreativeType", "()Ljava/lang/String;", Param.MAP, "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "creativeData", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "adOptions", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "(Lcom/deliveryhero/adtechsdk/data/model/CreativeData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StoryMapper implements MediaMapper {
    private final VideoAssetDataSource videoAssetDataSource;

    public StoryMapper(VideoAssetDataSource videoAssetDataSource) {
        Intrinsics.d(videoAssetDataSource, "videoAssetDataSource");
        this.videoAssetDataSource = videoAssetDataSource;
    }

    @Override // com.deliveryhero.adtechsdk.data.mapper.MediaMapper
    public String getCreativeType() {
        return "story";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.deliveryhero.adtechsdk.data.mapper.MediaMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object map(com.deliveryhero.adtechsdk.data.model.CreativeData r14, java.util.List<? extends com.deliveryhero.adtechsdk.domain.model.AdOptions> r15, kotlin.coroutines.Continuation<? super com.deliveryhero.adtechsdk.domain.model.Media> r16) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.data.mapper.StoryMapper.map(com.deliveryhero.adtechsdk.data.model.CreativeData, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
