package com.deliveryhero.adtechsdk;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.AdtechSDK", f = "AdtechSDK.kt", l = {189, 195}, m = "createDisplayAds")
/* loaded from: classes3.dex */
public final class AdtechSDK$createDisplayAds$1 extends c {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdtechSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdtechSDK$createDisplayAds$1(AdtechSDK adtechSDK, Continuation<? super AdtechSDK$createDisplayAds$1> continuation) {
        super(continuation);
        this.this$0 = adtechSDK;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object createDisplayAds;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        createDisplayAds = this.this$0.createDisplayAds(null, null, null, this);
        return createDisplayAds;
    }
}
