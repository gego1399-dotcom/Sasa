package com.deliveryhero.adtechsdk.data.data_source;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.data_source.OmJsSdkDataSource", f = "OmJsSdkDataSource.kt", l = {AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE, BuildConfig.TARGET_SDK_VERSION}, m = "getOrLoadOmJsSdk")
/* loaded from: classes3.dex */
public final class OmJsSdkDataSource$getOrLoadOmJsSdk$1 extends c {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OmJsSdkDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmJsSdkDataSource$getOrLoadOmJsSdk$1(OmJsSdkDataSource omJsSdkDataSource, Continuation<? super OmJsSdkDataSource$getOrLoadOmJsSdk$1> continuation) {
        super(continuation);
        this.this$0 = omJsSdkDataSource;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object orLoadOmJsSdk;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        orLoadOmJsSdk = this.this$0.getOrLoadOmJsSdk(this);
        return orLoadOmJsSdk;
    }
}
