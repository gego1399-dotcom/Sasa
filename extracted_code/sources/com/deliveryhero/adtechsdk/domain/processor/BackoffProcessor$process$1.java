package com.deliveryhero.adtechsdk.domain.processor;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.domain.processor.BackoffProcessor", f = "BackoffProcessor.kt", l = {18, AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE}, m = "process")
/* loaded from: classes3.dex */
public final class BackoffProcessor$process$1<T> extends c {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackoffProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackoffProcessor$process$1(BackoffProcessor backoffProcessor, Continuation<? super BackoffProcessor$process$1> continuation) {
        super(continuation);
        this.this$0 = backoffProcessor;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.process(null, null, this);
    }
}
