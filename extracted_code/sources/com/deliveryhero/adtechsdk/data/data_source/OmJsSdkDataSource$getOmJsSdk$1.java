package com.deliveryhero.adtechsdk.data.data_source;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource", f = "OmJsSdkDataSource.kt", l = {23}, m = "getOmJsSdk")
/* loaded from: classes3.dex */
public final class OmJsSdkDataSource$getOmJsSdk$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OmJsSdkDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmJsSdkDataSource$getOmJsSdk$1(OmJsSdkDataSource omJsSdkDataSource, Continuation<? super OmJsSdkDataSource$getOmJsSdk$1> continuation) {
        super(continuation);
        this.this$0 = omJsSdkDataSource;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getOmJsSdk(this);
    }
}
