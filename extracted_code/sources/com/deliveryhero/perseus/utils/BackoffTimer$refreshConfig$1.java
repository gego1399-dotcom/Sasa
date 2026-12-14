package com.deliveryhero.perseus.utils;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.utils.BackoffTimer", f = "BackoffTimer.kt", l = {BuildConfig.TARGET_SDK_VERSION, 34}, m = "refreshConfig$perseus_release", v = 1)
/* loaded from: classes.dex */
public final class BackoffTimer$refreshConfig$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackoffTimer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackoffTimer$refreshConfig$1(BackoffTimer backoffTimer, Continuation<? super BackoffTimer$refreshConfig$1> continuation) {
        super(continuation);
        this.this$0 = backoffTimer;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.refreshConfig$perseus_release(this);
    }
}
