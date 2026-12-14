package com.deliveryhero.adtechsdk.data.data_source;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource", f = "VideoAssetDataSource.kt", l = {50}, m = "getMediaItem")
/* loaded from: classes3.dex */
public final class VideoAssetDataSource$getMediaItem$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoAssetDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAssetDataSource$getMediaItem$1(VideoAssetDataSource videoAssetDataSource, Continuation<? super VideoAssetDataSource$getMediaItem$1> continuation) {
        super(continuation);
        this.this$0 = videoAssetDataSource;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getMediaItem(null, false, null, this);
    }
}
