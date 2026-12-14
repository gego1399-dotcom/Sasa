package com.deliveryhero.perseus.core.session;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.core.session.AppSessionManagerImpl", f = "AppSessionManagerImpl.kt", l = {36, 44, 45}, m = "getUserSessionCreationTimeStamp", v = 1)
/* loaded from: classes3.dex */
public final class AppSessionManagerImpl$getUserSessionCreationTimeStamp$1 extends c {
    long J$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppSessionManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppSessionManagerImpl$getUserSessionCreationTimeStamp$1(AppSessionManagerImpl appSessionManagerImpl, Continuation<? super AppSessionManagerImpl$getUserSessionCreationTimeStamp$1> continuation) {
        super(continuation);
        this.this$0 = appSessionManagerImpl;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getUserSessionCreationTimeStamp(this);
    }
}
