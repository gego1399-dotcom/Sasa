package com.deliveryhero.adtechsdk;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.AdtechSDK", f = "AdtechSDK.kt", l = {86, 92}, m = "getDisplayAds")
/* loaded from: classes3.dex */
public final class AdtechSDK$getDisplayAds$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdtechSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdtechSDK$getDisplayAds$1(AdtechSDK adtechSDK, Continuation<? super AdtechSDK$getDisplayAds$1> continuation) {
        super(continuation);
        this.this$0 = adtechSDK;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getDisplayAds(null, null, null, this);
    }
}
