package com.deliveryhero.adtechsdk.domain.processor;

import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.processor.BackoffOptions;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.i;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public /* synthetic */ class BackoffOptions$Companion$defaultRetryCondition$1 extends i implements Function2 {
    public BackoffOptions$Companion$defaultRetryCondition$1(Object obj) {
        super(2, 0, BackoffOptions.Companion.class, obj, "httpRequestRetryCondition", "httpRequestRetryCondition(Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKError;I)Z");
    }

    public final Boolean invoke(AdtechSDKError p02, int i10) {
        boolean httpRequestRetryCondition;
        Intrinsics.d(p02, "p0");
        httpRequestRetryCondition = ((BackoffOptions.Companion) this.receiver).httpRequestRetryCondition(p02, i10);
        return Boolean.valueOf(httpRequestRetryCondition);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((AdtechSDKError) obj, ((Number) obj2).intValue());
    }
}
