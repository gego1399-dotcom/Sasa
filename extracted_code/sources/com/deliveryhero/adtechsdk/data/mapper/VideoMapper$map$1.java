package com.deliveryhero.adtechsdk.data.mapper;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.mapper.VideoMapper", f = "VideoMapper.kt", l = {MaterialButton.ICON_GRAVITY_TEXT_TOP}, m = Param.MAP)
/* loaded from: classes3.dex */
public final class VideoMapper$map$1 extends c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMapper$map$1(VideoMapper videoMapper, Continuation<? super VideoMapper$map$1> continuation) {
        super(continuation);
        this.this$0 = videoMapper;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.map(null, null, this);
    }
}
