package com.deliveryhero.perseus.core.session;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.session.AppSessionManagerImpl", f = "AppSessionManagerImpl.kt", l = {73, 22, AvailableCode.ERROR_NO_ACTIVITY, AvailableCode.USER_IGNORE_PREVIOUS_POPUP}, m = "getUserSessionId", v = 1)
/* loaded from: classes.dex */
public final class AppSessionManagerImpl$getUserSessionId$1 extends c {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSessionManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSessionManagerImpl$getUserSessionId$1(AppSessionManagerImpl appSessionManagerImpl, Continuation<? super AppSessionManagerImpl$getUserSessionId$1> continuation) {
        super(continuation);
        this.this$0 = appSessionManagerImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getUserSessionId(this);
    }
}
