package com.deliveryhero.perseus.hits;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.hits.PerseusWorkFinishedCallback", f = "PerseusWorkFinishedCallback.kt", l = {BuildConfig.MIN_SDK_VERSION, AvailableCode.USER_IGNORE_PREVIOUS_POPUP}, m = "onWorkFinished", v = 1)
/* loaded from: classes.dex */
public final class PerseusWorkFinishedCallback$onWorkFinished$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusWorkFinishedCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusWorkFinishedCallback$onWorkFinished$1(PerseusWorkFinishedCallback perseusWorkFinishedCallback, Continuation<? super PerseusWorkFinishedCallback$onWorkFinished$1> continuation) {
        super(continuation);
        this.this$0 = perseusWorkFinishedCallback;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.onWorkFinished(null, null, this);
    }
}
