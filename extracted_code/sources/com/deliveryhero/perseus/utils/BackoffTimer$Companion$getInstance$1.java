package com.deliveryhero.perseus.utils;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.deliveryhero.perseus.utils.BackoffTimer;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.utils.BackoffTimer$Companion", f = "BackoffTimer.kt", l = {BuildConfig.MIN_SDK_VERSION, AvailableCode.ERROR_NO_ACTIVITY}, m = "getInstance$perseus_release", v = 1)
/* loaded from: classes.dex */
public final class BackoffTimer$Companion$getInstance$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BackoffTimer.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackoffTimer$Companion$getInstance$1(BackoffTimer.Companion companion, Continuation<? super BackoffTimer$Companion$getInstance$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getInstance$perseus_release(null, null, this);
    }
}
