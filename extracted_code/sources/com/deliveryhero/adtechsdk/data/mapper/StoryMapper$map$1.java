package com.deliveryhero.adtechsdk.data.mapper;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.mapper.StoryMapper", f = "StoryMapper.kt", l = {37, 43}, m = Param.MAP)
/* loaded from: classes3.dex */
public final class StoryMapper$map$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StoryMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMapper$map$1(StoryMapper storyMapper, Continuation<? super StoryMapper$map$1> continuation) {
        super(continuation);
        this.this$0 = storyMapper;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.map(null, null, this);
    }
}
